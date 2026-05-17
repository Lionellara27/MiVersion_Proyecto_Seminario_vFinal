package ar.edu.unrn.seminario.accesos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import ar.edu.unrn.seminario.modelo.*;
import ar.edu.unrn.seminario.modelo.Articulo;

public class OrdenEntregaDaoJDBC implements OrdenEntregaDao {

    private BeneficiarioDao beneficiarioDao;
    private VoluntarioDao voluntarioDao;
    private VehiculoDao vehiculoDao;

    public OrdenEntregaDaoJDBC(BeneficiarioDao bDao, VoluntarioDao vDao, VehiculoDao veDao) {
        this.beneficiarioDao = bDao;
        this.voluntarioDao = vDao;
        this.vehiculoDao = veDao;
    }

    @Override
    public void create(OrdenEntrega orden) {
        String sqlHeader = "INSERT INTO orden_entrega (fecha_creacion, id_beneficiario, dni_voluntario, vehiculo_patente, estado) VALUES (?, ?, ?, ?, ?)";
        String sqlDetalle = "INSERT INTO orden_entrega_detalle (id_orden_entrega, producto, cantidad) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionManager.getConnection()) {
            conn.setAutoCommit(false); // Iniciamos transacción

            try (PreparedStatement psH = conn.prepareStatement(sqlHeader, Statement.RETURN_GENERATED_KEYS)) {
                psH.setTimestamp(1, new java.sql.Timestamp(orden.getFecha().getTime()));
                psH.setInt(2, orden.getBeneficiario().getId());
                psH.setInt(3, orden.getVoluntario().getDni());
                psH.setString(4, (orden.getVehiculo() != null) ? orden.getVehiculo().getPatente() : null);
                psH.setInt(5, orden.getEstado());
                psH.executeUpdate();

                // Obtener el ID generado para la orden
                ResultSet rs = psH.getGeneratedKeys();
                if (rs.next()) {
                    int idOrden = rs.getInt(1);

                    // GUARDAR LOS DETALLES 
                    if (orden.getItemsParaEntregar() != null && !orden.getItemsParaEntregar().isEmpty()) {
                        try (PreparedStatement psD = conn.prepareStatement(sqlDetalle)) {
                            for (Articulo item : orden.getItemsParaEntregar()) {
                                psD.setInt(1, idOrden);
                                psD.setString(2, item.getNombre());
                                psD.setInt(3, item.getCantidad());
                                psD.addBatch(); // Usamos batch para que sea más rápido
                            }
                            psD.executeBatch();
                        }
                    }
                }

                conn.commit(); // Si llegó acá, guarda todo
            } catch (SQLException e) {
                conn.rollback(); // Si falló algo, deshace todo
                throw e;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear la orden completa", e);
        }
    }

    @Override
    public List<OrdenEntrega> findAll() throws Exception {
        List<OrdenEntrega> resultado = new ArrayList<>();
        String sql = "SELECT * FROM orden_entrega"; 
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement st = conn.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            int contador = 0;

            while (rs.next()) {
                contador++;
                
                try {
                    // LLAMADA AL MAPPER 
                    OrdenEntrega orden = mapResultSetToOrden(rs); 
                    
                    if (orden != null) {
                        resultado.add(orden);
                    } else {
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return resultado;
    }

    @Override
    public OrdenEntrega findById(int id) {
        String sql = "SELECT * FROM orden_entrega WHERE id = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapResultSetToOrden(rs);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public void updateEstado(int id, int nuevoEstado) {
        String sql = "UPDATE orden_entrega SET estado = ? WHERE id = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nuevoEstado);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    // MËTODO PRIVADO (HELPER
    private OrdenEntrega mapResultSetToOrden(ResultSet rs) {
        try {
            int id = rs.getInt("id");
            Date fecha = rs.getDate("fecha_creacion");
            int idBen = rs.getInt("id_beneficiario");
            int dniVol = rs.getInt("dni_voluntario");   
            String patenteVeh = rs.getString("vehiculo_patente"); 
            int estado = rs.getInt("estado");

            Beneficiario ben = null;
            try { ben = beneficiarioDao.buscarPorId(idBen); } catch (Exception e) { System.err.println("Error Ben: " + e.getMessage()); }

            Voluntario vol = null;
            try { vol = voluntarioDao.find(dniVol); } catch (Exception e) { System.err.println("Error Vol: " + e.getMessage()); }
            
            Vehiculo veh = null;
            if (patenteVeh != null && !patenteVeh.isEmpty()) { 
                try { veh = vehiculoDao.find(patenteVeh).orElse(null); } catch (Exception e) { System.err.println("Error Veh: " + e.getMessage()); }
            }

            return new OrdenEntrega(id, fecha, ben, vol, veh, estado);

        } catch (SQLException e) { 
            System.err.println("!!! ERROR MAPPER: " + e.getMessage());
            e.printStackTrace(); 
            return null; 
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Articulo> obtenerItems(int idOrden) {
        List<Articulo> lista = new ArrayList<>();
        String sql = "SELECT producto, cantidad FROM orden_entrega_detalle WHERE id_orden_entrega = ?";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, idOrden);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                // Creamos el objeto con el constructor (nombre, cantidad)
                lista.add(new Articulo(rs.getString("producto"), rs.getInt("cantidad")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public void actualizarEstado(int idOrden, int nuevoEstado) {
        String sql = "UPDATE orden_entrega SET estado = ? WHERE id = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nuevoEstado);
            ps.setInt(2, idOrden);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar estado de orden", e);
        }
    }
    
}
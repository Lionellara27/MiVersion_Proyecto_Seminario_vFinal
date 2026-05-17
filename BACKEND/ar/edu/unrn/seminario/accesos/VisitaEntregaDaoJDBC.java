package ar.edu.unrn.seminario.accesos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import ar.edu.unrn.seminario.modelo.*;

public class VisitaEntregaDaoJDBC implements VisitaEntregaDao {

    private OrdenEntregaDao ordenDao; 
    private BeneficiarioDao beneficiarioDao;
    private VoluntarioDao voluntarioDao;

    public VisitaEntregaDaoJDBC(OrdenEntregaDao oDao, BeneficiarioDao bDao, VoluntarioDao vDao) {
        this.ordenDao = oDao;
        this.beneficiarioDao = bDao;
        this.voluntarioDao = vDao;
    }

    @Override
    public int create(VisitaEntrega visita) throws SQLException {
        String sql = "INSERT INTO visita_entrega (id_orden, fecha, observacion, exitosa) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) { 
            
            ps.setInt(1, visita.getOrden().getId());
            ps.setTimestamp(2, new java.sql.Timestamp(visita.getFecha().getTime()));
            ps.setString(3, visita.getObservacion());
            ps.setBoolean(4, visita.isExitosa());
            
            ps.executeUpdate();
            
            // RECUPERAMOS EL ID GENERADO
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1); // DEVOLVEMOS EL ID PARA LOS DETALLES
                }
            }
        }
        return 0;
    }

    @Override
    public List<VisitaEntrega> findAll() {
        List<VisitaEntrega> lista = new ArrayList<>();
        String sql = "SELECT * FROM visita_entrega"; 
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapResultSet(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    @Override
    public List<VisitaEntrega> findByBeneficiario(int idBeneficiario) {
        List<VisitaEntrega> lista = new ArrayList<>();
        // CORREGIDO: Hacemos JOIN porque visita_entrega ya no tiene id_beneficiario directo
        String sql = "SELECT v.* FROM visita_entrega v " +
                     "JOIN orden_entrega o ON v.id_orden = o.id " +
                     "WHERE o.id_beneficiario = ?";
                     
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
             
            ps.setInt(1, idBeneficiario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapResultSet(rs));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Método privado para convertir SQL a Objeto
    private VisitaEntrega mapResultSet(ResultSet rs) throws SQLException {
        try {
            //Recuperamos el ID de la ORDEN 
            int idOrden = rs.getInt("id_orden"); 
            
            //Buscamos la orden completa usando ese ID
            // Usamos 'ordenDao' que es el nombre correcto de la variable
            OrdenEntrega orden = ordenDao.findById(idOrden);
            
            //Creamos la visita
            VisitaEntrega visita = new VisitaEntrega();
            visita.setId(rs.getInt("id"));
            visita.setOrden(orden);
            visita.setFecha(rs.getTimestamp("fecha"));
            visita.setObservacion(rs.getString("observacion"));
            
            //Leemos el checkbox
            visita.setExitosa(rs.getBoolean("exitosa")); 
            
            return visita;
        } catch (Exception e) {
            throw new SQLException("Error al mapear la visita/orden: " + e.getMessage());
        }
    }

    @Override
    public void guardarDetalleVisita(int idVisita, String producto, int cantidad) {
        String sql = "INSERT INTO visita_entrega_detalle (id_visita, producto, cantidad_entregada) VALUES (?, ?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idVisita);
            ps.setString(2, producto);
            ps.setInt(3, cantidad);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar detalle de visita", e);
        }
    }

    @Override
    public int sumarEntregasAnteriores(int idOrden, String producto) {
        String sql = "SELECT SUM(d.cantidad_entregada) FROM visita_entrega_detalle d " +
                     "JOIN visita_entrega v ON d.id_visita = v.id " +
                     "WHERE v.id_orden = ? AND d.producto = ?";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idOrden);
            ps.setString(2, producto);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1); 
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0; 
    }
}
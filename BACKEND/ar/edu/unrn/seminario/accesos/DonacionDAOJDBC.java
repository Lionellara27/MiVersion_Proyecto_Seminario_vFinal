package ar.edu.unrn.seminario.accesos;

import java.sql.Connection;
import java.sql.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;
import ar.edu.unrn.seminario.modelo.Donacion;

public class DonacionDAOJDBC implements DonacionDao {

	@Override
    public void update(Donacion donacion) throws SQLException {
        //agregamos la columna cantidad_restante al SQL
        String sql = "UPDATE donacion SET tipo = ?, cantidad = ?, cantidad_restante = ?, puntuacion = ?, nroPedido = ? WHERE id = ?";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, donacion.getTipo());
            ps.setInt(2, donacion.getCantidad());
            //Pasamos el valor actualizado del saldo
            ps.setInt(3, donacion.getCantidadRestante());
            ps.setDouble(4, donacion.getPuntuacion());
            ps.setInt(5, donacion.getNroPedido());
            ps.setLong(6, donacion.getId());

            ps.executeUpdate();
        }
    }

    @Override
    public void remove(Long id) throws SQLException{
        String sql = "DELETE FROM donacion WHERE id=?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public Donacion find(Long id) throws SQLException {
        String sql = "SELECT * FROM donacion WHERE id=?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setLong(1, id);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    try {
                        //Recuperamos cantidad_restante y lo pasamos al constructor
                        return new Donacion(
                                rs.getInt("id"),
                                rs.getInt("tipo"),
                                rs.getInt("cantidad"),
                                rs.getInt("cantidad_restante"), // < ---newwwwwwww
                                rs.getDouble("puntuacion"),
                                rs.getInt("nroPedido")
                        );
                    } catch (Exception e) {
                        throw new SQLException("Error de integridad en datos de Donacion ID: " + id, e);
                    }
                }
            }
        }
        return null;
    }

    @Override
    public List<Donacion> findAll() throws SQLException {
        List<Donacion> lista = new ArrayList<>();
        String sql = "SELECT * FROM donacion";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                try {
                    //Lo mismo: recuperamos el restante
                    Donacion donacion = new Donacion(
                            rs.getInt("id"),
                            rs.getInt("tipo"),
                            rs.getInt("cantidad"),
                            rs.getInt("cantidad_restante"), // <--- NUEVO CAMPO
                            rs.getDouble("puntuacion"),
                            rs.getInt("nroPedido")
                    );
                    lista.add(donacion);
                } catch (Exception e) {
                    // Aquí lanzamos error para avisar
                    throw new SQLException("Error al recuperar donación ID: " + rs.getInt("id"), e);
                }
            }
        }
        return lista;
    }

    @Override //metodo para buscar el ultimo id en la base de datos
    		  // ya que el autoincremental esta dentro del objeto(solo para que la memory funcione)
    public long obtenerUltimoIdDonacion() throws SQLException {
        long ultimo = 0;
        String sql = "SELECT MAX(id) FROM donacion";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                ultimo = rs.getLong(1);
            }
        }
        return ultimo;
    }

@Override
public List<Donacion> findAllByPedidoId(int nroPedido) throws SQLException {
    List<Donacion> lista = new ArrayList<>();
    // Filtramos por nroPedido
    String sql = "SELECT * FROM donacion WHERE nroPedido = ?";

    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, nroPedido); // Seteamos el ID del pedido

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                try {
                    // Usamos el constructor completo que arreglamos antes
                    Donacion donacion = new Donacion(
                            rs.getInt("id"),
                            rs.getInt("tipo"),
                            rs.getInt("cantidad"),
                            rs.getInt("cantidad_restante"), // <--- Dato clave
                            rs.getDouble("puntuacion"),
                            rs.getInt("nroPedido")
                    );
                    lista.add(donacion);
                } catch (Exception e) {
                    throw new SQLException("Error al recuperar donación ID: " + rs.getInt("id"), e);
                }
            }
        }
    }
    return lista;
}

@Override
public List<Object[]> traerPendientesDeClasificacion() throws SQLException {
    List<Object[]> lista = new ArrayList<>();

    //EL SQL QUE UNE PEDIDOS CON DONACIONES
    String sql = "SELECT o.nro_orden, d.nroPedido, d.tipo, d.cantidad, d.cantidad_restante, d.id " +
                 "FROM orden_retiro o " +
                 "JOIN donacion d ON o.nro_pedido = d.nroPedido " +
                 "WHERE d.cantidad_restante > 0";

    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            // Convertimos el ID de tipo a texto (ej: 1 -> "Ropa")
            int tipo = rs.getInt("tipo");
            String nombreCategoria = "Varios"; 
            switch (tipo) {
            case 1:  nombreCategoria = "Ropa"; break;
            case 2:  nombreCategoria = "Muebles"; break;
            case 3:  nombreCategoria = "Alimentos"; break;
            case 4:  nombreCategoria = "Juguetes"; break;
            case 5:  nombreCategoria = "Electrodomésticos"; break;
            case 6:  nombreCategoria = "Medicamentos"; break;
            case 7:  nombreCategoria = "Libros"; break;
            case 8:  nombreCategoria = "Útiles"; break;
            case 9:  nombreCategoria = "Higiene"; break;
            case 10: nombreCategoria = "Bebés"; break;
            case 11: nombreCategoria = "Limpieza"; break;
            case 12: nombreCategoria = "Otro"; break;
            default: nombreCategoria = "Varios"; break;
        }
            
            lista.add(new Object[]{
                rs.getInt("nro_orden"),               // 0: Orden
                "Pedido #" + rs.getInt("nroPedido"),  // 1: Donante
                nombreCategoria,                      // 2: Categoria
                rs.getInt("cantidad"),                // 3: Total
                rs.getInt("cantidad_restante"),       // 4: Restante
                tipo,                                 // 5: ID Tipo (Oculto)
                rs.getInt("id")                       // 6: ID Donacion (Oculto)
            });
        }
    }
    return lista;
}

	@Override
	public void descontarCantidadRestante(Connection c, int idDonacion, int cantidad) throws SQLException {
	    String sql = "UPDATE donacion SET cantidad_restante = cantidad_restante - ? WHERE id = ?";
	    
	    // Usamos la conexión 'c' que viene prestada (No la cerramos acá)
	    try (PreparedStatement ps = c.prepareStatement(sql)) {
	        ps.setInt(1, cantidad);
	        ps.setInt(2, idDonacion);
	        ps.executeUpdate();
	    }
}

	@Override
    public List<Object[]> obtenerStockDisponible() {
        List<Object[]> lista = new java.util.ArrayList<>();
        
        // ESTA CONSULTA SOLO "MIRA", NO TOCA NADA
        String sql = "SELECT p.id, p.nombre, p.id_categoria, p.cantidad FROM articulo p WHERE p.cantidad > 0";
        
        try (Connection conn = ar.edu.unrn.seminario.accesos.ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
             
            while (rs.next()) {
                // Convertimos el numerito de categoría a Texto
                String nombreCat = "Varios";
                int tipo = rs.getInt("id_categoria");
                switch (tipo) {
                    case 1: nombreCat = "Ropa"; break;
                    case 2: nombreCat = "Muebles"; break;
                    case 3: nombreCat = "Alimentos"; break;
                    case 4:  nombreCat = "Juguetes"; break;
                    case 5:  nombreCat = "Electrodomésticos"; break;
                    case 6:  nombreCat = "Medicamentos"; break;
                    case 7:  nombreCat = "Libros"; break;
                    case 8:  nombreCat = "Útiles"; break;
                    case 9:  nombreCat= "Higiene"; break;
                    case 10: nombreCat= "Bebés"; break;
                    case 11: nombreCat = "Limpieza"; break;
                    case 12: nombreCat = "Otro"; break;
                    default: nombreCat = "Otro"; break;
                }

                // Guardamos en la lista temporal de Java
                lista.add(new Object[]{
                    rs.getInt("id"),         // Lo necesitamos oculto para saber qué descontar
                    rs.getString("nombre"),  // Para mostrar
                    nombreCat,               // Para mostrar
                    rs.getInt("cantidad")    // Para mostrar cuánto hay
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista; // Devolvemos la lista para que la Ventana la use
    }
}

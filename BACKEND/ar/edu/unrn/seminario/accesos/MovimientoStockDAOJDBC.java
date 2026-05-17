package ar.edu.unrn.seminario.accesos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import ar.edu.unrn.seminario.dto.MovimientoStockDTO;
import ar.edu.unrn.seminario.modelo.MovimientoStock;

public class MovimientoStockDAOJDBC implements MovimientoStockDao {

    // MÉTODO TRANSACCIONAL 
    @Override
    public void registrar(Connection c, MovimientoStockDTO mov) throws SQLException {
        // Buscamos el ID del artículo por nombre dentro del mismo INSERT
        String sql = "INSERT INTO movimiento_stock (fecha, tipo, id_articulo, cantidad, referencia) " +
                     "VALUES (?, ?, (SELECT id_articulo FROM articulo WHERE nombre = ? LIMIT 1), ?, ?)";

        // Usamos 'c' (la conexión que viene de afuera)
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setTimestamp(1, new Timestamp(mov.getFecha().getTime()));
            ps.setString(2, mov.getTipo());
            ps.setString(3, mov.getNombreArticulo()); 
            ps.setInt(4, mov.getCantidad());
            ps.setString(5, mov.getReferencia());
            
            ps.executeUpdate();
        }
    }

    // 2. LECTURA (findAll) 
    @Override
    public List<MovimientoStockDTO> findAll() throws SQLException {
        List<MovimientoStockDTO> lista = new ArrayList<>();
        String sql = "SELECT m.fecha, m.tipo, a.nombre, m.cantidad, m.referencia " +
                     "FROM movimiento_stock m " +
                     "JOIN articulo a ON m.id_articulo = a.id_articulo " +
                     "ORDER BY m.fecha DESC";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                MovimientoStockDTO dto = new MovimientoStockDTO();
                dto.setFecha(rs.getTimestamp("fecha"));
                dto.setTipo(rs.getString("tipo"));
                dto.setNombreArticulo(rs.getString("nombre"));
                dto.setCantidad(rs.getInt("cantidad"));
                dto.setReferencia(rs.getString("referencia"));
                lista.add(dto);
            }
        }
        return lista;
    }

    // 3. LECTURA POR ARTICULO
    @Override
    public List<MovimientoStockDTO> findByArticuloId(int idArticulo) throws SQLException {
        List<MovimientoStockDTO> lista = new ArrayList<>();
        String sql = "SELECT m.fecha, m.tipo, a.nombre, m.cantidad, m.referencia " +
                     "FROM movimiento_stock m " +
                     "JOIN articulo a ON m.id_articulo = a.id_articulo " +
                     "WHERE m.id_articulo = ? " +
                     "ORDER BY m.fecha DESC";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, idArticulo);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    MovimientoStockDTO dto = new MovimientoStockDTO();
                    dto.setFecha(rs.getTimestamp("fecha"));
                    dto.setTipo(rs.getString("tipo"));
                    dto.setNombreArticulo(rs.getString("nombre"));
                    dto.setCantidad(rs.getInt("cantidad"));
                    dto.setReferencia(rs.getString("referencia"));
                    lista.add(dto);
                }
            }
        }
        return lista;
    }

    // 4. MÉTODO VIEJO (create) 
    @Override
    public void create(MovimientoStock movimiento) throws SQLException {
        // Este método se encarga de su propia conexión
        String sql = "INSERT INTO movimiento_stock (fecha, tipo, id_articulo, cantidad, referencia) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
             
            ps.setTimestamp(1, new Timestamp(movimiento.getFecha().getTime()));
            ps.setString(2, movimiento.getTipo());
            ps.setInt(3, movimiento.getIdArticulo()); // Acá usa ID directo
            ps.setInt(4, movimiento.getCantidad());
            ps.setString(5, movimiento.getReferencia());
            
            ps.executeUpdate();
        }
    }
}
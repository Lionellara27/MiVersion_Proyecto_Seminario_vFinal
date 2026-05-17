package ar.edu.unrn.seminario.accesos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ar.edu.unrn.seminario.modelo.Articulo;

public class ArticuloDAOJDBC implements ArticuloDao {

    @Override
    public void create(Articulo articulo) throws SQLException {
        String sql = "INSERT INTO articulo (nombre, id_categoria, cantidad, stock_minimo) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, articulo.getNombre());
            ps.setInt(2, articulo.getIdCategoria());
            ps.setInt(3, articulo.getCantidad());
            ps.setInt(4, articulo.getStockMinimo());
            ps.executeUpdate();
        }
    }

    @Override
    public void update(Articulo articulo) throws SQLException {
        String sql = "UPDATE articulo SET nombre = ?, id_categoria = ?, cantidad = ?, stock_minimo = ? WHERE id_articulo = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, articulo.getNombre());
            ps.setInt(2, articulo.getIdCategoria());
            ps.setInt(3, articulo.getCantidad());
            ps.setInt(4, articulo.getStockMinimo());
            ps.setInt(5, articulo.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void remove(Integer id) throws SQLException {
        String sql = "DELETE FROM articulo WHERE id_articulo = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public Articulo find(Integer id) throws SQLException {
        String sql = "SELECT * FROM articulo WHERE id_articulo = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToArticulo(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Articulo> findAll() throws SQLException {
        List<Articulo> lista = new ArrayList<>();
        String sql = "SELECT * FROM articulo";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapResultSetToArticulo(rs));
            }
        }
        return lista;
    }

    @Override
    public List<Articulo> findAllByCategoria(int idCategoria) throws SQLException {
        List<Articulo> lista = new ArrayList<>();
        String sql = "SELECT * FROM articulo WHERE id_categoria = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCategoria);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapResultSetToArticulo(rs));
                }
            }
        }
        return lista;
    }

    private Articulo mapResultSetToArticulo(ResultSet rs) throws SQLException {
        return new Articulo(
            rs.getInt("id_articulo"),
            rs.getString("nombre"),
            rs.getInt("id_categoria"),
            rs.getInt("cantidad"),
            rs.getInt("stock_minimo")
        );
    }

    // transaccion
    @Override
    public void actualizarStock(Connection c, String nombre, int idCategoria, int cantidad) throws SQLException {       
        String sqlBuscar = "SELECT id_articulo FROM articulo WHERE nombre = ? AND id_categoria = ?";
        String sqlUpdate = "UPDATE articulo SET cantidad = cantidad + ? WHERE id_articulo = ?";
        String sqlInsert = "INSERT INTO articulo (nombre, id_categoria, cantidad, stock_minimo) VALUES (?, ?, ?, 5)";

        // 1. Buscamos si existe
        PreparedStatement ps = c.prepareStatement(sqlBuscar);
        ps.setString(1, nombre);
        ps.setInt(2, idCategoria);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            // SI EXISTE: Actualizamos
            int id = rs.getInt("id_articulo");
            PreparedStatement psUpd = c.prepareStatement(sqlUpdate);
            psUpd.setInt(1, cantidad);
            psUpd.setInt(2, id);
            psUpd.executeUpdate();
            psUpd.close();
        } else {
            // NO EXISTE: Insertamos
            PreparedStatement psIns = c.prepareStatement(sqlInsert);
            psIns.setString(1, nombre);
            psIns.setInt(2, idCategoria);
            psIns.setInt(3, cantidad);
            psIns.executeUpdate();
            psIns.close();
        }
        
        
        rs.close();
        ps.close();
    }
}
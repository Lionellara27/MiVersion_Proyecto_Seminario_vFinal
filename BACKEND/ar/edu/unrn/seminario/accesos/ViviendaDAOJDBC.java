package ar.edu.unrn.seminario.accesos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ar.edu.unrn.seminario.dto.ViviendaDTO;
import ar.edu.unrn.seminario.modelo.Vivienda;

public class ViviendaDAOJDBC implements ViviendaDao {
   @Override
    public Optional<Vivienda> find(String calle, int numDir) throws SQLException{
        String sql = "SELECT * FROM vivienda WHERE calle = ? AND num_dir = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, calle);
            ps.setInt(2, numDir);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Vivienda vivienda = new Vivienda(
                        rs.getString("calle"),
                        rs.getInt("num_dir")
                    );
                    return Optional.of(vivienda);
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Vivienda> findAll()throws SQLException {
        List<Vivienda> viviendas = new ArrayList<>();
        String sql = "SELECT * FROM vivienda";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                viviendas.add(new Vivienda(
                    rs.getString("calle"),
                    rs.getInt("num_dir")
                ));
            }
        }
        return viviendas; 
    }

    @Override
    public void remove(String calle, int numDir) {
        String sql = "DELETE FROM vivienda WHERE calle = ? AND num_dir = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, calle);
            ps.setInt(2, numDir);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar la vivienda: " + e.getMessage(), e);
        }
    }

    @Override
    public void create(Vivienda vivienda) throws SQLException {
        String sql = "INSERT INTO vivienda (calle, num_dir) VALUES (?, ?)";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, vivienda.getCalle());
            ps.setInt(2, vivienda.getNumero()); 
            
            ps.executeUpdate();
        }
    }
}

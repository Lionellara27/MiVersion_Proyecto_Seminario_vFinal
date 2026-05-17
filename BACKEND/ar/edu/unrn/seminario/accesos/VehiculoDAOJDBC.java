// ar.edu.unrn.seminario.accesos.VehiculoDaoJDBC.java
package ar.edu.unrn.seminario.accesos;

import java.sql.*;
import java.util.*;

import javax.swing.JOptionPane;

import ar.edu.unrn.seminario.modelo.*;

public class VehiculoDAOJDBC implements VehiculoDao {

    @Override
    public void create(Vehiculo v) {
        String sql = "INSERT INTO vehiculo (patente, estado, tipo, mantenimiento) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, v.getPatente());
            ps.setBoolean(2, v.isEstado());
            ps.setString(3, v.getTipo());
            ps.setBoolean(4, v.consultarMantenimiento());
            
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al crear vehículo", e);
        }
    }

    @Override
    public void update(Vehiculo v) {
        String sql = "UPDATE vehiculo SET estado = ?, tipo = ?, mantenimiento = ? WHERE patente = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, v.isEstado());
            ps.setString(2, v.getTipo());
            ps.setBoolean(3, v.consultarMantenimiento());
            ps.setString(4, v.getPatente());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar vehículo", e);
        }
    }

    @Override
    public void remove(String patente) {
        String setOrden = "UPDATE orden_retiro SET vehiculo_patente = null WHERE vehiculo_patente = ?";
        String deleteSql = "DELETE FROM vehiculo WHERE patente = ?";

        try (Connection conn = ConnectionManager.getConnection()) {
            conn.setAutoCommit(false); 
            try (PreparedStatement psUpdate = conn.prepareStatement(setOrden)) {
                psUpdate.setString(1, patente);
                psUpdate.executeUpdate();
            }
       
            try (PreparedStatement psDelete = conn.prepareStatement(deleteSql)) {
                psDelete.setString(1, patente);
                psDelete.executeUpdate();
            }

            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al eliminar vehículo", e);
        }
    }

    @Override
    public Optional<Vehiculo> find(String patente) throws SQLException {
        String sql = "SELECT * FROM vehiculo WHERE patente = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, patente);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Vehiculo vehiculo = new Vehiculo(
                    rs.getString("patente"),
                    rs.getBoolean("estado"),
                    rs.getString("tipo"),
                    rs.getBoolean("mantenimiento")
                );
                return Optional.of(vehiculo);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Vehiculo> findAll() {
        String sql = "SELECT * FROM vehiculo";
        List<Vehiculo> vehiculos = new ArrayList<>();

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Vehiculo vehiculo = new Vehiculo(
                    rs.getString("patente"),
                    rs.getBoolean("estado"),
                    rs.getString("tipo"),
                    rs.getBoolean("mantenimiento")
                );
                vehiculos.add(vehiculo);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener lista de vehículos", e);
        }

        return vehiculos; 
    }

    @Override
    public void cambiarEstado(String patente) {
        String selectSql = "SELECT estado FROM vehiculo WHERE patente = ?";
        String updateSql = "UPDATE vehiculo SET estado = ? WHERE patente = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement psSelect = conn.prepareStatement(selectSql)) {

            psSelect.setString(1, patente);
            ResultSet rs = psSelect.executeQuery();

            if (rs.next()) {
                boolean estadoActual = rs.getBoolean("estado");
                boolean nuevoEstado = !estadoActual; 

                try (PreparedStatement psUpdate = conn.prepareStatement(updateSql)) {
                    psUpdate.setBoolean(1, nuevoEstado);
                    psUpdate.setString(2, patente);
                    psUpdate.executeUpdate();
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                "Error al cambiar el estado del vehículo: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public boolean tieneOrdenesActivas(String patente) {
        String sql = "SELECT 1 FROM orden_retiro WHERE vehiculo_patente = ? AND estado = 1";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, patente);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            throw new RuntimeException("Error al verificar órdenes activas", e);
        }
    }
}

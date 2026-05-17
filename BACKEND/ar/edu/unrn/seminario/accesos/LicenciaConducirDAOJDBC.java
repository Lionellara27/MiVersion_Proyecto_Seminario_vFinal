package ar.edu.unrn.seminario.accesos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ar.edu.unrn.seminario.modelo.LicenciaDeConducir;

public class LicenciaConducirDAOJDBC implements LicenciaConducirDao {

    @Override
    public void create(LicenciaDeConducir licencia) {
        String sql = "INSERT INTO licencia (vigente, fechaVencimiento, categoria, dni_voluntario) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setBoolean(1, licencia.isVigente());
            stmt.setDate(2, new Date(licencia.getFechaDeVencimiento().getTime()));
            stmt.setString(3, licencia.getCategoria());
            stmt.setInt(4, licencia.getDniVoluntario());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear la licencia: " + e.getMessage(), e);
        }
    }

    @Override
    public void update(LicenciaDeConducir licencia) {
        String sql = "UPDATE licencia SET vigente=?, fechaVencimiento=?, categoria=?, dni_voluntario=? "
                   + "WHERE id=?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setBoolean(1, licencia.isVigente());
            stmt.setDate(2, new Date(licencia.getFechaDeVencimiento().getTime()));
            stmt.setString(3, licencia.getCategoria());
            stmt.setInt(4, licencia.getDniVoluntario());
            stmt.setInt(5, licencia.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar la licencia", e);
        }
    }

    @Override
    public void remove(int id) {
        String sql = "DELETE FROM licencia WHERE id=?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar la licencia", e);
        }
    }

    @Override
    public Optional<LicenciaDeConducir> find(int id) {
        String sql = "SELECT * FROM licencia WHERE id=?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {

                    LicenciaDeConducir licencia = new LicenciaDeConducir(
                        rs.getInt("id"),
                        rs.getBoolean("vigente"),
                        rs.getDate("fechaVencimiento"),
                        rs.getString("categoria"),
                        rs.getInt("dni_voluntario")
                    );

                    return Optional.of(licencia);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar la licencia", e);
        }

        return Optional.empty();
    }

    @Override
    public List<LicenciaDeConducir> findAll() {
        List<LicenciaDeConducir> licencias = new ArrayList<>();
        String sql = "SELECT * FROM licencia";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                LicenciaDeConducir licencia = new LicenciaDeConducir(
                    rs.getInt("id"),
                    rs.getBoolean("vigente"),
                    rs.getDate("fechaVencimiento"),
                    rs.getString("categoria"),
                    rs.getInt("dni_voluntario")
                );

                licencias.add(licencia);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al listar licencias", e);
        }

        return licencias;
    }
    //para eliminar voluntarios CON LICENCIAAAAAAAAAAAAAAA
    @Override
    public Optional<LicenciaDeConducir> findByDniVoluntario(int dni) {
        String sql = "SELECT * FROM licencia WHERE dni_voluntario = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, dni);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                LicenciaDeConducir lic = new LicenciaDeConducir(
                        rs.getInt("id"),
                        rs.getBoolean("vigente"),
                        rs.getDate("fechaVencimiento"),
                        rs.getString("categoria"),
                        rs.getInt("dni_voluntario")
                );
                return Optional.of(lic);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar licencia por DNI", e);
        }

        return Optional.empty();
    }

}


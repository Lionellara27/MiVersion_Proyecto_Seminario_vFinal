package ar.edu.unrn.seminario.accesos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import ar.edu.unrn.seminario.modelo.Beneficiario;
// Importamos TUS excepciones
import ar.edu.unrn.seminario.exception.BeneficiarioException;
import ar.edu.unrn.seminario.exception.ErrorInsertException;
import ar.edu.unrn.seminario.exception.ErrorUpdateException;
import ar.edu.unrn.seminario.exception.ErrorDeleteException;

public class BeneficiarioDAOJDBC implements BeneficiarioDao {

    @Override
    public void crear(Beneficiario b) throws BeneficiarioException, ErrorInsertException {
        String sql = "INSERT INTO beneficiario (nombre, calle, num_dir, telefono, observaciones, dni_cuit, email, tipo, activo) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, b.getNombre());
            ps.setString(2, b.getCalle());
            ps.setInt(3, b.getNumero());     // OJO: En BD es 'num_dir'
            ps.setString(4, b.getTelefono());
            ps.setString(5, b.getObservaciones());
            ps.setString(6, b.getDniCuit());
            ps.setString(7, b.getEmail());
            ps.setString(8, b.getTipo());
            ps.setBoolean(9, b.isActivo());

            int result = ps.executeUpdate();
            if (result == 0) {
                throw new ErrorInsertException("No se pudo guardar el beneficiario, no se generaron filas.");
            }

            // Recuperar ID generado
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    b.setId(rs.getInt(1));
                }
            }

        } catch (SQLException e) {
            throw new ErrorInsertException("Error SQL al crear beneficiario: " + e.getMessage(), e);
        }
    }

    @Override
    public Beneficiario buscarPorId(Integer id) throws BeneficiarioException {
        String sql = "SELECT * FROM beneficiario WHERE id_beneficiario = ?";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearBeneficiario(rs);
                }
            }
            return null; 

        } catch (SQLException e) {
            throw new BeneficiarioException("Error al buscar beneficiario por ID", e);
        }
    }

    @Override
    public List<Beneficiario> listarActivos() throws BeneficiarioException {
        List<Beneficiario> lista = new ArrayList<>();
        String sql = "SELECT * FROM beneficiario WHERE activo = TRUE ORDER BY nombre ASC";

        try (Connection conn = ConnectionManager.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(mapearBeneficiario(rs));
            }

        } catch (SQLException e) {
            throw new BeneficiarioException("Error al listar beneficiarios activos", e);
        }
        return lista;
    }

    @Override
    public List<Beneficiario> listarTodos() throws BeneficiarioException {
        List<Beneficiario> lista = new ArrayList<>();
        String sql = "SELECT * FROM beneficiario ORDER BY nombre ASC";

        try (Connection conn = ConnectionManager.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(mapearBeneficiario(rs));
            }

        } catch (SQLException e) {
            throw new BeneficiarioException("Error al listar todos los beneficiarios", e);
        }
        return lista;
    }

    @Override
    public void modificar(Beneficiario b) throws BeneficiarioException, ErrorUpdateException {
        String sql = "UPDATE beneficiario SET nombre=?, calle=?, num_dir=?, telefono=?, observaciones=?, dni_cuit=?, email=?, tipo=? "
                   + "WHERE id_beneficiario=?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getNombre());
            ps.setString(2, b.getCalle());
            ps.setInt(3, b.getNumero());
            ps.setString(4, b.getTelefono());
            ps.setString(5, b.getObservaciones());
            ps.setString(6, b.getDniCuit());
            ps.setString(7, b.getEmail());
            ps.setString(8, b.getTipo());
            ps.setInt(9, b.getId()); // WHERE id

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new ErrorUpdateException("No se encontró el beneficiario para modificar (ID: " + b.getId() + ")");
            }

        } catch (SQLException e) {
            throw new ErrorUpdateException("Error SQL al modificar beneficiario: " + e.getMessage(), e);
        }
    }

    @Override
    public void cambiarEstado(Integer id, boolean activo) throws BeneficiarioException, ErrorUpdateException {
        String sql = "UPDATE beneficiario SET activo = ? WHERE id_beneficiario = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, activo);
            ps.setInt(2, id);

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new ErrorUpdateException("No se encontró el beneficiario para cambiar estado (ID: " + id + ")");
            }

        } catch (SQLException e) {
            throw new ErrorUpdateException("Error SQL al cambiar estado del beneficiario", e);
        }
    }

    @Override
    public void eliminar(Integer id) throws BeneficiarioException, ErrorDeleteException {
        String sql = "DELETE FROM beneficiario WHERE id_beneficiario = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new ErrorDeleteException("No se pudo eliminar: ID no encontrado (" + id + ")");
            }

        } catch (SQLException e) {
            // A veces falla por Clave Foránea (si ya tiene entregas asociadas)
            throw new ErrorDeleteException("Error SQL al eliminar beneficiario (posiblemente tenga datos asociados)", e);
        }
    }

    //HELPER PRIVADO (Para no repetir código)
    private Beneficiario mapearBeneficiario(ResultSet rs) throws SQLException {
        return new Beneficiario(
            rs.getInt("id_beneficiario"),
            rs.getString("nombre"),
            rs.getString("calle"),
            rs.getInt("num_dir"),
            rs.getString("telefono"),
            rs.getString("observaciones"),
            rs.getString("dni_cuit"),
            rs.getString("email"),
            rs.getString("tipo"),
            rs.getBoolean("activo")
        );
    }
}
package ar.edu.unrn.seminario.accesos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import ar.edu.unrn.seminario.modelo.Rol;
import ar.edu.unrn.seminario.modelo.Usuario;

public class RolDAOJDBC implements RolDao {

	public RolDAOJDBC() {
	}
	
	@Override
	public void create(Rol rol) {
		String sql = "INSERT INTO roles (nombre) VALUES (?)";
		try(Connection conn = ConnectionManager.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setString(1, rol.getNombre());
			ps.executeUpdate();
		} catch(SQLException e) {
			JOptionPane.showMessageDialog(null, "Error al crear el rol: " + e.getMessage(), "Error",
					JOptionPane.ERROR_MESSAGE);

		}

	}
	
	@Override
	public void update(Rol rol) {
		String sql = "UPDATE roles SET nombre = ? WHERE codigo = ?";
		try (Connection conn = ConnectionManager.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql)) {
		    ps.setString(1, rol.getNombre());
		    ps.setInt(2, rol.getCodigo());
		    ps.executeUpdate();
		} catch(SQLException e) {
			JOptionPane.showMessageDialog(null, "Error al modificar el rol: " + e.getMessage(), "Error",
					JOptionPane.ERROR_MESSAGE);

		}
	}

	@Override
	public void remove(Integer id) {
		String sql = "DELETE FROM roles WHERE codigo = ?";
		try (Connection conn = ConnectionManager.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setInt(1, id);
			ps.executeUpdate();
		} catch(SQLException e){
			JOptionPane.showMessageDialog(null, "Error al eliminar el rol: " + e.getMessage(), "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	@Override
	public void remove(Rol rol) {
		remove(rol.getCodigo());
	}

	@Override
	public Rol find(Integer codigo) {
		Rol rol = null;
		try {
			Connection conn = ConnectionManager.getConnection();
			PreparedStatement statement = conn
					.prepareStatement("SELECT r.codigo, r.nombre " + " FROM roles r " + " WHERE r.codigo = ?");

			statement.setInt(1, codigo);
			ResultSet rs = statement.executeQuery();
			if (rs.next()) {
				rol = new Rol(rs.getInt("codigo"), rs.getString("nombre"));
			}

		} catch (SQLException e) {
	
			JOptionPane.showMessageDialog(null, "Error al buscar el rol: " + e.getMessage(), "Error",
			JOptionPane.ERROR_MESSAGE);

		} catch (Exception e) {
			// TODO: disparar Exception propia
		} finally {
			ConnectionManager.disconnect();
		}

		return rol;
	}

	public List<Rol> findAll() {
	    List<Rol> listado = new ArrayList<>();
	    String sql = "SELECT codigo, nombre FROM roles";
	    try (Connection conn = ConnectionManager.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {
	        while (rs.next()) {
	            Rol rol = new Rol(rs.getInt("codigo"), rs.getString("nombre"));
	            listado.add(rol);
	        }
	    } catch (SQLException e) {
	    	JOptionPane.showMessageDialog(null, "Error al  recuperar los roles: " + e.getMessage(), "Error",
	    			JOptionPane.ERROR_MESSAGE);
	    }
	    return listado;
	}

}

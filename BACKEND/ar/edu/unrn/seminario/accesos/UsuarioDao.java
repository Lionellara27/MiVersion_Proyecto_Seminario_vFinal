package ar.edu.unrn.seminario.accesos;

import java.sql.SQLException;
import java.util.List;

import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.modelo.Usuario;
public interface UsuarioDao {
	public static final String Usuarioo = "usuario";
	public static final String contrasena = "contrasena";
	public static final String nombre = "nombre";
	public static final String email = "email";
	public static final String codigo = "codigo";

	void create(Usuario Usuario) throws SQLException;

	void update(Usuario Usuario) throws SQLException, DataEmptyException;

	void remove(String username) throws SQLException;

	void remove(Usuario Usuario) throws SQLException;

	Usuario find(String username) throws DataEmptyException, SQLException;

	List<Usuario> findAll() throws DataEmptyException, SQLException;

}

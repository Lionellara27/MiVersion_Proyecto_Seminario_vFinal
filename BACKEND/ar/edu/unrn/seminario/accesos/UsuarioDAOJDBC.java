package ar.edu.unrn.seminario.accesos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.modelo.Rol;
import ar.edu.unrn.seminario.modelo.Usuario;

public class UsuarioDAOJDBC implements UsuarioDao {

    @Override
    public void create(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuarios(usuario, contraseña, nombre, email, activo, rol) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {
            statement.setString(1, usuario.getUsuario());
            statement.setString(2, usuario.getContrasena());
            statement.setString(3, usuario.getNombre());
            statement.setString(4, usuario.getEmail());
            statement.setBoolean(5, usuario.isActivo());
            statement.setInt(6, usuario.getRol().getCodigo());
            int cantidad = statement.executeUpdate();
            if (cantidad == 0) {
                throw new SQLException("No se pudo insertar el usuario.");
            }
        }
    }

    @Override
    public void update(Usuario usuario) throws SQLException, DataEmptyException {
        String sql = "UPDATE usuarios SET contraseña=?, nombre=?, email=?, activo=?, rol=? WHERE usuario=?";
        Usuario usu = find(usuario.getUsuario());
        if (usu == null) {
            throw new DataEmptyException("Usuario no encontrado para modificar.");
        }
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {
            statement.setString(1, usuario.getContrasena());
            statement.setString(2, usuario.getNombre());
            statement.setString(3, usuario.getEmail());
            statement.setBoolean(4, usuario.isActivo());
            statement.setInt(5, usuario.getRol().getCodigo());
            statement.setString(6, usuario.getUsuario());
            int filasAfectadas = statement.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo modificar el usuario.");
            }
        }
    }

    @Override
    public void remove(String username) throws SQLException {
        String sql = "DELETE FROM usuarios WHERE usuario = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            int cantidad = ps.executeUpdate();
            if (cantidad == 0) {
                throw new SQLException("No se encontró usuario para eliminar: " + username);
            }
        }
    }

    @Override
    public void remove(Usuario usuario) throws SQLException {
        remove(usuario.getUsuario());
    }

    @Override
    public Usuario find(String username) throws SQLException, DataEmptyException {
        String SQL = "SELECT u.usuario, u.contraseña, u.nombre, u.email, u.activo, " +
                "r.codigo AS codigo_rol, r.nombre AS nombre_rol " +
                "FROM usuarios u JOIN roles r ON u.rol = r.codigo " +
                "WHERE u.usuario = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement statement = conn.prepareStatement(SQL)) {
            statement.setString(1, username);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    Rol rol = new Rol(rs.getInt("codigo_rol"), rs.getString("nombre_rol"));
                    Usuario u = new Usuario(rs.getString("usuario"),
                                           rs.getString("contraseña"),
                                           rs.getString("nombre"),
                                           rs.getString("email"),
                                           rol,
                                           rs.getBoolean("activo"));
                    return u;
                }
            }
        }
        return null;
    }

    @Override
    public List<Usuario> findAll() throws SQLException, DataEmptyException {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT u.usuario, u.contraseña, u.nombre, u.email, u.activo, r.codigo, r.nombre AS nombre_rol " +
                "FROM usuarios u JOIN roles r ON u.rol = r.codigo";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Rol rol = new Rol(rs.getInt("codigo"), rs.getString("nombre_rol"));
                Usuario usuario = new Usuario(rs.getString("usuario"),
                                              rs.getString("contraseña"),
                                              rs.getString("nombre"),
                                              rs.getString("email"),
                                              rol,
                                              rs.getBoolean("activo"));
                usuarios.add(usuario);
            }
        }
        return usuarios;
    }
}

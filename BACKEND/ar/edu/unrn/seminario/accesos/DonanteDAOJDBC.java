package ar.edu.unrn.seminario.accesos;

import java.sql.*;
import java.util.*;
import javax.swing.JOptionPane;

import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.modelo.Donante;
import ar.edu.unrn.seminario.modelo.Vivienda;

public class DonanteDAOJDBC implements DonanteDao {

    @Override
    public void create(Donante donante) throws SQLException {
        String sqlInsertDonante = "INSERT INTO donante (dni, nombre, apellido, email, telefono, calle_vivienda, num_dir) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement psDon = conn.prepareStatement(sqlInsertDonante)) {

            psDon.setInt(1, donante.getDni());
            psDon.setString(2, donante.getNombre());
            psDon.setString(3, donante.getApellido());
            psDon.setString(4, donante.getEmail());
            psDon.setLong(5, donante.getTelefono());
            psDon.setString(6, donante.getVivienda().getCalle());
            psDon.setInt(7, donante.getVivienda().getNumero());

            psDon.executeUpdate();
        }
    }

    @Override
    public void update(Donante donante) throws SQLException {
        String sql = "UPDATE donante SET nombre=?, apellido=?, email=?, telefono=?, calle_vivienda=?, num_dir=? WHERE dni=?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, donante.getNombre());
            ps.setString(2, donante.getApellido());
            ps.setString(3, donante.getEmail());
            ps.setLong(4, donante.getTelefono());
            ps.setString(5, donante.getVivienda().getCalle());
            ps.setInt(6, donante.getVivienda().getNumero());
            ps.setInt(7, donante.getDni());

            ps.executeUpdate();
        }
    }

    @Override
    public void remove(int dni) throws SQLException {
        String sql = "DELETE FROM donante WHERE dni=?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, dni);
            ps.executeUpdate();
        }
    }

    @Override
    public Donante find(int dni) throws SQLException {
        String sql = "SELECT * FROM donante WHERE dni=?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, dni);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                // Aquí usamos el constructor con calle y número
                return new Donante(
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getInt("dni"),
                    rs.getString("email"),
                    rs.getLong("telefono"),
                    rs.getString("calle_vivienda"),
                    rs.getInt("num_dir")
                );
            }
        }
        return null; // si no existe
    }

    @Override
    public List<Donante> findAll() throws SQLException {
        List<Donante> lista = new ArrayList<>();
        String sql = "SELECT * FROM donante";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Donante(
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getInt("dni"),
                    rs.getString("email"),
                    rs.getLong("telefono"),
                    rs.getString("calle_vivienda"),
                    rs.getInt("num_dir")
                ));
            }
        }
        return lista;
    }
}
package ar.edu.unrn.seminario.accesos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.EntidadNoEncontradaException;
import ar.edu.unrn.seminario.exception.ErrorDeleteException;
import ar.edu.unrn.seminario.exception.ErrorInsertException;
import ar.edu.unrn.seminario.exception.ErrorUpdateException;
import ar.edu.unrn.seminario.exception.ServiceException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;
import ar.edu.unrn.seminario.modelo.Voluntario;

public class VoluntarioDAOJDBC implements VoluntarioDao {

    @Override
    public void create(Voluntario voluntario) throws SQLException{
        String sql = "INSERT INTO voluntario(DNI, nombre, apellido, tiene_licencia) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setLong(1, voluntario.getDni());
            statement.setString(2, voluntario.getNombre());
            statement.setString(3, voluntario.getApellido());
            statement.setBoolean(4, voluntario.isTieneLicencia()); //
            statement.executeUpdate();
            
        }
    }

    @Override
    public void update(Voluntario voluntario)throws SQLException{
        String sql = "UPDATE voluntario SET nombre=?, apellido=?, tiene_licencia=? WHERE DNI=?";
        Voluntario vol = find(voluntario.getDni());
        if (vol != null) {
            try (Connection conn = ConnectionManager.getConnection();
                 PreparedStatement statement = conn.prepareStatement(sql)) {
                statement.setString(1, voluntario.getNombre());
                statement.setString(2, voluntario.getApellido());
                statement.setBoolean(3, voluntario.isTieneLicencia()); // 
                statement.setLong(4, voluntario.getDni());

                int filasAfectadas = statement.executeUpdate();
                if (filasAfectadas < 0) {
                	 throw new ErrorUpdateException("Error al modificar voluntario");
       
                }
            }
        }
    }

    @Override
    public void remove(int dni) throws SQLException {
        String sqlDeleteLicencia = "DELETE FROM licencia WHERE dni_voluntario = ?";
        String sqlDeleteVoluntario = "DELETE FROM voluntario WHERE dni = ?";

        try (Connection conn = ConnectionManager.getConnection()) {
            conn.setAutoCommit(false); // Inicio transacción
            try {
                try (PreparedStatement ps1 = conn.prepareStatement(sqlDeleteLicencia)) {
                    ps1.setInt(1, dni);
                    ps1.executeUpdate();
                }
                try (PreparedStatement ps2 = conn.prepareStatement(sqlDeleteVoluntario)) {
                    ps2.setInt(1, dni);
                    ps2.executeUpdate();
                }
                conn.commit(); // Confirmar
            } catch (SQLException e) {
                conn.rollback(); // Deshacer si falla
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    @Override
    public Voluntario find(int DNI) throws SQLException {
        Voluntario vol = null;
        String sql = "SELECT * FROM voluntario WHERE DNI = ?";
        
        try (Connection conn = ConnectionManager.getConnection();       
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setInt(1, DNI);
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                //Usamos el nuevo constructor recuperando el boolean de la BD
                vol = new Voluntario(
                    rs.getInt("DNI"), 
                    rs.getString("nombre"), 
                    rs.getString("apellido"),
                    rs.getBoolean("tiene_licencia") 
                );
            }
        } catch (Exception e) {
             throw new SQLException("Error al buscar voluntario: " + e.getMessage());
        }
        return vol;
    }

    @Override
    public List<Voluntario> findAll() throws SQLException {
        List<Voluntario> voluntarios = new ArrayList<>();
        String sql = "SELECT * FROM voluntario";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
             
            while (rs.next()) {
                try {
                    Voluntario u = new Voluntario(
                        rs.getInt("DNI"), 
                        rs.getString("nombre"), 
                        rs.getString("apellido"),
                        rs.getBoolean("tiene_licencia")
                    );
                    voluntarios.add(u);
                } catch (Exception e) {
                    System.err.println("Error al mapear voluntario: " + e.getMessage());
                }
            }
        }
        return voluntarios;
    }

    
    @Override
	public List<Voluntario> finConLicencias() throws SQLException {
		List<Voluntario> voluntarios = new ArrayList<>();
        
        //add 'v.tiene_licencia' al SELECT
        String sql = "SELECT DISTINCT v.DNI, v.nombre, v.apellido, v.tiene_licencia " + 
                     "FROM voluntario v JOIN licencia l ON l.dni_voluntario = v.DNI WHERE l.vigente=1";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                try {
                    Voluntario u = new Voluntario(
                        rs.getInt("DNI"), 
                        rs.getString("nombre"), 
                        rs.getString("apellido"),
                        rs.getBoolean("tiene_licencia")
                    );
                    voluntarios.add(u);
                } catch (Exception e) {
                    System.err.println("Error al cargar voluntario: " + e.getMessage());
                }
            }
        }
        return voluntarios;
	}
}
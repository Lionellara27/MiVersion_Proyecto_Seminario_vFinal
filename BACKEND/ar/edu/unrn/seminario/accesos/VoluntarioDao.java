package ar.edu.unrn.seminario.accesos;

import java.sql.SQLException;
import java.util.List;

import ar.edu.unrn.seminario.modelo.Voluntario;

public interface VoluntarioDao {
    void create(Voluntario voluntario) throws SQLException;
    void update(Voluntario voluntario) throws SQLException;
    void remove(int DNI) throws SQLException;
    Voluntario find(int DNI) throws SQLException;
    List<Voluntario> findAll() throws SQLException;
    
    List<Voluntario> finConLicencias() throws SQLException; // retorna una lista con los voluntarios que tienen la licencia vigente
}

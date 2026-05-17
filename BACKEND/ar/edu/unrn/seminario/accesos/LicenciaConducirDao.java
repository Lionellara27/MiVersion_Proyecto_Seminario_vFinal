package ar.edu.unrn.seminario.accesos;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import ar.edu.unrn.seminario.modelo.LicenciaDeConducir;

public interface LicenciaConducirDao {
    
	void create(LicenciaDeConducir licencia) throws SQLException;
    void update(LicenciaDeConducir licencia); 
    void remove(int dni);    
    Optional<LicenciaDeConducir> find(int dni);   
    List<LicenciaDeConducir> findAll();
    Optional<LicenciaDeConducir> findByDniVoluntario(int dni);

}

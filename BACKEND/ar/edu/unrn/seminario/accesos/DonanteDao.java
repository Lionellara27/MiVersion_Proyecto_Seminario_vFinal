package ar.edu.unrn.seminario.accesos;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import ar.edu.unrn.seminario.modelo.Donante;

public interface DonanteDao {
	void create(Donante donante) throws SQLException;
	 
    void update(Donante donante) throws SQLException;
	    
    void remove(int dni) throws SQLException;
	    
   Donante find(int dni) throws SQLException;
	   
   List<Donante> findAll() throws SQLException;
}

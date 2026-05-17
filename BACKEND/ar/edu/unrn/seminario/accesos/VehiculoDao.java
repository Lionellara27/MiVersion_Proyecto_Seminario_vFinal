package ar.edu.unrn.seminario.accesos;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import ar.edu.unrn.seminario.modelo.Vehiculo;

public interface VehiculoDao {

    void create(Vehiculo vehiculo);

    void update(Vehiculo vehiculo);

    void remove(String patente);

    Optional<Vehiculo> find(String patente) throws SQLException;

    List<Vehiculo> findAll();
    
	void cambiarEstado(String patente);

	boolean tieneOrdenesActivas(String patente);// para saber si se encuentra el siendo utilizdo en ordenes de retiro 

}

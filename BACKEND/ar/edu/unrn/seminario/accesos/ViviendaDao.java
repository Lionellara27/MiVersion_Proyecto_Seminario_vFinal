package ar.edu.unrn.seminario.accesos;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import ar.edu.unrn.seminario.modelo.Vivienda;

public interface ViviendaDao {

 
    void remove(String calle, int numDir);
    Optional<Vivienda> find(String calle, int numDir) throws SQLException;
    List<Vivienda> findAll() throws SQLException;
    public void create(Vivienda vivienda) throws SQLException; // metodo para crear vivienda nose porque noestaba
}

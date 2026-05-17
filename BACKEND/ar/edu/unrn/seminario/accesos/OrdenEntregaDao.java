package ar.edu.unrn.seminario.accesos;

import java.util.List;
import ar.edu.unrn.seminario.modelo.Articulo;
import ar.edu.unrn.seminario.modelo.OrdenEntrega;

public interface OrdenEntregaDao {
    void create(OrdenEntrega ordenEntrega);
    List<OrdenEntrega> findAll() throws Exception; 
    OrdenEntrega findById(int id);
    void updateEstado(int id, int nuevoEstado);
    List<Articulo> obtenerItems(int idOrden);
    void actualizarEstado(int idOrden, int nuevoEstado);
}
package ar.edu.unrn.seminario.accesos;

import java.sql.SQLException;
import java.util.List;
import ar.edu.unrn.seminario.modelo.Donacion;

public interface DonacionDao {
    void update(Donacion donacion) throws SQLException;
    void remove(Long id) throws SQLException;
    Donacion find(Long id) throws SQLException;
    List<Donacion> findAll() throws SQLException;
    public long obtenerUltimoIdDonacion() throws SQLException;
    List<Donacion> findAllByPedidoId(int nroPedido) throws SQLException; //nuevo para las busquedas
    
    List<Object[]> traerPendientesDeClasificacion() throws SQLException;//nuevo para gestion de inventario y articulo
 // Este método va a recibir la conexión 'c' para hacerlo dentro de la transacción segura
    void descontarCantidadRestante(java.sql.Connection c, int idDonacion, int cantidad) throws java.sql.SQLException;
    //para gestionar el stock que se entrega en orden de entrega!
    //trae de la base de datos a la Memoria RAM para mostrarlo en la tabla 
    List<Object[]> obtenerStockDisponible() throws SQLException;
    
}

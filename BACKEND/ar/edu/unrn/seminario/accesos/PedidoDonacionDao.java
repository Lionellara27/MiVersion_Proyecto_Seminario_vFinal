package ar.edu.unrn.seminario.accesos;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import ar.edu.unrn.seminario.exception.EntidadNoEncontradaException;
import ar.edu.unrn.seminario.exception.PedidoInvalidoException;
import ar.edu.unrn.seminario.modelo.Donacion;
import ar.edu.unrn.seminario.modelo.PedidoDeDonacion;

public interface PedidoDonacionDao {
    void create(PedidoDeDonacion pedidoDonacion) throws SQLException;
    void update(PedidoDeDonacion pedidoDonacion) throws SQLException;
    void remove(int nro_pedido) throws SQLException;
    List<PedidoDeDonacion> findAll() throws SQLException;
	PedidoDeDonacion find(int nro_pedido) throws SQLException;
	List<Donacion> findDonaciones(int nro_pedido) throws SQLException;
	
	int obtenerUltimoNumeroDePedido() throws SQLException;
	
	List<PedidoDeDonacion> obtenerPedidosDeDonacionNoAsignados() throws SQLException;
	// pensamos era necesario pero lo resolvimos con el metodo de abajo.
	
	boolean eliminarPedido(int nropedido) throws SQLException;
// para poder eliminar el pedido si retorna true se puede eliminar, sino es porque el pedido ya tiene una orden y esta fue comenzada
}

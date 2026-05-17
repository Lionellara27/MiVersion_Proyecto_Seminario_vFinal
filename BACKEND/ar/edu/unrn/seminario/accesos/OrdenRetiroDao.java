package ar.edu.unrn.seminario.accesos;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.EntidadNoEncontradaException;
import ar.edu.unrn.seminario.modelo.OrdenDeRetiro;

public interface OrdenRetiroDao {
    void create(OrdenDeRetiro ordenRetiro) throws SQLException;
    void update(OrdenDeRetiro ordenRetiro) throws SQLException;
    void remove(int nroDeOrden) throws SQLException;
    OrdenDeRetiro find(int nroDeOrden) throws SQLException;
    List<OrdenDeRetiro> findAll() throws SQLException;
    
	List<OrdenDeRetiro> findAllOrdenesNoFinalizadas() throws SQLException;// lo uso para poder agregarle visitas ya que retornara las ordenes que todavia no finalizaron
    Date findPrimeraVisita(int nroOrden) throws SQLException;// dada la orden retornara su fecha de realizacion (primera visita)
	int estadoOrden(int nroPedido)throws SQLException; // retorna el estado de la orden, al metodo lo uso para listar los pedidos de donacion
	// retorna pendiente== 0, ejecucion== 1, finalizado==2  si no es ninguno de esos que retorne otro 

	
	//NUEVO para el retiro de cosas progresivo
	void marcarComoFinalizada(int nroOrden) throws SQLException, EntidadNoEncontradaException; 
}

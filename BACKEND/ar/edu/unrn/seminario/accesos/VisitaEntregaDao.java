package ar.edu.unrn.seminario.accesos;

import java.sql.SQLException;
import java.util.List;
import ar.edu.unrn.seminario.modelo.VisitaEntrega;

public interface VisitaEntregaDao {
	int create(VisitaEntrega visita) throws SQLException;
	List<VisitaEntrega> findAll();
    List<VisitaEntrega> findByBeneficiario(int idBeneficiario);
    
    void guardarDetalleVisita(int idVisita, String producto, int cantidad);
    int sumarEntregasAnteriores(int idOrden, String producto);
    
}
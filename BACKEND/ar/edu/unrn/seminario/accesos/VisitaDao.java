package ar.edu.unrn.seminario.accesos;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.EntidadNoEncontradaException;
import ar.edu.unrn.seminario.exception.ErrorDeleteException;
import ar.edu.unrn.seminario.exception.ErrorInsertException;
import ar.edu.unrn.seminario.exception.ErrorUpdateException;
import ar.edu.unrn.seminario.exception.ServiceException;
import ar.edu.unrn.seminario.modelo.Visita;

public interface VisitaDao {
    void create(Visita visita) throws  ErrorInsertException, EntidadNoEncontradaException, ServiceException;
    void update(Visita visita) throws  ServiceException, ErrorUpdateException, EntidadNoEncontradaException, DataEmptyException;
    void remove(Long id) throws ServiceException, ErrorDeleteException; 
    Visita find(Long id) throws ServiceException, EntidadNoEncontradaException, DataEmptyException;
    List<Visita> findAll() throws ServiceException, EntidadNoEncontradaException, DataEmptyException ;
}

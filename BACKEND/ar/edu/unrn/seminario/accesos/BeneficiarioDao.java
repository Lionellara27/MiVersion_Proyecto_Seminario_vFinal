package ar.edu.unrn.seminario.accesos;

import java.util.List;
import ar.edu.unrn.seminario.modelo.Beneficiario;
import ar.edu.unrn.seminario.exception.BeneficiarioException;
import ar.edu.unrn.seminario.exception.EntidadNoEncontradaException;
/* Importamos tus excepciones de base de datos */
import ar.edu.unrn.seminario.exception.ErrorInsertException;
import ar.edu.unrn.seminario.exception.ErrorUpdateException;
import ar.edu.unrn.seminario.exception.ErrorDeleteException;

public interface BeneficiarioDao {

    // crREAR
    void crear(Beneficiario beneficiario) throws BeneficiarioException, ErrorInsertException;

    //LEER
    Beneficiario buscarPorId(Integer id) throws BeneficiarioException;
    
    List<Beneficiario> listarActivos() throws BeneficiarioException;
    
    List<Beneficiario> listarTodos() throws BeneficiarioException;

    //aCTUALIZAR
    void modificar(Beneficiario beneficiario) throws BeneficiarioException, ErrorUpdateException;

    // ESTADO (Activar / Desactivar) ¿¿¿
    void cambiarEstado(Integer id, boolean activo) throws BeneficiarioException, ErrorUpdateException;

    // ELIMINAR 
    void eliminar(Integer id) throws BeneficiarioException, ErrorDeleteException;
}
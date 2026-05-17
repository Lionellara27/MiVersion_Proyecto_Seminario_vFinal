package ar.edu.unrn.seminario.mapper;

import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;

public interface Mapper<E, D> {
	E dtoAEntidad(D dto) throws DataEmptyException, ValorInvalidoException;
	D entidadADto(E Entidad);
	
}

package ar.edu.unrn.seminario.mapper;

import ar.edu.unrn.seminario.dto.ViviendaDTO;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;
import ar.edu.unrn.seminario.modelo.Vivienda;

public class ViviendaMapper implements Mapper<Vivienda, ViviendaDTO>{
	@Override
	public Vivienda dtoAEntidad(ViviendaDTO dto) throws ValorInvalidoException, DataEmptyException {
		if(dto == null) return null;
		Vivienda vivienda = new Vivienda();
		vivienda.setCalle(dto.getCalle());
		vivienda.setNumDir(dto.getNumDir());
		return vivienda;
	}

	@Override
	public ViviendaDTO entidadADto(Vivienda entidad) {
		if(entidad == null) return null;
		return new ViviendaDTO(entidad.getCalle(),entidad.getNumDir());
	}

}

package ar.edu.unrn.seminario.mapper;

import ar.edu.unrn.seminario.dto.VoluntarioDTO;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;
import ar.edu.unrn.seminario.modelo.Voluntario;

public class VoluntarioMapper implements Mapper<Voluntario, VoluntarioDTO>{

	public Voluntario dtoAEntidad(VoluntarioDTO dto) throws DataEmptyException, ValorInvalidoException {
		 if(dto == null) return null;
		 Voluntario vol = new Voluntario();
		 vol.setNombre(dto.getNombre());
		 vol.setApellido(dto.getApellido());
		 vol.setDni(dto.getDNI());		 
		 
		 
		 //muevo para lo de lalicencia
		 vol.setTieneLicencia(dto.isTieneLicencia());
		return vol;
	}

	public VoluntarioDTO entidadADto(Voluntario entidad) {
		if(entidad == null) return null;
		return new VoluntarioDTO(entidad.getDni(), entidad.getNombre(), entidad.getApellido(), entidad.isTieneLicencia());	
	}

}
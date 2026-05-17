package ar.edu.unrn.seminario.mapper;

import ar.edu.unrn.seminario.dto.VehiculoDTO;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.modelo.Vehiculo;

public class VehiculoMapper implements Mapper<Vehiculo, VehiculoDTO> {
	
		public Vehiculo dtoAEntidad(VehiculoDTO dto) throws DataEmptyException {
			if(dto == null) return null;
			Vehiculo vehiculo = new Vehiculo();
			vehiculo.setPatente(dto.getPatente());
			vehiculo.setEstado(dto.isEstado());
			vehiculo.setTipo(dto.getTipo());
			vehiculo.setMantenimiento(dto.isMantenimiento());
			return vehiculo;
		}

		public VehiculoDTO entidadADto(Vehiculo entidad) {
			if (entidad == null) return null;
			 return new VehiculoDTO(
				            entidad.getPatente(),
				            entidad.isEstado(),
				            entidad.getTipo(),
				            entidad.isMantenimiento()
				        );
		}
	}


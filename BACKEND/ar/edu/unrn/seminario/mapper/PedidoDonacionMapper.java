package ar.edu.unrn.seminario.mapper;

import java.util.ArrayList;
import java.util.stream.Collectors;

import ar.edu.unrn.seminario.dto.PedidoDonacionDTO;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.PedidoInvalidoException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;
import ar.edu.unrn.seminario.modelo.Donante;
import ar.edu.unrn.seminario.modelo.PedidoDeDonacion;

public class PedidoDonacionMapper{
	private DonacionMapper donacionMapper = new DonacionMapper();
	
	public PedidoDeDonacion dtoAEntidad(PedidoDonacionDTO dto, Donante donante) throws PedidoInvalidoException{
		if (dto == null) return null;

	    PedidoDeDonacion entidad = new PedidoDeDonacion();
	    entidad.setDonante(donante);
	    entidad.setFechaEmision(dto.getFechaEmision());
	    entidad.setNeedVehiculoDeCarga(dto.isNeedVehiculoDeCarga());	    
	    	if (dto.getDonaciones() == null) {
	    	    entidad.setDonaciones(new ArrayList<>());}
	   		else {
	   		    entidad.setDonaciones(dto.getDonaciones().stream()
	   		            .map(donacionMapper::dtoAEntidad)
	   		            .collect(Collectors.toList()));
	   		}
	    return entidad;
	}

	public PedidoDonacionDTO entidadADto(PedidoDeDonacion entidad) {
		if (entidad == null) return null;

	    PedidoDonacionDTO dto = new PedidoDonacionDTO();
	    dto.setdniDonante(entidad.getDonante().getDni());
	    dto.setFechaEmision(entidad.getFechaEmision());
	    dto.setNeedVehiculoDeCarga(entidad.isNeedVehiculoDeCarga());
	    dto.setNroPedido(entidad.getNroPedido());
	    dto.setDonaciones(
	        entidad.getDonaciones().stream()
	            .map(donacionMapper::entidadADto)
	            .collect(Collectors.toList())
	    );
	    return dto;
	}

}

package ar.edu.unrn.seminario.mapper;

import ar.edu.unrn.seminario.dto.DonacionDTO;
import ar.edu.unrn.seminario.exception.MapperException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;
import ar.edu.unrn.seminario.modelo.Donacion;

public class DonacionMapper implements Mapper<Donacion, DonacionDTO>{

	@Override
    public Donacion dtoAEntidad(DonacionDTO dto){
        if(dto == null) return null;
        try {
            Donacion donacion = new Donacion();
            // 1. Mapeamos el ID para no perder la referencia si es una edición
            donacion.setId(dto.getId()); 
            
            donacion.setTipo(dto.getTipo());
            donacion.setCantidad(dto.getCantidad());
            donacion.setCantidadRestante(dto.getCantidadRestante()); // El nuevo campo
            donacion.setPuntuacion(dto.getPuntuacion());
            donacion.setNroPedido(dto.getNroPedido());
            
            return donacion;
        } catch(ValorInvalidoException e) {
            throw new MapperException("Error al mapear DonacionDTO: " + e.getMessage(), e);
        }
    }

    @Override
    public DonacionDTO entidadADto(Donacion entidad) {
        if(entidad == null) return null;

        // 2. ACTUALIZAMOS EL CONSTRUCTOR DEL DTO
        return new DonacionDTO(
            entidad.getTipo(),
            entidad.getCantidad(),
            entidad.getCantidadRestante(), // <-NUEVOOOOO parametro
            entidad.getPuntuacion(),
            entidad.getNroPedido(),
            entidad.getId()
        );
    }
}
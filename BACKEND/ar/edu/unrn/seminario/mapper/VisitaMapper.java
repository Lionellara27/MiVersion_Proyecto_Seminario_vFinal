package ar.edu.unrn.seminario.mapper;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrn.seminario.dto.VisitaDTO;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.modelo.OrdenDeRetiro;
import ar.edu.unrn.seminario.modelo.Visita;

public class VisitaMapper{

    public VisitaDTO entidadADto(Visita entidad) {
        if (entidad == null) return null;
        return new VisitaDTO(
                entidad.getId(),
                entidad.getFechaDeVisita(),
                entidad.getHoraDeVisita(),
                entidad.getOrden().getnOrden(),
                entidad.getObservaciones(),
                entidad.isOrdenFinalizada()
        );
    }
    
    public Visita dtoAEntidad(VisitaDTO dto, OrdenDeRetiro orden) throws DataEmptyException {
        if (dto == null) return null;
        Visita visita = new Visita(orden, dto.getObservaciones(), dto.isOrdenFinalizada());
        return visita;
    }
    
    public List<VisitaDTO> entidadesADtos(List<Visita> entidades) {
        List<VisitaDTO> dtos = new ArrayList<>();
        if (entidades != null) {
            for (Visita v : entidades) {
                dtos.add(entidadADto(v));
            }
        }
        return dtos;
    }
    public List<Visita> dtosAEntidades(List<VisitaDTO> dtos, OrdenDeRetiro orden) throws DataEmptyException {
        List<Visita> entidades = new ArrayList<>();
        if (dtos != null) {
            for (VisitaDTO vdto : dtos) {
                entidades.add(dtoAEntidad(vdto, orden));
            }
        }
        return entidades;
    }
}

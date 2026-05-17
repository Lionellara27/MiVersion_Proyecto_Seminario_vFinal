package ar.edu.unrn.seminario.mapper;

import java.util.Optional;

import ar.edu.unrn.seminario.dto.OrdenDeRetiroDTO;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.modelo.OrdenDeRetiro;
import ar.edu.unrn.seminario.modelo.PedidoDeDonacion;
import ar.edu.unrn.seminario.modelo.Vehiculo;
import ar.edu.unrn.seminario.modelo.Voluntario;

public class OrdenRetiroMapper{
	private final VisitaMapper visitaMapper = new VisitaMapper();
	
    public OrdenDeRetiro dtoAEntidad(OrdenDeRetiroDTO dto, Voluntario voluntario, PedidoDeDonacion pedido, Optional<Vehiculo> vehiculoOpt) throws DataEmptyException {
        if (dto == null) return null;
        OrdenDeRetiro orden = new OrdenDeRetiro();
        orden.setnOrden(dto.getnOrden());
        orden.setFechaRealizacion(dto.getFechaRealizacion());
        orden.setEstado(dto.getEstado());
        orden.setVoluntario(voluntario);
        orden.setPedido(pedido);
        vehiculoOpt.ifPresent(orden::setVehiculo);
        if (dto.getVisitas() != null && !dto.getVisitas().isEmpty()) {
            orden.setVisitas(visitaMapper.dtosAEntidades(dto.getVisitas(), orden));
        }
        return orden;
    }

    public OrdenDeRetiroDTO entidadADto(OrdenDeRetiro entidad) {
        if (entidad == null) return null;
        OrdenDeRetiroDTO dto = new OrdenDeRetiroDTO(
                entidad.getnOrden(),
                entidad.getFechaRealizacion(),
                entidad.getEstado(),
                entidad.getVoluntario() != null ? entidad.getVoluntario().getDni() : 0,
                entidad.getPedido() != null ? entidad.getPedido().getNroPedido() : 0,
                entidad.getVehiculo() != null ? entidad.getVehiculo().getPatente() : null
        );
        if (entidad.getVisitas() != null && !entidad.getVisitas().isEmpty()) {
            dto.setVisitas(visitaMapper.entidadesADtos(entidad.getVisitas()));
        }
        return dto;
    }
}

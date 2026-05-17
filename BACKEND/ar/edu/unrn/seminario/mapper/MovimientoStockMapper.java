package ar.edu.unrn.seminario.mapper;

import ar.edu.unrn.seminario.dto.MovimientoStockDTO;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;
import ar.edu.unrn.seminario.modelo.MovimientoStock;

public class MovimientoStockMapper implements Mapper<MovimientoStock, MovimientoStockDTO> {

    @Override
    public MovimientoStock dtoAEntidad(MovimientoStockDTO dto) throws DataEmptyException, ValorInvalidoException {
        if (dto == null) return null;
        return new MovimientoStock(
            dto.getId(),
            dto.getFecha(),
            dto.getTipo(),
            dto.getCantidad(),
            dto.getIdArticulo(),
            dto.getReferencia()
        );
    }

    @Override
    public MovimientoStockDTO entidadADto(MovimientoStock entidad) {
        if (entidad == null) return null;
        
        // Nota: nombreArticulo vendrá null por defecto, 
        // se debe setear manualmente en la API si se necesita
        return new MovimientoStockDTO(
            entidad.getId(),
            entidad.getFecha(),
            entidad.getTipo(),
            entidad.getCantidad(),
            entidad.getIdArticulo(),
            entidad.getReferencia(),
            null 
        );
    }
}
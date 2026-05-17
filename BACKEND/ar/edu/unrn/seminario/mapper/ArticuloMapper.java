package ar.edu.unrn.seminario.mapper;

import ar.edu.unrn.seminario.dto.ArticuloDTO;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;
import ar.edu.unrn.seminario.modelo.Articulo;

public class ArticuloMapper implements Mapper<Articulo, ArticuloDTO> {

    @Override
    public Articulo dtoAEntidad(ArticuloDTO dto) throws DataEmptyException, ValorInvalidoException {
        if (dto == null) return null;
        
        // Creamos la entidad
        Articulo articulo = new Articulo();
        
        // Mapeamos campo por campo
        articulo.setId(dto.getId());
        articulo.setNombre(dto.getNombre());
        articulo.setIdCategoria(dto.getIdCategoria());
        articulo.setCantidad(dto.getCantidad());
        articulo.setStockMinimo(dto.getStockMinimo());
        
        return articulo;
    }

    @Override
    public ArticuloDTO entidadADto(Articulo entidad) {
        if (entidad == null) return null;

        // Usamos el constructor del DTO para crear la respuesta
        return new ArticuloDTO(
            entidad.getId(),
            entidad.getNombre(),
            entidad.getIdCategoria(),
            entidad.getCantidad(),
            entidad.getStockMinimo()
        );
    }
}
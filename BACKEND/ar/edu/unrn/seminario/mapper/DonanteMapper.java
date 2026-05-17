package ar.edu.unrn.seminario.mapper;

import ar.edu.unrn.seminario.dto.DonanteDTO;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.MapperException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;
import ar.edu.unrn.seminario.modelo.Donante;

public class DonanteMapper implements Mapper<Donante, DonanteDTO> {

    private ViviendaMapper viviendaMapper = new ViviendaMapper();

    @Override
    public Donante dtoAEntidad(DonanteDTO dto) {
        if (dto == null)
            return null;

        try { // Constructor con calle y numDir
            return new Donante(
                    dto.getNombre(),
                    dto.getApellido(),
                    dto.getDni(),
                    dto.getEmail(),
                    dto.getTelefono(),
                    dto.getDireccion(),
                    dto.getNumDirec()
            );

        } catch (Exception e) {
            throw new MapperException("Error al cargar los datos", e);
        }
    }

    @Override
    public DonanteDTO entidadADto(Donante entidad) {
        if (entidad == null)
            return null;

        try {
            return new DonanteDTO(
                    entidad.getNombre(),
                    entidad.getApellido(),
                    entidad.getDni(),
                    entidad.getEmail(),
                    entidad.getTelefono(),
                    entidad.getVivienda().getCalle(),
                    entidad.getVivienda().getNumDir()
            );

        } catch (Exception e) {
            throw new MapperException("Error mapeando Donante → DonanteDTO", e);
        }
    }
}


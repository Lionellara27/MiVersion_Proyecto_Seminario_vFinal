package ar.edu.unrn.seminario.mapper;

import ar.edu.unrn.seminario.dto.LicenciaConducirDTO;
import ar.edu.unrn.seminario.exception.MapperException;
import ar.edu.unrn.seminario.modelo.LicenciaDeConducir;

public class LicenciaConducirMapper implements Mapper<LicenciaDeConducir, LicenciaConducirDTO> {

    @Override
    public LicenciaDeConducir dtoAEntidad(LicenciaConducirDTO dto) throws MapperException {
        if (dto == null) return null;

        LicenciaDeConducir licencia;

        if (dto.getId() != null) {
            licencia = new LicenciaDeConducir(
                    dto.getId(),
                    dto.isVigente(),
                    dto.getFechaDeVencimiento(),
                    dto.getCategoria(),
                    dto.getDniVoluntario()   
            );
        } else {
          
            licencia = new LicenciaDeConducir(
                    dto.getFechaDeVencimiento(),
                    dto.getCategoria(),
                    dto.getDniVoluntario()   
            );
            licencia.setVigente(dto.isVigente());
        }

        return licencia;
    }

    @Override
    public LicenciaConducirDTO entidadADto(LicenciaDeConducir entidad) {
        if (entidad == null) return null;

        return new LicenciaConducirDTO(
                entidad.getId(),
                entidad.isVigente(),
                entidad.getFechaDeVencimiento(),
                entidad.getCategoria(),
                entidad.getDniVoluntario()  
        );
    }
}

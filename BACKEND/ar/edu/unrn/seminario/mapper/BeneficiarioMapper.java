package ar.edu.unrn.seminario.mapper;

import ar.edu.unrn.seminario.dto.BeneficiarioDTO;
import ar.edu.unrn.seminario.modelo.Beneficiario;
// Importamos tus excepciones para mantener la firma del método igual que en Voluntario
import ar.edu.unrn.seminario.exception.DataEmptyException; 
import ar.edu.unrn.seminario.exception.ValorInvalidoException;

public class BeneficiarioMapper implements Mapper<Beneficiario, BeneficiarioDTO> {

    @Override
    public Beneficiario dtoAEntidad(BeneficiarioDTO dto) throws DataEmptyException, ValorInvalidoException {
        if (dto == null) return null;

        Beneficiario b = new Beneficiario();
        
        // Asignamos usando los Setters (igual que en tu ejemplo de Voluntario)
        b.setId(dto.getId());
        b.setNombre(dto.getNombre());
        b.setCalle(dto.getCalle());
        b.setNumero(dto.getNumero());
        b.setTelefono(dto.getTelefono());
        b.setObservaciones(dto.getObservaciones());
        b.setDniCuit(dto.getDniCuit());
        b.setEmail(dto.getEmail());
        b.setTipo(dto.getTipo());
        b.setActivo(dto.isActivo());
        
        return b;
    }

    @Override
    public BeneficiarioDTO entidadADto(Beneficiario entidad) {
        if (entidad == null) return null;

        // Usamos el constructor completo del DTO
        return new BeneficiarioDTO(
                entidad.getId(),
                entidad.getNombre(),
                entidad.getCalle(),
                entidad.getNumero(),
                entidad.getTelefono(),
                entidad.getObservaciones(),
                entidad.getDniCuit(),
                entidad.getEmail(),
                entidad.getTipo(),
                entidad.isActivo()
        );
    }
}
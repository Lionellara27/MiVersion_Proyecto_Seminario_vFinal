package ar.edu.unrn.seminario.mapper; // O donde tengas tus mappers

import ar.edu.unrn.seminario.dto.VisitaEntregaDTO;
import ar.edu.unrn.seminario.modelo.VisitaEntrega;

public class VisitaEntregaMapper {

    public static VisitaEntregaDTO toDTO(VisitaEntrega modelo) {
        if (modelo == null) return null;
        
        VisitaEntregaDTO dto = new VisitaEntregaDTO();
        dto.setId(modelo.getId());
        
        if (modelo.getOrden() != null) 
            dto.setIdOrden(modelo.getOrden().getId());
            
        if (modelo.getBeneficiario() != null) 
        	dto.setNombreBeneficiario(modelo.getBeneficiario().getNombre()); // Solo Nombre
        
        if (modelo.getVoluntario() != null) 
            dto.setNombreVoluntario(modelo.getVoluntario().getNombre() + " " + modelo.getVoluntario().getApellido());
            
        dto.setFecha(modelo.getFecha());
        dto.setObservacion(modelo.getObservacion());
        dto.setExitosa(modelo.isExitosa());
        
        return dto;
    }
    
    // El toModel es más complejo porque requiere buscar en la BD, 
    // generalmente se hace en la API/Servicio recibiendo el DTO y los IDs.
}
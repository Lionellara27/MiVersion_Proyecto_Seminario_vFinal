package ar.edu.unrn.seminario.mapper;

import java.util.ArrayList;
import java.util.List;
import ar.edu.unrn.seminario.dto.ArticuloDTO;
import ar.edu.unrn.seminario.dto.OrdenEntregaDTO;
import ar.edu.unrn.seminario.modelo.Articulo;
import ar.edu.unrn.seminario.modelo.OrdenEntrega;

public class OrdenEntregaMapper {

    // De Entidad (Modelo) a DTO (Vista)
    public OrdenEntregaDTO toDTO(OrdenEntrega domain) {
        // 1. Mapeo de campos básicos (Strings calculados)
        String nombreBen = (domain.getBeneficiario() != null) ? domain.getBeneficiario().getNombre() : "Desconocido";
        String nombreVol = (domain.getVoluntario() != null) ? domain.getVoluntario().getNombre() + " " + domain.getVoluntario().getApellido() : "Sin asignar";
        String patente = (domain.getVehiculo() != null) ? domain.getVehiculo().getPatente() : "A pie";

        // 2. Creamos el DTO base
        OrdenEntregaDTO dto = new OrdenEntregaDTO(
            domain.getId(),
            domain.getFecha(),
            nombreBen,
            nombreVol,
            patente,
            domain.getEstado()
        );

        // 3. ¡IMPORTANTE! Seteamos los IDs crudos también (útil para lógica interna)
        if (domain.getBeneficiario() != null) dto.setIdBeneficiario(domain.getBeneficiario().getId());
        if (domain.getVoluntario() != null) dto.setDniVoluntario(domain.getVoluntario().getDni());

        // 4. MAPEO DE LA LISTA (Aquí está la magia) ✨
        List<ArticuloDTO> itemsDTO = new ArrayList<>();
        
        if (domain.getItemsParaEntregar() != null) {
            for (Articulo art : domain.getItemsParaEntregar()) {
                // Convertimos cada Articulo de Modelo a DTO
                // (Asumo que ArticuloDTO tiene un constructor compatible)
                ArticuloDTO artDTO = new ArticuloDTO(art.getId(), art.getNombre(), art.getCantidad());
                // Si ArticuloDTO tiene más campos (ej: código), agregalos acá.
                
                itemsDTO.add(artDTO);
            }
        }
        
        // 5. Guardamos la lista llena en el DTO
        dto.setItems(itemsDTO);

        return dto;
    }
}
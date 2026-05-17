package ar.edu.unrn.seminario.dto;

import java.util.Date;
import java.util.List;

public class VisitaEntregaDTO {
    private int id;
    private int idOrden;           // Para relacionar fácil
    private String nombreBeneficiario;
    private String nombreVoluntario;
    private Date fecha;
    private String observacion;
    private boolean exitosa;
    
    private List<ArticuloDTO> itemsEntregados;

    public VisitaEntregaDTO() { 
    	
    }

    // Getters y Setters
    
    public List<ArticuloDTO> getItemsEntregados() {
        return itemsEntregados;
    }

    public void setItemsEntregados(List<ArticuloDTO> itemsEntregados) {
        this.itemsEntregados = itemsEntregados;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdOrden() { return idOrden; }
    public void setIdOrden(int idOrden) { this.idOrden = idOrden; }

    public String getNombreBeneficiario() { return nombreBeneficiario; }
    public void setNombreBeneficiario(String nombreBeneficiario) { this.nombreBeneficiario = nombreBeneficiario; }

    public String getNombreVoluntario() { return nombreVoluntario; }
    public void setNombreVoluntario(String nombreVoluntario) { this.nombreVoluntario = nombreVoluntario; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }

    public boolean isExitosa() { return exitosa; }
    public void setExitosa(boolean exitosa) { this.exitosa = exitosa; }
}
package ar.edu.unrn.seminario.modelo;

import java.util.Date;

public class VisitaEntrega {
    private int id;
    private OrdenEntrega orden;
    private Beneficiario beneficiario;
    private Voluntario voluntario;
    private Date fecha;
    private String observacion;
    private boolean exitosa;

    // Constructor vacío
    public VisitaEntrega() { }

    // Constructor para crear
    public VisitaEntrega(OrdenEntrega orden, Beneficiario beneficiario, Voluntario voluntario, Date fecha, String observacion, boolean exitosa) {
        this.orden = orden;
        this.beneficiario = beneficiario;
        this.voluntario = voluntario;
        this.fecha = fecha;
        this.observacion = observacion;
        this.exitosa = exitosa;
    }

    // Constructor completo (desde BD)
    public VisitaEntrega(int id, OrdenEntrega orden, Beneficiario beneficiario, Voluntario voluntario, Date fecha, String observacion, boolean exitosa) {
        this.id = id;
        this.orden = orden;
        this.beneficiario = beneficiario;
        this.voluntario = voluntario;
        this.fecha = fecha;
        this.observacion = observacion;
        this.exitosa = exitosa;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public OrdenEntrega getOrden() { return orden; }
    public void setOrden(OrdenEntrega orden) { this.orden = orden; }

    public Beneficiario getBeneficiario() { return beneficiario; }
    public void setBeneficiario(Beneficiario beneficiario) { this.beneficiario = beneficiario; }

    public Voluntario getVoluntario() { return voluntario; }
    public void setVoluntario(Voluntario voluntario) { this.voluntario = voluntario; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }

    public boolean isExitosa() { return exitosa; }
    public void setExitosa(boolean exitosa) { this.exitosa = exitosa; }
}
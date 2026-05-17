package ar.edu.unrn.seminario.dto;

import java.util.Date;

public class LicenciaConducirDTO {

    private Integer id;
    private boolean vigente;
    private Date fechaDeVencimiento;
    private String categoria;

    // 🔥 Necesario para relacionarla con el voluntario
    private Integer dniVoluntario;

    // Constructor completo (usado cuando viene de la BD)
    public LicenciaConducirDTO(Integer id, boolean vigente, Date fechaDeVencimiento,
                               String categoria, Integer dniVoluntario) {
        this.id = id;
        this.vigente = vigente;
        this.fechaDeVencimiento = fechaDeVencimiento;
        this.categoria = categoria;
        this.dniVoluntario = dniVoluntario;
    }

    // Constructor para crear la licencia desde UI (sin id)
    public LicenciaConducirDTO(boolean vigente, Date fechaDeVencimiento,
                               String categoria, Integer dniVoluntario) {
        this(null, vigente, fechaDeVencimiento, categoria, dniVoluntario);
    }

    // Getters y setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public boolean isVigente() { return vigente; }
    public void setVigente(boolean vigente) { this.vigente = vigente; }

    public Date getFechaDeVencimiento() { return fechaDeVencimiento; }
    public void setFechaDeVencimiento(Date fechaDeVencimiento) { this.fechaDeVencimiento = fechaDeVencimiento; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public Integer getDniVoluntario() { return dniVoluntario; }
    public void setDniVoluntario(Integer dniVoluntario) { this.dniVoluntario = dniVoluntario; }
}

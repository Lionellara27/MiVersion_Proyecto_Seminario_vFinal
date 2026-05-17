package ar.edu.unrn.seminario.dto;

public class VehiculoDTO {

    private String patente;
    private boolean estado;
    private String tipo;
    private boolean mantenimiento;


    public VehiculoDTO(String patente, boolean estado, String tipo, boolean mantenimiento) {
        this.patente = patente;
        this.estado = estado;
        this.tipo = tipo;
        this.mantenimiento = mantenimiento;
    }

    // Getters y Setters
    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public boolean isMantenimiento() {
        return mantenimiento;
    }

    public void setMantenimiento(boolean mantenimiento) {
        this.mantenimiento = mantenimiento;
    }


    @Override
    public String toString() {
        return "VehiculoDTO{" +
                "patente='" + patente + '\'' +
                ", estado=" + estado +
                ", tipo='" + tipo + '\'' +
                ", mantenimiento=" + mantenimiento +
                '}';
    }
}

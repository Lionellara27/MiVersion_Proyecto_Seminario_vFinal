package ar.edu.unrn.seminario.dto;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrdenEntregaDTO {
    // Variables normales
    private int id;
    private Date fechaCreacion;
    private String nombreBeneficiario;
    private String nombreVoluntario;
    private String patenteVehiculo;
    private int estado;
    
    // Datos importantes (IDs)
    private int idBeneficiario;
    private int dniVoluntario;

    // LA MOCHILA (Mover acá arriba para orden)
    private List<ArticuloDTO> items;

    // CONSTRUCTOR VACÍO (EL ARREGLO ESTÁ ACÁ 👇)
    public OrdenEntregaDTO() { 
    	this.items = new ArrayList<>(); // <--- ESTO EVITA EL CRASH
    }

    public OrdenEntregaDTO(int id, Date fechaCreacion, String nombreBeneficiario, String nombreVoluntario, String patenteVehiculo, int estado, int idBeneficiario, int dniVoluntario) {
        this.id = id;
        this.fechaCreacion = fechaCreacion;
        this.nombreBeneficiario = nombreBeneficiario;
        this.nombreVoluntario = nombreVoluntario;
        this.patenteVehiculo = patenteVehiculo;
        this.estado = estado;
        this.idBeneficiario = idBeneficiario;
        this.dniVoluntario = dniVoluntario;
    }
    
    // Constructor reducido
    public OrdenEntregaDTO(int id, Date fechaCreacion, String nombreBeneficiario, String nombreVoluntario, String patenteVehiculo, int estado) {
        this.id = id;
        this.fechaCreacion = fechaCreacion;
        this.nombreBeneficiario = nombreBeneficiario;
        this.nombreVoluntario = nombreVoluntario;
        this.patenteVehiculo = patenteVehiculo;
        this.estado = estado;
    }

  //set

    public void setId(int id) {
        this.id = id;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public void setNombreBeneficiario(String nombreBeneficiario) {
        this.nombreBeneficiario = nombreBeneficiario;
    }

    public void setNombreVoluntario(String nombreVoluntario) {
        this.nombreVoluntario = nombreVoluntario;
    }

    public void setPatenteVehiculo(String patenteVehiculo) {
        this.patenteVehiculo = patenteVehiculo;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public void setIdBeneficiario(int idBeneficiario) {
        this.idBeneficiario = idBeneficiario;
    }

    public void setDniVoluntario(int dniVoluntario) {
        this.dniVoluntario = dniVoluntario;
    }

    //get

    public int getId() {
        return id;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public String getNombreBeneficiario() {
        return nombreBeneficiario;
    }

    public String getNombreVoluntario() {
        return nombreVoluntario;
    }

    public String getPatenteVehiculo() {
        return patenteVehiculo;
    }

    public int getEstado() {
        return estado;
    }

    public int getIdBeneficiario() {
        return idBeneficiario;
    }

    public int getDniVoluntario() {
        return dniVoluntario;
    }
    
    

    public java.util.List<ArticuloDTO> getItems() {
        return items;
    }

    public void setItems(java.util.List<ArticuloDTO> items) {
        this.items = items;
    }
}
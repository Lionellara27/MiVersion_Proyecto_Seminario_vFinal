package ar.edu.unrn.seminario.modelo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrdenEntrega {
    private int id;
    private Date fecha;
    private Beneficiario beneficiario; // Relación con Beneficiario
    private Voluntario voluntario;     // Relación con Voluntario
    private Vehiculo vehiculo;         // Relación con Vehículo (puede ser null)
    private int estado;                // 0: Pendiente, 1: Finalizada, etc.
    private List<Articulo> itemsParaEntregar;


    public OrdenEntrega(int id, Date fecha, Beneficiario beneficiario, Voluntario voluntario, Vehiculo vehiculo, int estado) {
        this.id = id;
        this.fecha = fecha;
        this.beneficiario = beneficiario;
        this.voluntario = voluntario;
        this.vehiculo = vehiculo;
        this.estado = estado;
        this.itemsParaEntregar = new ArrayList<>();
    }

    public void agregarArticulo(Articulo articulo) {
        if (this.itemsParaEntregar == null) {
            this.itemsParaEntregar = new ArrayList<>();
        }
        this.itemsParaEntregar.add(articulo);
    }
    
    public OrdenEntrega() {
    	this.itemsParaEntregar = new ArrayList<>();
    }

  //set

    public void setId(int id) {
        this.id = id;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public void setBeneficiario(Beneficiario beneficiario) {
        this.beneficiario = beneficiario;
    }

    public void setVoluntario(Voluntario voluntario) {
        this.voluntario = voluntario;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    //get

    public int getId() {
        return id;
    }

    public Date getFecha() {
        return fecha;
    }

    public Beneficiario getBeneficiario() {
        return beneficiario;
    }

    public Voluntario getVoluntario() {
        return voluntario;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public int getEstado() {
        return estado;
    }
    

    // Getters y Setters
    public List<Articulo> getItemsParaEntregar() {
        return itemsParaEntregar;
    }

    public void setItemsParaEntregar(List<Articulo> items) {
        this.itemsParaEntregar = items;
    }
    
}

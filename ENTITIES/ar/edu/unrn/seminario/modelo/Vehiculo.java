package ar.edu.unrn.seminario.modelo;

import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;

public class Vehiculo {
	private String patente;
    private boolean estado;
    private String tipo; 
    private boolean mantenimiento;
    
    public Vehiculo() {}
    
    public Vehiculo(String patente, boolean estado, String tipo, boolean mantenimiento) throws DataEmptyException {
    	if(patente==null) {  		
        		throw new DataEmptyException("La patente no puede ser vacia");
        	}
        this.patente = patente;
        this.estado = estado;
        this.tipo = tipo;
        this.mantenimiento = mantenimiento;
    }
        public  Vehiculo modificarVehiculo(String patente, int capacidadDeCarga, boolean estado) throws DataEmptyException{
        	if(patente==null) {  		
        		throw new DataEmptyException("La patente no puede ser vacia");
        	}
        this.patente = patente;
        this.estado = estado;
        return this;
    }
    public void darDeBajaVehiculo(){
        this.estado = false;
    }
    
    public String getTipo() {
    	return tipo;
    }
    public void cambiarEstado() {
    	Boolean estado = this.isEstado();
    	this.estado = !estado;
    			
    }
   
    public boolean isMantenimiento() {
		return mantenimiento;
	}
	public void setMantenimiento(boolean mantenimiento) {
		this.mantenimiento = mantenimiento;
	}
	public void setPatente(String patente) throws DataEmptyException {
		if(patente==null) {  		
    		throw new DataEmptyException("La patente no puede ser vacia");
    	}
		this.patente = patente;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getPatente() {
        return patente;
    }
    public boolean consultarMantenimiento() {
        return mantenimiento;
    }
    public boolean isEstado() {
        return estado;
    }
}

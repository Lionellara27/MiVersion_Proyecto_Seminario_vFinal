package ar.edu.unrn.seminario.modelo;

import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;

public class Voluntario {
    private int dni;
    private String nombre;
    private String apellido;
    
    //NUEVO 
    private boolean tieneLicencia;

    public Voluntario() {
    }

    public Voluntario(int dni, String nombre, String apellido, boolean tieneLicencia) throws ValorInvalidoException, DataEmptyException {
    	if(dni<0) {
    		throw new ValorInvalidoException("el dni debe ser un numero positivo");
    	}
    	if(nombre==null) {
    		throw new DataEmptyException("El nombre no puede ser vacio");
    	}
    	if(apellido==null) {
    		throw new DataEmptyException("El apellido no puede ser vacio");
    	}
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.tieneLicencia = tieneLicencia;
    }

    public void setDni(int dni) throws ValorInvalidoException {
    	if(dni<0) {
    		throw new ValorInvalidoException("el dni debe ser un numero positivo");
    	}
        this.dni = dni;
    }

    public void setNombre(String nombre) throws DataEmptyException {
    	if(nombre==null) {
    		throw new DataEmptyException("El nombre no puede ser vacio");
    	}
        this.nombre = nombre;
    }

    public void setApellido(String apellido) throws DataEmptyException {
    	if(apellido==null) {
    		throw new DataEmptyException("El apellido no puede ser vacio");
    	}
        this.apellido = apellido;
    }

    public String obtenerNombreCompleto() {
        return (this.nombre + " " + this.apellido);
    }

    public int getDni() {
        return this.dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }
    
    //nuevos getter y setters para la licencia
    public boolean isTieneLicencia() {
        return tieneLicencia;
    }

    public void setTieneLicencia(boolean tieneLicencia) {
        this.tieneLicencia = tieneLicencia;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Voluntario other = (Voluntario) obj;
        return dni == other.dni;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(dni);
    }

    @Override
    public String toString() {
        return "Voluntario [dni=" + dni + ", nombre=" + nombre + ", apellido=" + apellido + ", tieneLicencia=" + tieneLicencia + "]";
    }
}

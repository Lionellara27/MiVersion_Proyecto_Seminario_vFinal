package ar.edu.unrn.seminario.dto;

import java.util.List;

import ar.edu.unrn.seminario.modelo.Vivienda;

public class DonanteDTO {
    private String nombre;
    private String apellido;
    private int dni;
    private String email;
    private long telefono;
    private String direccion; // Podemos tomar info de Vivienda como String
    private int numDirec;
    // Constructor
   public DonanteDTO(String nombre, String apellido, int dni, String email, long telefono, 
                      String direccion, int numDirec) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
        this.numDirec = numDirec;
   }
    public ViviendaDTO getVivienda(){
    	ViviendaDTO viv= new ViviendaDTO(this.direccion, this.numDirec);
    	return viv;
    }
    // Getters y setters
    public String getNombre() {
        return nombre;
    }
	public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getTelefono() {
        return telefono;
    }

    public void setTelefono(long telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

	public int getNumDirec() {
		return numDirec;
	}

	public void setNumDirec(int numDirec) {
		this.numDirec = numDirec;
	}
	@Override
	public String toString() {
		return  nombre + " " + apellido + " dni:" + dni;
	}
    
	
}

package ar.edu.unrn.seminario.dto;

public class VoluntarioDTO {
	private  int DNI;
	private String nombre;
	private String apellido;
	
	//nuevo para probar lo de licencia:
	private boolean tieneLicencia;

	public VoluntarioDTO(int dNI, String nombre, String apellido, boolean tieneLicencia) {
		DNI = dNI;
		this.nombre = nombre;
		this.apellido = apellido;
		this.tieneLicencia = tieneLicencia;
	}

	public int getDNI() {
		return DNI;
	}

	public void setDNI(int dNI) {
		DNI = dNI;
	}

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
	
	//nuevo para la licencia
	public boolean isTieneLicencia() {
        return tieneLicencia;
    }

	@Override
	public String toString() {
		return nombre + " " + apellido + " - DNI:" + DNI;
	}
	
	
	
}

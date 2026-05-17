package ar.edu.unrn.seminario.modelo;

import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.StateChangeException;

public class Usuario {
	private String usuario;
	private String contrasena;
	private String nombre;
	private String email;
	private Rol rol;
	private boolean activo;

	public Usuario(String usuario, String contrasena, String nombre, String email, Rol rol,boolean activo ) throws DataEmptyException {
		if(usuario.isEmpty()|| usuario.isBlank()) {
			throw new DataEmptyException("Usuario es un campo obligatorio");
		}
		this.usuario = usuario;
		if(contrasena.isEmpty()|| contrasena.isBlank()) {
			throw new DataEmptyException("Contraseña es un campo obligatorio");
		}
		this.contrasena = contrasena;
		if(nombre.isEmpty()|| nombre.isBlank()) {
			throw new DataEmptyException("Nombre es un campo obligatorio");
		}
		
		this.nombre = nombre;
		this.email = email;
		this.rol = rol;
		this.activo = activo;
		
	}

	public Usuario(String usuario, String contrasena) throws DataEmptyException {
		if(usuario.isEmpty()|| usuario.isBlank()) {
			throw new DataEmptyException("Usuario es un campo obligatorio");
		}
		if(contrasena.isEmpty()|| contrasena.isBlank()) {
			throw new DataEmptyException("Contraseña es un campo obligatorio");
		}
		
		this.usuario = usuario;
		this.contrasena = contrasena;
	}

	public Usuario(String usuario2, String nombre2, String email2, boolean activo2, Rol rol2) throws DataEmptyException {
		if(usuario.isEmpty()|| usuario.isBlank()) {
			throw new DataEmptyException("Usuario es un campo obligatorio");
		}
		if(nombre.isEmpty()|| nombre.isBlank()) {
			throw new DataEmptyException("Nombre es un campo obligatorio");
		}
	    this.usuario = usuario2;
	    this.nombre = nombre2;
	    this.email = email2;
	    this.activo = activo2;
	    this.rol = rol2;
	}


	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) throws DataEmptyException {
		if(usuario.isEmpty()|| usuario.isBlank()) {
			throw new DataEmptyException("Usuario es un campo obligatorio");
		}
		this.usuario = usuario;
	}

	public String getContrasena() {
		
		return contrasena;
	}

	public void setContrasena(String contrasena) throws DataEmptyException {
		if(contrasena.isEmpty()|| contrasena.isBlank()) {
			throw new DataEmptyException("Contraseña es un campo obligatorio");
		}
		this.contrasena = contrasena;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) throws DataEmptyException {
		if(nombre.isEmpty()|| nombre.isBlank()) {
			throw new DataEmptyException("Nombre es un campo obligatorio");
		}
		this.nombre = nombre;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) throws DataEmptyException {

	    if (email == null || email.isBlank()) {
	        throw new DataEmptyException("El email no puede estar vacío.");
	    }

	    this.email = email;
	}

	public Rol getRol() {
		return rol;
	}

	public void setRol(Rol rol) {
		this.rol = rol;
	}

	public boolean isActivo() {
		return activo;
	}

	public String obtenerEstado() {
		return isActivo() ? "ACTIVO" : "INACTIVO";
	}

	public void activar() throws StateChangeException{
		if (isActivo()) {
			throw new StateChangeException(" ya se encuentra activo");
		}
			this.activo = true;		
	}	

	public void desactivar() throws StateChangeException {
		if (!isActivo()) {
			throw new StateChangeException("ya se encuentra inactivo");
		}
			this.activo = false;
	}

	
	@Override
	public String toString() { 
		return "Usuario [" + (usuario != null ? "usuario=" + usuario + ", " : "")
				+ (nombre != null ? "nombre=" + nombre : "") + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((usuario == null) ? 0 : usuario.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Usuario other = (Usuario) obj;
		if (usuario == null) {
			if (other.usuario != null)
				return false;
		} else if (!usuario.equals(other.usuario))
			return false;
		return true;
	}

}

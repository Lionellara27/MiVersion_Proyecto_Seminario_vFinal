package ar.edu.unrn.seminario.modelo;

import java.util.Date;

public class Notificacion {
	 private String mensaje;
	    private Date fechaEnvio;
	    
	    public Notificacion(String mensaje) {
	        this.mensaje = mensaje;
	        this.fechaEnvio = new Date();
	    }
	    public void enviarMensaje(String mensaje) {
	        this.mensaje = mensaje;
	        this.fechaEnvio = new Date();
	    }
		public String getMensaje() {
			return mensaje;
		}
		public void setMensaje(String mensaje) {
			this.mensaje = mensaje;
		}
		public Date getFechaEnvio() {
			return fechaEnvio;
		}
		public void setFechaEnvio(Date fechaEnvio) {
			this.fechaEnvio = fechaEnvio;
		}
}
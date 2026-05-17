package ar.edu.unrn.seminario.exception;

/* Es para cuando intentan hacer algo que no deberían poder hacer, por ejemplo: registrar un voluntario con DNI duplicado*/

public class OperacionNoPermitida extends RuntimeException{
	private static final long serialVersionUID = 1L;
	
	public OperacionNoPermitida(String message) {
		super(message);
	}
	
	public OperacionNoPermitida(String message, Throwable cause) {
		super(message, cause);
	}

}

package ar.edu.unrn.seminario.exception;

/*para cuando buscas algo, por ejemplo, un voluntario por dni o una licencia por numero y no existe */

public class ErrorDeConexionException extends RuntimeException{

	private static final long serialVersionUID = 1L;

	public ErrorDeConexionException(String message) {
		super(message);
	}

	public ErrorDeConexionException(String message, Throwable cause) {
		super(message, cause);
	}

}

package ar.edu.unrn.seminario.exception;

/*cuando la licencia está vencida, sin categoría, o el titular es nulo.*/

public class LicenciaInvalidaException extends RuntimeException{

	private static final long serialVersionUID = 1L;

	public LicenciaInvalidaException(String message) {
		super(message);
	}

	public LicenciaInvalidaException(String message, Throwable cause) {
		super(message, cause);
	}

}

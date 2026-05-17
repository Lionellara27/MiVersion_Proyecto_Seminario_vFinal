package ar.edu.unrn.seminario.exception;

/*cuando el voluntario tiene datos inválidos, dni negativo, nombre vacío, etc.*/
public class VoluntarioInvalidoException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public VoluntarioInvalidoException(String mensaje) {
		super(mensaje);
	}

	public VoluntarioInvalidoException(String mensaje, Throwable causa) {
		super(mensaje, causa);
	}
	

}

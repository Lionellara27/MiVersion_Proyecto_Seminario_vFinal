package ar.edu.unrn.seminario.exception;
/*para cuando buscas algo, por ejemplo, un voluntario por dni o una licencia por numero y no existe*/

public class EntidadNoEncontradaException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public EntidadNoEncontradaException(String msj) {
		super(msj);
	}

	public EntidadNoEncontradaException(String msj, Throwable causa) {
		super(msj,causa);
	}
	

}

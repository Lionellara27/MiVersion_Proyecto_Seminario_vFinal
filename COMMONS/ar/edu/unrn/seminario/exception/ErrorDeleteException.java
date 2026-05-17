package ar.edu.unrn.seminario.exception;

public class ErrorDeleteException extends RuntimeException {

	public ErrorDeleteException() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ErrorDeleteException(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}
	public ErrorDeleteException(String mensaje, Throwable causa) {
		super(mensaje, causa);
	}

}

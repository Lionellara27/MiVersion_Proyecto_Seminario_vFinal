package ar.edu.unrn.seminario.exception;

public class MapperException extends RuntimeException {
	public MapperException() {
        super();
    }

    public MapperException(String mensaje) {
        super(mensaje);
    }

    public MapperException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

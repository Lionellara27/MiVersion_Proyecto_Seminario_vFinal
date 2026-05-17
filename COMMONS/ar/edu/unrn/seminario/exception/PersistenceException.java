package ar.edu.unrn.seminario.exception;

public class PersistenceException extends RuntimeException {

    public PersistenceException() {
        super();
    }

    public PersistenceException(String mensaje) {
        super(mensaje);
    }

    public PersistenceException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

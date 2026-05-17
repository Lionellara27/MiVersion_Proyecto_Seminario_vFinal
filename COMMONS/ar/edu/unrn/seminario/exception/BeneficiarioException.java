package ar.edu.unrn.seminario.exception;

public class BeneficiarioException extends Exception {

    private static final long serialVersionUID = 1L;

    // Constructor para pasar solo un mensaje (ej: "Error al guardar el beneficiario")
    public BeneficiarioException(String message) {
        super(message);
    }

    // Constructor para pasar mensaje + la causa original (ej: Error de SQL)
    public BeneficiarioException(String message, Throwable cause) {
        super(message, cause);
    }
}
package ar.edu.unrn.seminario.exception;

import java.sql.SQLException;

public class PedidoInvalidoException extends RuntimeException{
	
	public PedidoInvalidoException(String mensaje) {
        super(mensaje);
    }

	public PedidoInvalidoException(String mensaje, Throwable causa) {
		super(mensaje, causa);
	}
}

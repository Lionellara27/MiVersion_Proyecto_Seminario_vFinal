package ar.edu.unrn.seminario.exception;

public class DonanteInvalidoException extends RuntimeException {
 public DonanteInvalidoException(String msg) {
     super(msg);
 }

 public DonanteInvalidoException(String msg, Throwable cause) {
     super(msg, cause);
 }
}
//Excep propia que expone la Persistence hacia arriba


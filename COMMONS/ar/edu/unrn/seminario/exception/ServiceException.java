package ar.edu.unrn.seminario.exception;

import java.lang.reflect.Executable;

public class ServiceException extends RuntimeException {

	public ServiceException() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ServiceException(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}
	
	public ServiceException(String message, Throwable t) {
		super(message,t);
		// TODO Auto-generated constructor stub
	}
	

}

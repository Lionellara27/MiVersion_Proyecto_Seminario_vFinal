package ar.edu.unrn.seminario.modelo;

import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;

public class Vivienda {
	 private String calle;
	 private int numDir;
	 
	 	public Vivienda() {}
	 	
	    public Vivienda(String calle, int numero) throws DataEmptyException, ValorInvalidoException {
	    	if(calle == null) {
	    		throw new DataEmptyException("el nombre de la calle no puede ser vacia");
	    	}
	    	if(numero <0) {
	    		throw new ValorInvalidoException("el numero de la calle debe ser valido");
	    	}
	        this.calle = calle;
	        this.numDir = numero;
	    }
	    public String getCalle() {
	        return calle;
	    }	    
	    public int getNumero() {
	        return numDir;
	    }
		public int getNumDir() {
			return numDir;
		}
		public void setNumDir(int numDir) throws ValorInvalidoException {
			if(numDir <0) {
	    		throw new ValorInvalidoException("el numero de la calle debe ser valido");
	    	}
			this.numDir = numDir;
		}
		public void setCalle(String calle) throws DataEmptyException {
			if(calle == null) {
	    		throw new DataEmptyException("el nombre de la calle no puede ser vacia");
	    	}
			this.calle = calle;
		}
	    
	    
}

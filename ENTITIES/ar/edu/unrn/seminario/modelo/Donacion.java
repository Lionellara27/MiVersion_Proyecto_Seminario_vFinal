package ar.edu.unrn.seminario.modelo;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;

public class Donacion {
	//private static long cont= 0; se va porque tenemos bd
	private long id; //-> para la bd
    public static final int ROPA = 1;
    public static final int MUEBLES = 2;
    public static final int ALIMENTOS = 3;
    public static final int JUGUETES = 4;
    public static final int ELECTRODOMESTICOS = 5;
    public static final int MEDICAMENTOS = 6;
    public static final int LIBROS = 7;
    public static final int UTILES = 8;
    public static final int HIGIENE = 9;
    public static final int BEBES = 10;
    public static final int LIMPIEZA = 11;
    public static final int OTRO = 12;
		private int tipo;
	    private int cantidad;
	    private int cantidadRestante; // nuevo para poder retirar por partes
	    private double puntuacion;
	    private int  nroPedido; // es la fk de orden de pedido 
	    
	    public Donacion() {
	    }
	    
	    public Donacion(int id, int tipo, int cantidad, int cantidadRestante, double puntuacion, int nroPedido) throws DataEmptyException, ValorInvalidoException{
	        validarTipo(tipo);
	        validarCantidad(cantidad);
	        validarPuntuacion(puntuacion);
	    	this.id = id;
	        this.tipo = tipo;
	        this.cantidad = cantidad;
	        this.cantidadRestante = cantidadRestante; // <--- ASIGNAMOS LO QUE VIENE DE LA BASE
	        this.puntuacion = puntuacion;
	        this.nroPedido = nroPedido;
	    }

		public Donacion(int tipo, int cantidad) throws DataEmptyException, ValorInvalidoException{
			validarTipo(tipo);
	        validarCantidad(cantidad);
			this.tipo = tipo;
	        this.cantidad = cantidad;
	        this.cantidadRestante = cantidad; // <--- NACE LLENA
	       // this.id = cont;
	        //cont++;
	    }
	    
		public Donacion(int tipo, int cantidad, double puntuacion, int nroPedido) throws DataEmptyException, ValorInvalidoException {
			validarTipo(tipo);
	        validarCantidad(cantidad);
	        validarPuntuacion(puntuacion);
			this.tipo = tipo;
			this.cantidad = cantidad;
			this.cantidadRestante = cantidad; // <--- NACE LLENA
			this.puntuacion = puntuacion;
			//this.id =cont;
			 //cont++;
			this.nroPedido = nroPedido;
		}		
		//Validaciones para no repetir codigo
		
		/* no anda
		private void validarCantidad(int tipo) throws ValorInvalidoException {
			if (cantidad <= 0) {
				throw new ValorInvalidoException("La cantidad debe ser mayor a cero");
			}}
			*/
		//validar arreglado
		private void validarCantidad(int cantidadAValidar) throws ValorInvalidoException {
		    // Evaluamos el VALOR QUE ENTRA, no 'this.cantidad'
		    if (cantidadAValidar <= 0) { 
		        throw new ValorInvalidoException("La cantidad debe ser mayor a cero");
		    }
		}
		
		private void validarPuntuacion(double puntuacion) throws ValorInvalidoException {
			if(puntuacion <= 0 || puntuacion > 10) {
				throw new ValorInvalidoException("La puntuacion debe estar entre 1 y 10");
			}}
		private void validarTipo(int tipo) throws ValorInvalidoException {
			if (tipo < 1 || tipo > 12) {
	            throw new ValorInvalidoException("El tipo de donacion es invalido.");
			}}
			
		public void setPuntuacion(double puntuacion) throws ValorInvalidoException {
			validarPuntuacion(puntuacion);
			this.puntuacion = puntuacion;
		}
		
		public void setTipo(int tipo) throws ValorInvalidoException{
			validarTipo(tipo);
			this.tipo = tipo;
		}
		
		public void setCantidad(int cantidad) throws ValorInvalidoException{
			validarCantidad(cantidad);
			this.cantidad = cantidad;
		}
		
		
		//este inicializar ya no se usa
		/*public static void inicializarContador(long ultimoNumero) {
	        cont = ultimoNumero;
	    }*/
		
		public void setNroPedido(int nroPedido) {
			this.nroPedido = nroPedido;
		}

		public int getNroPedido() {return nroPedido;}
		public long getId() {return id;}
		public int getTipo() { return tipo; }
	    public int getCantidad() { return cantidad; }
	    public double getPuntuacion() {return puntuacion;}


		public void setId(long id) {
			this.id = id;
		}

		// MÉTODOS PARA GESTIÓN DE STOCK

	    public int getCantidadRestante() {
	        return cantidadRestante;
	    }

	    public void setCantidadRestante(int cantidadRestante) {
	        this.cantidadRestante = cantidadRestante;
	    }
	    //------------------------------
	    
		@Override
	    public String toString() {
	        return tipo + ": " + cantidad + " unidades";
	    }
		
		
		/**
	     * Descuenta del stock disponible.
	     * @param cantidadARetirar Cuanto se lleva el voluntario.
	     */
	    public void retirarStock(int cantidadARetirar) throws ValorInvalidoException {
	        if (cantidadARetirar <= 0) {
	            throw new ValorInvalidoException("La cantidad a retirar debe ser mayor a 0.");
	        }
	        if (cantidadARetirar > this.cantidadRestante) {
	            throw new ValorInvalidoException("No podés retirar " + cantidadARetirar + 
	                    " unidades. Solo quedan " + this.cantidadRestante + " disponibles.");
	        }
	        
	        // Aquí ocurre la magia: Resta simple de enteros
	        this.cantidadRestante -= cantidadARetirar;
	    }
}

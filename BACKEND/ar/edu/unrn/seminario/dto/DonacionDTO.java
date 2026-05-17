package ar.edu.unrn.seminario.dto;

public class DonacionDTO {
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
	private double puntuacion;
	private int cantidad;
	private int cantidadRestante; //NUEVO 
	private long id;
	private int  nroPedido;
	
	public DonacionDTO(int tipo,int cantidad, int cantidadRestante, double puntacion,int nroPedido, long id) {
	   this.tipo=tipo;
	   this.puntuacion=puntacion;
	   this.nroPedido = nroPedido;
	   this.cantidad = cantidad;
	   this.cantidadRestante = cantidadRestante;
	   this.id = id;
	}
	
	//NUEVOS GETTER Y SETTER
    public int getCantidadRestante() {
        return cantidadRestante;
    }

    public void setCantidadRestante(int cantidadRestante) {
        this.cantidadRestante = cantidadRestante;
    }
    //---------
	public int getTipo() {
		return tipo;
	}
	public void setTipo(int tipo) {
		this.tipo = tipo;
	}
	public double getPuntuacion() {
		return puntuacion;
	}
	public void setPuntuacion(double puntuacion) {
		this.puntuacion = puntuacion;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public int getNroPedido() {
		return nroPedido;
	}
	public void setNroPedido(int nroPedido) {
		this.nroPedido = nroPedido;
	}
	
	
}

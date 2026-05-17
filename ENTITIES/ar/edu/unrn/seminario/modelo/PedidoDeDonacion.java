package ar.edu.unrn.seminario.modelo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import ar.edu.unrn.seminario.exception.PedidoInvalidoException;

public class PedidoDeDonacion {
	private static int cont = 0;
	private int nroPedido;
    private Donante donante;
    private Date fechaEmision;
    private boolean needVehiculoDeCarga;
    private List<Donacion> donaciones;


    public PedidoDeDonacion(Donante donante, boolean needVehiculoDeCarga, List<Donacion> donaciones)throws PedidoInvalidoException {
        validarDonante(donante);
        validarFecha(new Date());  // auto-generada
        validarListaDonaciones(donaciones);
        //this.nroPedido = ++cont; hace que salte al pedo los nro de orden creo verificar
        this.donante = donante;
        this.needVehiculoDeCarga = needVehiculoDeCarga;
        this.fechaEmision = new Date();
        this.donaciones = new ArrayList<>(donaciones);
    }

    public PedidoDeDonacion() {
        this.nroPedido = ++cont;
        this.fechaEmision = new Date();
        this.donaciones = new ArrayList<>();
    }

    public static void inicializarContador(int ultimoNumero) {
        cont = ultimoNumero;
    }

    //validaciones privadas para no repetir codigo
    private void validarDonante(Donante d) throws PedidoInvalidoException {
        if (d == null) {
            throw new PedidoInvalidoException("El donante no puede ser nulo.");
        }
    }

    private void validarFecha(Date fecha) throws PedidoInvalidoException {
        if (fecha == null) {
            throw new PedidoInvalidoException("La fecha de emisión no puede ser nula.");
        }
    }

    private void validarListaDonaciones(List<Donacion> lista) throws PedidoInvalidoException {
        if (lista == null) {
            throw new PedidoInvalidoException("La lista de donaciones no puede ser nula.");
        }
    }

    private void validarDonacionIndividual(Donacion d) throws PedidoInvalidoException {
        if (d == null) {
            throw new PedidoInvalidoException("No se puede agregar una donación nula.");
        }
    }

    //setters

    public void setDonante(Donante donante) throws PedidoInvalidoException {
        validarDonante(donante);
        this.donante = donante;
    }

    public void setFechaEmision(Date fechaEmision) throws PedidoInvalidoException {
        validarFecha(fechaEmision);
        this.fechaEmision = fechaEmision;
    }

    public void setDonaciones(List<Donacion> donaciones) throws PedidoInvalidoException {
        validarListaDonaciones(donaciones);
        this.donaciones = donaciones;
    }

    public void agregarDonacion(Donacion unaDonacion) throws PedidoInvalidoException {
        validarDonacionIndividual(unaDonacion);
        this.donaciones.add(unaDonacion);
    }
    public void setNroPedido(int nroPedido) {
        this.nroPedido = nroPedido;
    }
    public int getNroPedido() {
        return nroPedido;
    }
    public Donante getDonante() {
        return donante;
    }
    public Date getFechaEmision() {
        return fechaEmision;
    }
    public boolean isNeedVehiculoDeCarga() {
        return needVehiculoDeCarga;
    }
    public void setNeedVehiculoDeCarga(boolean needVehiculoDeCarga) {
        this.needVehiculoDeCarga = needVehiculoDeCarga;
    }
    public List<Donacion> getDonaciones() {
        return donaciones;
    }
}

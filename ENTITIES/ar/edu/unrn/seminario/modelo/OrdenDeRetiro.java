package ar.edu.unrn.seminario.modelo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import ar.edu.unrn.seminario.exception.DataEmptyException;

public class OrdenDeRetiro {
    public static final int PENDIENTE = 0;
    public static final int EN_EJECUCION = 1;
    public static final int COMPLETADO = 2;
    
    private static int cont = 1;
    private int nOrden;
    private Date fechaEmision;
    private Date fechaRealizacion;
    private int estado;
    private Voluntario voluntario;
    private PedidoDeDonacion pedido;
    private Vehiculo vehiculo;
    private List<Visita> visitas = new ArrayList<>();

    public OrdenDeRetiro(Date fechaEmision, Date fechaRealizacion, int estado, Voluntario voluntario,
                         PedidoDeDonacion pedido, Vehiculo vehiculo) throws DataEmptyException {
    	if (voluntario == null) {
    	    throw new DataEmptyException("El voluntario no puede ser null.");
    	}
    	if (pedido == null) {
    	    throw new DataEmptyException("El Pedido no puede ser null.");
    	}
        this.nOrden = cont++;
        this.fechaEmision = new Date();
        this.fechaRealizacion = null;
        this.estado = estado;
        this.voluntario = voluntario;
        this.pedido = pedido;
        this.vehiculo = vehiculo;
    }

    public OrdenDeRetiro(int nOrden, Date fechaEmision, Date fechaRealizacion, int estado, Voluntario voluntario,
                         PedidoDeDonacion pedido, Vehiculo vehiculo) throws DataEmptyException {
    	if (voluntario == null) {
    	    throw new DataEmptyException("El voluntario no puede ser null.");
    	}
    	if (pedido == null) {
 	    throw new DataEmptyException("El Pedido no puede ser null.");
    	}
        this.nOrden = nOrden;
        this.fechaEmision = new Date();
        this.fechaRealizacion = null;
        this.estado = estado;
        this.voluntario = voluntario;
        this.pedido = pedido;
        this.vehiculo = vehiculo;
    }

    public OrdenDeRetiro() {
    }

    public int getnOrden() {
        return nOrden;
    }

    public void setnOrden(int nOrden) {
        this.nOrden = nOrden;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Date getFechaRealizacion() {
        return fechaRealizacion;
    }

    public void setFechaRealizacion(Date fechaRealizacion) {
        this.fechaRealizacion = fechaRealizacion;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public Voluntario getVoluntario() {
    	
        return voluntario;
    }

    public void setVoluntario(Voluntario voluntario) throws DataEmptyException {
    	if (voluntario == null) {
    	    throw new DataEmptyException("El voluntario no puede ser null.");
    	}
        this.voluntario = voluntario;
    }

    public PedidoDeDonacion getPedido() {
        return pedido;
    }

    public void setPedido(PedidoDeDonacion pedido) throws DataEmptyException {
    	if (pedido == null) {
     	    throw new DataEmptyException("El Pedido no puede ser null.");
    	}
        this.pedido = pedido;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public List<Visita> getVisitas() {
        return visitas;
    }

    public void setVisitas(List<Visita> visitas) {
        this.visitas = visitas;
    }

    public void añadirVisita(Visita visita) {
        if (this.estado != COMPLETADO) {
            this.visitas.add(visita);
            this.estado = EN_EJECUCION;
        } else {
            System.out.println("Se recolectaron todas las donaciones");
        }
    }

    public void finalizarPedido() {
        this.estado = COMPLETADO;
    }

    public String obtenerTipo() {
        return switch (estado) {
            case PENDIENTE -> "PENDIENTE";
            case EN_EJECUCION -> "EN EJECUCION";
            case COMPLETADO -> "COMPLETADO";
            default -> "DESCONOCIDO";
        };
    }
}

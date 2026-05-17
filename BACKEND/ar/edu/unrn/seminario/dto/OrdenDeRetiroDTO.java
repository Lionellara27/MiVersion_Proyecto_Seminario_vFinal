package ar.edu.unrn.seminario.dto;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrdenDeRetiroDTO {

    private int nOrden;
    private Date fechaEmision;
    private Date fechaRealizacion;
    private int estado;
    private int dniVoluntario;
    private int pedidoId;
    private String patente;
    private List<VisitaDTO> visitas = new ArrayList<>();

    public OrdenDeRetiroDTO(int nOrden, Date fechaRealizacion, int estado, int dniVoluntario, int pedidoId, String patente) {
        this.nOrden = nOrden;
        this.fechaEmision = new Date();
        this.fechaRealizacion = fechaRealizacion;
        this.estado = estado;
        this.dniVoluntario = dniVoluntario;
        this.pedidoId = pedidoId;
        this.patente = patente;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String fechaFormateada = (this.fechaEmision != null) ? sdf.format(this.fechaEmision) : "Sin fecha";
        return "Pedido Nº " + this.pedidoId + " - Fecha: " + fechaFormateada;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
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

    public int getDniVoluntario() {
        return dniVoluntario;
    }

    public void setDniVoluntario(int dniVoluntario) {
        this.dniVoluntario = dniVoluntario;
    }

    public int getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(int pedidoId) {
        this.pedidoId = pedidoId;
    }

    public List<VisitaDTO> getVisitas() {
        return visitas;
    }

    public void setVisitas(List<VisitaDTO> visitas) {
        this.visitas = visitas;
    }
}

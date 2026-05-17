package ar.edu.unrn.seminario.dto;

import java.sql.Time;
import java.util.Date;

public class VisitaDTO {
    private long id;
    private Date fechaDeVisita;
    private Time horaDeVisita;
    private int nroOrden;
    private String observaciones;
    private boolean ordenFinalizada;

    public VisitaDTO(long id, Date fechaDeVisita, Time horaDeVisita,int nroOrden, String observaciones, boolean ordenFinalizada) {
        this.id = id;
        this.fechaDeVisita = fechaDeVisita;
        this.horaDeVisita = horaDeVisita;
        this.nroOrden = nroOrden;
        this.observaciones = observaciones;
        this.ordenFinalizada = ordenFinalizada;
    }
    public VisitaDTO(int nroOrden, String observaciones, boolean ordenFinalizada) {
        this.nroOrden = nroOrden;
        this.observaciones = observaciones;
        this.ordenFinalizada = ordenFinalizada;
    }
    public boolean isOrdenFinalizada() {
		return ordenFinalizada;
	}

	public void setOrdenFinalizada(boolean ordenFinalizada) {
		this.ordenFinalizada = ordenFinalizada;
	}

	public void setNroOrden(int nroOrden) {
		this.nroOrden = nroOrden;
	}

	public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Date getFechaDeVisita() {
        return fechaDeVisita;
    }

    public void setFechaDeVisita(Date fechaDeVisita) {
        this.fechaDeVisita = fechaDeVisita;
    }

    public Time getHoraDeVisita() {
        return horaDeVisita;
    }

    public void setHoraDeVisita(Time horaDeVisita) {
        this.horaDeVisita = horaDeVisita;
    }


    public int getNroOrden() {
        return nroOrden;
    }

    public void setnroOrden(int nroOrden) {
        this.nroOrden = nroOrden;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}

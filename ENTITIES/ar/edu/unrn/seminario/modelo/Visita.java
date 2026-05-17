package ar.edu.unrn.seminario.modelo;
import java.sql.Time;
import java.util.Date;

import ar.edu.unrn.seminario.exception.DataEmptyException;
public class Visita implements Comparable<Visita> {
	 private static int cont= 1;
	 
	 private long id;
	 private Date fechaDeVisita;
	 private Time horaDeVisita;
	 private boolean ordenFinalizada;
	 private OrdenDeRetiro orden;
	 private String observaciones;
	   
	 public Visita() {
		 this.fechaDeVisita = new Date(); 
		 this.horaDeVisita = new Time(System.currentTimeMillis()); 
		 cont++;
	 }
	 
	 public Visita(long id, boolean ordenFinalizada, OrdenDeRetiro orden, String observaciones) throws DataEmptyException {
		 if (orden == null) {
			  throw new DataEmptyException("La orden de retiro no puede ser vacia");
		 }
		this.id = id;
		this.ordenFinalizada = ordenFinalizada;
		this.orden = orden;
		this.observaciones = observaciones;
		 this.fechaDeVisita = new Date(); 
		 this.horaDeVisita = new Time(System.currentTimeMillis()); 
	}

	 public Visita(OrdenDeRetiro orden, String observaciones,  boolean ordenFinalizada) throws DataEmptyException {
		 if (orden == null) {
			  throw new DataEmptyException("La orden de retiro no puede ser vacia");
		 }
		    this.fechaDeVisita = new Date(); 
		    this.horaDeVisita = new Time(System.currentTimeMillis()); 
		    this.orden = orden;
		    this.observaciones = observaciones;
		    this.id = cont;
		    this.ordenFinalizada= ordenFinalizada;
		    cont++;
		}
	 
	 public boolean isOrdenFinalizada() {
		return ordenFinalizada;
	}

	 public void setOrdenFinalizada(boolean ordenFinalizada) {
		 this.ordenFinalizada = ordenFinalizada;
	 }

	 public void setOrden(OrdenDeRetiro orden) throws DataEmptyException {
		 if (orden == null) {
			  throw new DataEmptyException("La orden de retiro no puede ser vacia");
		 }
		 this.orden = orden;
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
	 public OrdenDeRetiro getOrden() {
		 return orden;
	 }
	 public void setOrdenDeRetiro(OrdenDeRetiro pedido) throws DataEmptyException {
		 if (orden == null) {
			  throw new DataEmptyException("La orden de retiro no puede ser vacia");
		 }
		 this.orden = pedido;
	 }
	 public String getObservaciones() {
		 return observaciones;
	 }
	 public void setObservaciones(String observaciones) {
		 this.observaciones = observaciones;
	 }

	 @Override
	 public int compareTo(Visita o) {		
		return Long.compare(this.id, o.getId());
	 } 

	    
}


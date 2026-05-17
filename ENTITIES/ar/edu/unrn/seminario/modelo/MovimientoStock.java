package ar.edu.unrn.seminario.modelo;

import java.util.Date;

public class MovimientoStock {

    private Integer id;
    private Date fecha;
    private String tipo;      // "ENTRADA" o "SALIDA"
    private Integer cantidad;
    private Integer idArticulo;
    private String referencia; // Ej: "Orden #24"

    public MovimientoStock() {
    }

    public MovimientoStock(Integer id, Date fecha, String tipo, Integer cantidad, Integer idArticulo, String referencia) {
        this.id = id;
        this.fecha = fecha;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.idArticulo = idArticulo;
        this.referencia = referencia;
    }

    // Getters y Setters
    public Integer getId() { 
    	return id; 
    	}
    
    public Date getFecha() { 
    	return fecha; 
    	}
    
    public String getTipo() { 
    	return tipo; 
    	}
    
    public Integer getCantidad() { 
    	return cantidad; 
    	}
    
    public Integer getIdArticulo() { 
    	return idArticulo; 
    	}
    
    public String getReferencia() { 
    	return referencia; 
    	}
 
    
    public void setId(Integer id) { 
    	this.id = id; 
    }
    public void setFecha(Date fecha) { 
    	this.fecha = fecha; 
    }
    public void setTipo(String tipo) { 
    	this.tipo = tipo; 
    }
    public void setCantidad(Integer cantidad) { 
    	this.cantidad = cantidad; 
    }
    public void setIdArticulo(Integer idArticulo) {
    	this.idArticulo = idArticulo; 
    }
    public void setReferencia(String referencia) { 
    	this.referencia = referencia; 
    }
}
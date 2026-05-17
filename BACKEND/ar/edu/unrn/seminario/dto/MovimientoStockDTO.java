package ar.edu.unrn.seminario.dto;

import java.util.Date;

public class MovimientoStockDTO {

    private Integer id;
    private Date fecha;
    private String tipo;
    private Integer cantidad;
    private Integer idArticulo;
    private String referencia;
    
    // Campo extra para mostrar en la tabla (no se guarda en BD, se llena en el DAO o API)
    private String nombreArticulo; 

    public MovimientoStockDTO() {
    }

    public MovimientoStockDTO(Integer id, Date fecha, String tipo, Integer cantidad, Integer idArticulo, String referencia, String nombreArticulo) {
        this.id = id;
        this.fecha = fecha;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.idArticulo = idArticulo;
        this.referencia = referencia;
        this.nombreArticulo = nombreArticulo;
    }

    // Getters y Setters...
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
    
    public String getNombreArticulo() { 
    	return nombreArticulo; 
    	}
    
    public void setId(Integer id) { 
    	this.id = id; }
    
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
    
    public void setNombreArticulo(String nombreArticulo) { 
    	this.nombreArticulo = nombreArticulo; 
    	}

}
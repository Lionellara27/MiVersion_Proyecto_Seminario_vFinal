package ar.edu.unrn.seminario.modelo;

import java.util.Date;

import ar.edu.unrn.seminario.exception.DataEmptyException;

public class LicenciaDeConducir {

    private Integer id;
    private boolean vigente = true;
    private Date fechaDeVencimiento;
    private String categoria;
    private Integer dniVoluntario;

    public LicenciaDeConducir(Date fechaDeVencimiento, String categoria, Integer dniVoluntario) throws DataEmptyException {
    	//if (apellido == null || apellido.isBlank())
    	if(dniVoluntario == null || dniVoluntario < 1) {
        throw new DataEmptyException("Ingresar Dni valido");
    	}
    	if (fechaDeVencimiento == null) {
            throw new DataEmptyException("La fecha de vencimiento no puede ser nula.");
        }
    	if (categoria == null || categoria.isBlank()) {
            throw new DataEmptyException("La categoría no puede estar vacía.");
        }
        this.fechaDeVencimiento = fechaDeVencimiento;
        this.categoria = categoria;
        this.vigente = true;
        this.dniVoluntario = dniVoluntario;
    }

    public LicenciaDeConducir(Integer id, boolean vigente, Date fechaDeVencimiento, 
                              String categoria, Integer dniVoluntario) {
        this.id = id;
        this.vigente = vigente;
        this.fechaDeVencimiento = fechaDeVencimiento;
        this.categoria = categoria;
        this.dniVoluntario = dniVoluntario;
    }

    public Integer getId() { return id; }
   public void setId(Integer id) throws DataEmptyException {
        if (id == null || id <= 0)
            throw new DataEmptyException("ID inválido.");
        this.id = id;
    }

    public boolean isVigente() { return vigente; }
    
    public void setVigente(boolean vigente) {
        this.vigente = vigente;
    }

    public Date getFechaDeVencimiento() { return fechaDeVencimiento; }
    
    public void setFechaDeVencimiento(Date fechaDeVencimiento) throws DataEmptyException {
        if (fechaDeVencimiento == null)
            throw new DataEmptyException("La fecha de vencimiento no puede ser nula.");
        this.fechaDeVencimiento = fechaDeVencimiento;
    }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) throws DataEmptyException {
        if (categoria == null || categoria.isBlank())
            throw new DataEmptyException("La categoría no puede estar vacía.");
        this.categoria = categoria;
    }

    public Integer getDniVoluntario() { return dniVoluntario; }
    public void setDniVoluntario(Integer dniVoluntario) throws DataEmptyException {
        if (dniVoluntario == null || dniVoluntario < 1)
            throw new DataEmptyException("Ingresar DNI válido.");
        this.dniVoluntario = dniVoluntario;
    }

    public boolean estaVigente() {
        return vigente && fechaDeVencimiento.after(new Date());
    }

    public void renovarLicencia(Date nuevaFechaDeVencimiento) throws DataEmptyException {
        setFechaDeVencimiento(nuevaFechaDeVencimiento);
        this.vigente = true;
    }

}
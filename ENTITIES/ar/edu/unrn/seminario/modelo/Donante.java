package ar.edu.unrn.seminario.modelo;

import java.util.List;

import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.ModeloInvalidoException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;

public class Donante {
	private String nombre;
    private String apellido;
    private int dni; 
    private String email;
    private long telefono;
    private Vivienda vivienda;    // relación 1 a 1
    private List<PedidoDeDonacion> pedidos; // relación 1 a N
    
    public Donante() {
    }
    
    public Donante(String nombre, String apellido, int dni, String email, long telefono, String calle, int numDir) {
    	setNombre(nombre);
    	setApellido(apellido);
    	setDni(dni);
    	setEmail(email);
    	setTelefono(telefono);
    	this.vivienda = new Vivienda(calle, numDir);
    }

    public Donante(String nombre, String apellido, int dni, String email, long telefono, Vivienda vivienda) {
    	setNombre(nombre);
    	setApellido(apellido);
    	setDni(dni);
    	setEmail(email);
    	setTelefono(telefono);
    	this.vivienda = vivienda;
    }

    // Setters con validaciones personasles pai
    public void setNombre(String nombre) {
    	if (nombre == null || nombre.isBlank())
     	throw new ModeloInvalidoException("El nombre no puede estar vacío");
 	this.nombre = nombre;
    }

    public void setApellido(String apellido) {
    	if (apellido == null || apellido.isBlank())
    	throw new ModeloInvalidoException("El apellido no puede estar vacío");
    	this.apellido = apellido;
    }

    public void setDni(int dni) {
    	if (dni <= 0)
	 	throw new ModeloInvalidoException("El DNI debe ser mayor a 0");
    	this.dni = dni;
	}

    public void setEmail(String email) {
    	if (email == null || email.isBlank() || !email.contains("@"))
    	throw new ModeloInvalidoException("Email inválido");
    	this.email = email;
    }

    public void setTelefono(long telefono) {
    	if (telefono <= 0)
    	throw new ModeloInvalidoException("El teléfono no puede ser vacío o negativo");
    	this.telefono = telefono;
    }

    public void setVivienda(Vivienda vivienda) {
    	if (vivienda == null)
    	throw new ModeloInvalidoException("El donante debe tener una vivienda");
    	this.vivienda = vivienda;
    }

    public void setPedidos(List<PedidoDeDonacion> pedidos) {
    	this.pedidos = pedidos;
    }

    // Gettersssssssss
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public int getDni() { return dni; }
    public String getEmail() { return email; }
    public long getTelefono() { return telefono; }
    public Vivienda getVivienda() { return vivienda; }
    public List<PedidoDeDonacion> getPedidos() { return pedidos; }
	}

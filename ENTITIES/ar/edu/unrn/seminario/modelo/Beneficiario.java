package ar.edu.unrn.seminario.modelo;

import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;

public class Beneficiario {

    private Integer id;
    private String nombre;
    private String calle;
    private int numero;
    private String telefono;
    private String observaciones;
    private String dniCuit;
    private String email;
    private String tipo; // PARTICULAR o INSTITUCION
    private boolean activo;

    // 1. Constructor Vacío
    public Beneficiario() {
    }

    // 2. Constructor "Esencial" (Validamos al crear)
    public Beneficiario(String nombre, String calle, int numero, String telefono, String tipo) 
            throws DataEmptyException, ValorInvalidoException {
        
        // Usamos los setters para que pasen por la validación
        setNombre(nombre);
        setCalle(calle);
        setNumero(numero);
        setTelefono(telefono);
        setTipo(tipo);
        this.activo = true; // Por defecto nace activo
    }

    // 3. Constructor Completo (Con ID y todo, para cuando viene de la BD)
    public Beneficiario(Integer id, String nombre, String calle, int numero, String telefono, 
                        String observaciones, String dniCuit, String email, String tipo, boolean activo) 
            throws DataEmptyException, ValorInvalidoException {
        
        this.id = id;
        setNombre(nombre);
        setCalle(calle);
        setNumero(numero);
        setTelefono(telefono);
        setObservaciones(observaciones);
        setDniCuit(dniCuit);
        setEmail(email);
        setTipo(tipo);
        this.activo = activo;
    }

    // --- SETTERS CON VALIDACIONES (Lógica del Dominio) ---

    public void setNombre(String nombre) throws DataEmptyException {
        if (nombre == null || nombre.isBlank()) {
            throw new DataEmptyException("El nombre del beneficiario no puede estar vacío.");
        }
        this.nombre = nombre;
    }

    public void setCalle(String calle) throws DataEmptyException {
        if (calle == null || calle.isBlank()) {
            throw new DataEmptyException("La calle es obligatoria.");
        }
        this.calle = calle;
    }

    public void setNumero(int numero) throws ValorInvalidoException {
        if (numero <= 0) {
            throw new ValorInvalidoException("El número de dirección debe ser mayor a 0.");
        }
        this.numero = numero;
    }

    public void setTelefono(String telefono) throws DataEmptyException {
        if (telefono == null || telefono.isBlank()) {
            throw new DataEmptyException("El teléfono es obligatorio para contactar al beneficiario.");
        }
        this.telefono = telefono;
    }

    public void setTipo(String tipo) throws ValorInvalidoException {
        if (tipo == null || (!tipo.equals("PARTICULAR") && !tipo.equals("INSTITUCION"))) {
            throw new ValorInvalidoException("El tipo de beneficiario es inválido (Debe ser PARTICULAR o INSTITUCION).");
        }
        this.tipo = tipo;
    }

    // Validaciones opcionales (pero útiles si querés ser estricto)
    public void setDniCuit(String dniCuit) {
        // Podrías validar formato aquí si quisieras
        this.dniCuit = dniCuit;
    }

    public void setEmail(String email) throws ValorInvalidoException {
        if (email != null && !email.isBlank() && !email.contains("@")) {
            throw new ValorInvalidoException("El formato del email es inválido.");
        }
        this.email = email;
    }

    // --- GETTERS Y SETTERS SIMPLES ---

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public String getCalle() { return calle; }
    public int getNumero() { return numero; }
    public String getTelefono() { return telefono; }
    
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    
    public String getDniCuit() { return dniCuit; }
    
    public String getEmail() { return email; }
    
    public String getTipo() { return tipo; }
    
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
    
    @Override
    public String toString() {
        return nombre + " (" + tipo + ")";
    }
}
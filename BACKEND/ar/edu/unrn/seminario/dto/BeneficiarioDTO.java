package ar.edu.unrn.seminario.dto;

public class BeneficiarioDTO {

    private Integer id;
    private String nombre;
    private String calle;
    private int numero;
    private String telefono;
    private String observaciones; // Acá guardamos lo que "necesita"
    private String dniCuit;
    private String email;
    private String tipo;          // 'PARTICULAR' o 'INSTITUCION'
    private boolean activo;

    // 1. Constructor Vacío (JavaBean)
    public BeneficiarioDTO() {
    }

    // 2. Constructor Completo
    public BeneficiarioDTO(Integer id, String nombre, String calle, int numero, String telefono, 
                           String observaciones, String dniCuit, String email, String tipo, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.calle = calle;
        this.numero = numero;
        this.telefono = telefono;
        this.observaciones = observaciones;
        this.dniCuit = dniCuit;
        this.email = email;
        this.tipo = tipo;
        this.activo = activo;
    }

    // --- LA MAGIA VISUAL PARA EL COMBOBOX ---
    // Esto es lo que va a mostrar la ventanita cuando listes los beneficiarios
    @Override
    public String toString() {
        // Devuelve: "Juan Perez (Particular)" o "Comedor Los Pekes (Institucion)"
        return nombre + " (" + capitalizar(tipo) + ")";
    }

    // Ayudante privado para que "PARTICULAR" se vea como "Particular" (más prolijo)
    private String capitalizar(String texto) {
        if (texto == null || texto.isEmpty()) return "";
        return texto.substring(0, 1).toUpperCase() + texto.substring(1).toLowerCase();
    }

    // --- GETTERS Y SETTERS ---
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCalle() { return calle; }
    public void setCalle(String calle) { this.calle = calle; }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String getDniCuit() { return dniCuit; }
    public void setDniCuit(String dniCuit) { this.dniCuit = dniCuit; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}
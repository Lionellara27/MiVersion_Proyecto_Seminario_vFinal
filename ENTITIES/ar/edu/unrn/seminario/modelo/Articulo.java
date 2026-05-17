package ar.edu.unrn.seminario.modelo;

public class Articulo {

    private Integer id;
    private String nombre;
    private Integer idCategoria; // Referencia a tus constantes (1=ROPA, 2=ALIMENTOS, etc)
    private Integer cantidad;
    private Integer stockMinimo;

    // Constructor vacío
    public Articulo() {
    }
    
 // Dentro de Articulo.java
    public Articulo(String nombre, int cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    // Constructor para crear uno nuevo (sin ID todavía)
    public Articulo(String nombre, Integer idCategoria, Integer cantidad, Integer stockMinimo) {
        this.nombre = nombre;
        this.idCategoria = idCategoria;
        this.cantidad = cantidad;
        this.stockMinimo = stockMinimo;
    }

    // Constructor completo (cuando viene de la Base de Datos)
    public Articulo(Integer id, String nombre, Integer idCategoria, Integer cantidad, Integer stockMinimo) {
        this.id = id;
        this.nombre = nombre;
        this.idCategoria = idCategoria;
        this.cantidad = cantidad;
        this.stockMinimo = stockMinimo;
    }

    // --- LÓGICA DE NEGOCIO ---
    
    public void agregarStock(int cantidad) {
        if (cantidad > 0) {
            this.cantidad += cantidad;
        }
    }

    public void quitarStock(int cantidad) {
        if (cantidad > 0 && this.cantidad >= cantidad) {
            this.cantidad -= cantidad;
        } else {
            throw new RuntimeException("No hay suficiente stock para descontar.");
        }
    }

    public boolean esStockBajo() {
        return this.cantidad <= this.stockMinimo;
    }

    // --- GETTERS Y SETTERS ---

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Integer getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(Integer stockMinimo) {
        this.stockMinimo = stockMinimo;
    }
    
    @Override
    public String toString() {
        return nombre + " (Stock: " + cantidad + ")";
    }
}
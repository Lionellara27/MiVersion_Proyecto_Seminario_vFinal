package ar.edu.unrn.seminario.dto;

public class ArticuloDTO {

    private Integer id;
    private String nombre;
    private Integer idCategoria;
    private Integer cantidad;
    private Integer stockMinimo;
    // Opcional: podrías agregar un String nombreCategoria si querés que la query ya lo traiga resuelto,
    // pero por ahora con el ID nos alcanza para el Front.

    public ArticuloDTO() {
    }
    
 // Constructor para listas simples (Orden de Entrega)
    public ArticuloDTO(Integer id, String nombre, Integer cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public ArticuloDTO(Integer id, String nombre, Integer idCategoria, Integer cantidad, Integer stockMinimo) {
        this.id = id;
        this.nombre = nombre;
        this.idCategoria = idCategoria;
        this.cantidad = cantidad;
        this.stockMinimo = stockMinimo;
    }

    // Solo Getters y Setters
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
    
    // Método helper para saber si está bajo de stock desde el Front
    public boolean isStockBajo() {
        return cantidad != null && stockMinimo != null && cantidad <= stockMinimo;
    }
    
    @Override
    public String toString() {
        // Esto hace que en la tabla se vea solo el nombre
        return nombre; 
    }
}
package ar.edu.unrn.seminario.accesos;

import java.sql.Connection; // <--- para la coenxion
import java.sql.SQLException;
import java.util.List;
import ar.edu.unrn.seminario.modelo.Articulo;

public interface ArticuloDao {
    void create(Articulo articulo) throws SQLException;
    void update(Articulo articulo) throws SQLException;
    void remove(Integer id) throws SQLException;
    Articulo find(Integer id) throws SQLException;
    List<Articulo> findAll() throws SQLException;
    
    // Para los filtros de la ventana de Inventario
    List<Articulo> findAllByCategoria(int idCategoria) throws SQLException; 

    // metodo con transacciones!!
    // Recibe la Connection 'c' para que sea parte de la misma transacción que el historial y la donación
    void actualizarStock(Connection c, String nombre, int idCategoria, int cantidad) throws SQLException;
}
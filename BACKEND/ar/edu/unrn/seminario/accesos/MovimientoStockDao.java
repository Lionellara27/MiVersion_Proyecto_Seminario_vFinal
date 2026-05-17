package ar.edu.unrn.seminario.accesos;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import ar.edu.unrn.seminario.dto.MovimientoStockDTO;
import ar.edu.unrn.seminario.modelo.MovimientoStock; 

public interface MovimientoStockDao {
    
    //Metodo TRANSACCIONAL (Para Gestionar Articulo)
    // Recibe la conexión abierta del ConnectionManager y el DTO
    void registrar(Connection c, MovimientoStockDTO movimiento) throws SQLException;

    // MmeeTODOS DE LECTURA (Para las tablas visuales)
    List<MovimientoStockDTO> findAll() throws SQLException;
    List<MovimientoStockDTO> findByArticuloId(int idArticulo) throws SQLException;
    
// metodo viejo pero para no romper el codigo!
    // Este usa el Modelo directo y abre su propia conexión
    void create(MovimientoStock movimiento) throws SQLException;
}
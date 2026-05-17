package ar.edu.unrn.seminario.accesos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import ar.edu.unrn.seminario.exception.EntidadNoEncontradaException;
import ar.edu.unrn.seminario.exception.PedidoInvalidoException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;
import ar.edu.unrn.seminario.modelo.Donacion;
import ar.edu.unrn.seminario.modelo.Donante;
import ar.edu.unrn.seminario.modelo.PedidoDeDonacion;

import javax.swing.JOptionPane;

public class PedidoDonacionDAOJDBC implements PedidoDonacionDao {

	@Override
    public void create(PedidoDeDonacion pedidoDonacion) throws SQLException {
        String sqlPedido = "INSERT INTO pedido_donacion (nro_pedido, fecha_emision, need_vehiculo_carga, DNI_donante) VALUES (?,?,?,?)";
        
        //SQL corregido (Sin ID, con cantidad_restante)
        String sqlDonacion = "INSERT INTO donacion (tipo, cantidad, cantidad_restante, puntuacion, nroPedido) VALUES (?, ?, ?, ?, ?)";

        Connection conn = null;
        try {
            conn = ConnectionManager.getConnection();
            conn.setAutoCommit(false); // Inicio de transacción
            
            // Insert del pedido 
            try (PreparedStatement psPedido = conn.prepareStatement(sqlPedido)) {
                psPedido.setInt(1, pedidoDonacion.getNroPedido());
                psPedido.setDate(2, new java.sql.Date(pedidoDonacion.getFechaEmision().getTime()));
                psPedido.setBoolean(3, pedidoDonacion.isNeedVehiculoDeCarga());
                psPedido.setInt(4, pedidoDonacion.getDonante().getDni());
                psPedido.executeUpdate();
            }
            
            // Insert de donaciones 
            try (PreparedStatement psDon = conn.prepareStatement(sqlDonacion)) {
                for (Donacion d : pedidoDonacion.getDonaciones()) {
                    
                    psDon.setInt(1, d.getTipo());                // 1. Tipo
                    psDon.setInt(2, d.getCantidad());            // 2. Cantidad Total
                    psDon.setInt(3, d.getCantidadRestante());    // 3. Cantidad Restante 
                    psDon.setDouble(4, d.getPuntuacion());       // 4. Puntuación
                    psDon.setInt(5, pedidoDonacion.getNroPedido()); // 5. FK Pedido
                    
                    psDon.addBatch();
                }
                psDon.executeBatch();
            }

            conn.commit(); // Confirmamos todo junto
        } catch (SQLException e) {
            if (conn != null) {
                conn.rollback(); // Si falla algo, deshacemos todo
            }
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }

    @Override
    public void update(PedidoDeDonacion pedidoDonacion) throws SQLException {

        String sql = "UPDATE pedido_donacion " +
                     "SET fecha_emision = ?, need_vehiculo_carga = ?, DNI_donante = ? " +
                     "WHERE nro_pedido = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, new java.sql.Date(pedidoDonacion.getFechaEmision().getTime()));
            ps.setBoolean(2, pedidoDonacion.isNeedVehiculoDeCarga());
            ps.setInt(3, pedidoDonacion.getDonante().getDni());
            ps.setInt(4, pedidoDonacion.getNroPedido());

            ps.executeUpdate();
        }
    }

    @Override
    public void remove(int nro_pedido) throws SQLException {
        String sql = ("DELETE FROM pedido_donacion WHERE nro_pedido=?");
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nro_pedido);
            ps.executeUpdate();
        }
    }

    @Override
    public PedidoDeDonacion find(int nroPedido) throws SQLException {
        String sqlPedido = "SELECT * FROM pedido_donacion WHERE nro_pedido = ?";
        String sqlDonaciones = "SELECT * FROM donacion WHERE nroPedido = ?";
        PedidoDeDonacion pedido = null;

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement psPedido = conn.prepareStatement(sqlPedido)) {

            psPedido.setInt(1, nroPedido);
            try (ResultSet rsPedido = psPedido.executeQuery()) {
                if (rsPedido.next()) {
                        pedido = new PedidoDeDonacion();
                        pedido.setNroPedido(rsPedido.getInt("nro_pedido"));
                        pedido.setFechaEmision(rsPedido.getDate("fecha_emision"));
                        pedido.setNeedVehiculoDeCarga(rsPedido.getBoolean("need_vehiculo_carga"));

                        int dniDonante = rsPedido.getInt("DNI_donante");
                        Donante donante = new DonanteDAOJDBC().find(dniDonante);
                        pedido.setDonante(donante);

                        // buscar donaciones
                        List<Donacion> donaciones = new ArrayList<>();
                        try (PreparedStatement psDon = conn.prepareStatement(sqlDonaciones)) {
                            psDon.setInt(1, nroPedido);
                            try (ResultSet rsDon = psDon.executeQuery()) {
                                while (rsDon.next()) {
                                	
	                                    Donacion d = new Donacion();
	                                    d.setTipo(rsDon.getInt("tipo"));
	                                    d.setCantidad(rsDon.getInt("cantidad"));
	                                    
	                                    //para buscar la cant restante
	                                    d.setCantidadRestante(rsDon.getInt("cantidad_restante"));	                                    
	                                    
	                                    d.setPuntuacion(rsDon.getDouble("puntuacion"));
	                                    d.setNroPedido(rsDon.getInt("nroPedido"));
	                                    d.setId(rsDon.getLong("id"));
	                                    donaciones.add(d);
                                }
                            }
                        }
                        pedido.setDonaciones(donaciones);
                }
            }
        }
        return pedido;
    }
    @Override
    public List<PedidoDeDonacion> findAll() throws SQLException {
        List<PedidoDeDonacion> pedidos = new ArrayList<>();

        String sqlPedidos = "SELECT * FROM pedido_donacion";
        String sqlDonaciones = "SELECT * FROM donacion WHERE nroPedido = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement psPedidos = conn.prepareStatement(sqlPedidos);
             ResultSet rsPedidos = psPedidos.executeQuery()) {

            while (rsPedidos.next()) {
                    PedidoDeDonacion pedido = new PedidoDeDonacion();
                    int nroPedido = rsPedidos.getInt("nro_pedido");

                    pedido.setNroPedido(nroPedido);
                    pedido.setFechaEmision(rsPedidos.getDate("fecha_emision"));
                    pedido.setNeedVehiculoDeCarga(rsPedidos.getBoolean("need_vehiculo_carga"));

                    int dniDonante = rsPedidos.getInt("DNI_donante");
                    Donante donante = new DonanteDAOJDBC().find(dniDonante);
                    pedido.setDonante(donante);

                    // buscar donaciones asociadas
                    List<Donacion> donaciones = new ArrayList<>();
                    try (PreparedStatement psDon = conn.prepareStatement(sqlDonaciones)) {
                        psDon.setInt(1, nroPedido);
                        try (ResultSet rsDon = psDon.executeQuery()) {
                            while (rsDon.next()) {
                                    Donacion d = new Donacion();
                                    d.setTipo(rsDon.getInt("tipo"));
                                    d.setCantidad(rsDon.getInt("cantidad"));
                                    d.setPuntuacion(rsDon.getDouble("puntuacion"));
                                    
                                    //para buscar la cant restante
                                    d.setCantidadRestante(rsDon.getInt("cantidad_restante"));
                                    
                                    d.setNroPedido(rsDon.getInt("nroPedido"));
                                    d.setId(rsDon.getLong("id"));
                                    donaciones.add(d);
                            }
                        }
                    }
                    pedido.setDonaciones(donaciones);
                    pedidos.add(pedido);
            }
        }

        return pedidos;
    }

	
	@Override
	public List<Donacion> findDonaciones(int nroPedido) throws SQLException {
	    List<Donacion> lista = new ArrayList<>();
	    String sql = "SELECT * FROM donacion WHERE nroPedido = ?";

	    try (Connection conn = ConnectionManager.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setInt(1, nroPedido);

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                Donacion donacion = new Donacion();
	                donacion.setId(rs.getLong("id"));
	                donacion.setTipo(rs.getInt("tipo"));
	                donacion.setCantidad(rs.getInt("cantidad"));
	                
	                //
	                donacion.setCantidadRestante(rs.getInt("cantidad_restante"));
	                
	                donacion.setPuntuacion(rs.getDouble("puntuacion"));
	                donacion.setNroPedido(rs.getInt("nroPedido"));

	                lista.add(donacion);
	            }
	        }
	    } 
	    return lista;
	}


	@Override
	public int obtenerUltimoNumeroDePedido() throws SQLException {
	    String sql = "SELECT MAX(nro_pedido) AS max_id FROM pedido_donacion";
	    try (Connection conn = ConnectionManager.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {
	        if (rs.next()) {
	            return rs.getInt("max_id");
	        }
	    }
	    return 0; // devuelve 0 si no hay pedidos en la tabla
	}
	@Override
	public List<PedidoDeDonacion> obtenerPedidosDeDonacionNoAsignados() throws SQLException{
	    List<PedidoDeDonacion> pedidos = new ArrayList<>();

	    String sqlPedidosNoAsignados = "SELECT pd.* FROM pedido_donacion pd "
	    		+ "LEFT JOIN orden_retiro o ON pd.nro_pedido = o.nro_pedido WHERE o.nro_pedido IS NULL;";
	    
	    String sqlDonaciones = "SELECT * FROM donacion WHERE nroPedido = ?";

	    try (Connection conn = ConnectionManager.getConnection();
	         PreparedStatement psPedidos = conn.prepareStatement(sqlPedidosNoAsignados);
	         ResultSet rsPedidos = psPedidos.executeQuery()) {

	        while (rsPedidos.next()) {
	            PedidoDeDonacion pedido = new PedidoDeDonacion();
	            int nroPedido = rsPedidos.getInt("nro_pedido");
	            
	            pedido.setNroPedido(nroPedido);
	            pedido.setFechaEmision(rsPedidos.getDate("fecha_emision"));
	            pedido.setNeedVehiculoDeCarga(rsPedidos.getBoolean("need_vehiculo_carga"));

	            
	            int dniDonante = rsPedidos.getInt("DNI_donante");
	            Donante donante = new DonanteDAOJDBC().find(dniDonante);
	            pedido.setDonante(donante);

	            List<Donacion> donaciones = new ArrayList<>();
	            try (PreparedStatement psDon = conn.prepareStatement(sqlDonaciones)) {
	                psDon.setInt(1, nroPedido);
	                try (ResultSet rsDon = psDon.executeQuery()) {
	                    while (rsDon.next()) {
	                        Donacion d = new Donacion();
	                        d.setTipo(rsDon.getInt("tipo"));
	                        d.setCantidad(rsDon.getInt("cantidad"));
	                        d.setPuntuacion(rsDon.getDouble("puntuacion"));
                            
                            //para buscar la cant restante
                            d.setCantidadRestante(rsDon.getInt("cantidad_restante"));
                            
                            d.setNroPedido(rsDon.getInt("nroPedido"));
	                        d.setId(rsDon.getLong("id"));
	                        donaciones.add(d);
	                    }
	                }
	            }
	            pedido.setDonaciones(donaciones);
	            pedidos.add(pedido);
	        }
	    }
	    return pedidos;
	}

	@Override
	public boolean eliminarPedido(int nropedido) throws SQLException { 
		String sql = "select p.nro_pedido, o.estado from pedido_donacion p join orden_retiro o on (p.nro_pedido = o.nro_pedido) "
				+ " where p.nro_pedido =" + nropedido;
		boolean tiene= true;
	    try (Connection conn = ConnectionManager.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {
	    	if(rs.next()) {
	    		if(rs.getInt(2)!=0) { // si es distinto a pendiente(0) se puede eliminar el pedido 
	    		tiene = false;
	    		}
	    	}
	    	return tiene;
	    }	    
	}
}

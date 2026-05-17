package ar.edu.unrn.seminario.accesos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;

import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.EntidadNoEncontradaException;
import ar.edu.unrn.seminario.modelo.*;

public class OrdenRetiroDAOJDBC implements OrdenRetiroDao {

	@Override
	public void create(OrdenDeRetiro ordenRetiro) throws SQLException {
		// Borramos 'nro_orden' y el primer '?' de la consulta.
		// Dejamos que la base de datos decida el número (Auto Increment).
		String sql = "INSERT INTO orden_retiro (fecha_emision, fecha_realizacion, estado, dni_voluntario, nro_pedido, vehiculo_patente) " +
		             "VALUES (?,?,?,?,?,?)";

		try (Connection conn = ConnectionManager.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql)) {
			
			//Ya NO hacemos ps.setInt(1, ordenRetiro.getnOrden());
			//Ahora el índice 1 es la Fecha de Emisión.
			
			Date fechaEmision = ordenRetiro.getFechaEmision();
			if (fechaEmision != null) {
				ps.setDate(1, new java.sql.Date(fechaEmision.getTime()));
			} else {
				ps.setDate(1, new java.sql.Date(System.currentTimeMillis()));
			}

			Date fechaRealizacion = ordenRetiro.getFechaRealizacion();
			if (fechaRealizacion != null) {
				ps.setDate(2, new java.sql.Date(fechaRealizacion.getTime()));
			} else {
				ps.setNull(2, java.sql.Types.DATE);
			}
			
			ps.setInt(3, ordenRetiro.getEstado());
			ps.setInt(4, ordenRetiro.getVoluntario().getDni());
			ps.setInt(5, ordenRetiro.getPedido().getNroPedido());

			if (ordenRetiro.getVehiculo() != null) {
				ps.setString(6, ordenRetiro.getVehiculo().getPatente());
			} else {
				ps.setNull(6, java.sql.Types.VARCHAR);
			}

			ps.executeUpdate();
		}
	}


    @Override
    public void update(OrdenDeRetiro ordenRetiro) throws SQLException{
        String sql = "UPDATE orden_retiro SET fecha_emision=?, fecha_realizacion=?, estado=?, dni_voluntario=?, nro_pedido=?, vehiculo_patente=? WHERE nro_orden=?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, new java.sql.Date(ordenRetiro.getFechaEmision().getTime()));
            ps.setDate(2, ordenRetiro.getFechaRealizacion() != null ? new java.sql.Date(ordenRetiro.getFechaRealizacion().getTime()) : null);
            ps.setInt(3, ordenRetiro.getEstado());
            ps.setInt(4, ordenRetiro.getVoluntario().getDni());
            ps.setInt(5, ordenRetiro.getPedido().getNroPedido());
            ps.setString(6, ordenRetiro.getVehiculo() != null ? ordenRetiro.getVehiculo().getPatente() : null);
            ps.setInt(7, ordenRetiro.getnOrden());

            ps.executeUpdate();
        }
    }

    @Override
    public void remove(int nroDeOrden)throws SQLException {
        String sql = "DELETE FROM orden_retiro WHERE nro_orden=?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nroDeOrden);
            ps.executeUpdate();
        }
    }

    @Override
    public OrdenDeRetiro find(int nroDeOrden) throws SQLException {
        String sql = "SELECT * FROM orden_retiro WHERE nro_orden=?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nroDeOrden);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                VoluntarioDao voluntarioDao = new VoluntarioDAOJDBC();
                PedidoDonacionDao pedidoDao = new PedidoDonacionDAOJDBC();
                VehiculoDao vehiculoDao = new VehiculoDAOJDBC();

                Voluntario voluntario = voluntarioDao.find(rs.getInt("dni_voluntario"));
                PedidoDeDonacion pedido = pedidoDao.find(rs.getInt("nro_pedido"));
                Vehiculo vehiculo = vehiculoDao.find(rs.getString("vehiculo_patente")).orElse(null);

                return new OrdenDeRetiro(
                        rs.getInt("nro_orden"),
                        rs.getDate("fecha_emision"),
                        rs.getDate("fecha_realizacion"),
                        rs.getInt("estado"),
                        voluntario,
                        pedido,
                        vehiculo
                );
            }
        }
        return null;
    }

    @Override
    public List<OrdenDeRetiro> findAll() throws DataEmptyException {
        List<OrdenDeRetiro> lista = new ArrayList<>();
        String sql = "SELECT * FROM orden_retiro";

        VoluntarioDao voluntarioDao = new VoluntarioDAOJDBC();
        PedidoDonacionDao pedidoDao = new PedidoDonacionDAOJDBC();
        VehiculoDao vehiculoDao = new VehiculoDAOJDBC();

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Voluntario voluntario = voluntarioDao.find(rs.getInt("dni_voluntario"));
                PedidoDeDonacion pedido = pedidoDao.find(rs.getInt("nro_pedido"));
                Vehiculo vehiculo = vehiculoDao.find(rs.getString("vehiculo_patente")).orElse(null);

                OrdenDeRetiro orden = new OrdenDeRetiro(
                        rs.getInt("nro_orden"),
                        rs.getDate("fecha_emision"),
                        rs.getDate("fecha_realizacion"),
                        rs.getInt("estado"),
                        voluntario,
                        pedido,
                        vehiculo);
                lista.add(orden);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar las ordenes de retiro: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return lista;
    }
   
    
    @Override
    public List<OrdenDeRetiro> findAllOrdenesNoFinalizadas() throws DataEmptyException {
        List<OrdenDeRetiro> lista = new ArrayList<>();
        String sql = "SELECT * FROM orden_retiro WHERE estado = 0 or estado = 1;";
        VoluntarioDao voluntarioDao = new VoluntarioDAOJDBC();
        PedidoDonacionDao pedidoDao = new PedidoDonacionDAOJDBC();
        VehiculoDao vehiculoDao = new VehiculoDAOJDBC();

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            try(ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Voluntario voluntario = voluntarioDao.find(rs.getInt("dni_voluntario"));
                    PedidoDeDonacion pedido = pedidoDao.find(rs.getInt("nro_pedido"));
                    Vehiculo vehiculo = vehiculoDao.find(rs.getString("vehiculo_patente")).orElse(null);

                    OrdenDeRetiro orden = new OrdenDeRetiro(
                            rs.getInt("nro_orden"),
                            rs.getDate("fecha_emision"),
                            rs.getDate("fecha_realizacion"),
                            rs.getInt("estado"),
                            voluntario,
                            pedido,
                            vehiculo);
                    lista.add(orden);
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar las ordenes de retiro NO finalizadas: " + e.getMessage(), "Error SQL", JOptionPane.ERROR_MESSAGE);
        }
        return lista;
    }
	@Override
	public Date findPrimeraVisita(int nroOrden) {
		   String sql= " select fecha from visita where id = (select min(id) from visita v where v.nro_orden=" + nroOrden + ")"; 
		   
		   Date fecha = null;
		   try (Connection conn = ConnectionManager.getConnection();
		             PreparedStatement ps = conn.prepareStatement(sql);
		             ResultSet rs = ps.executeQuery()) {
			   if(rs.next()) {
				   fecha = rs.getDate(1);  
			   }
		   } catch (SQLException e) {
	            JOptionPane.showMessageDialog(null, "Error al buscar la fecha de realizacion: " + e.getMessage(), "Error SQL", JOptionPane.ERROR_MESSAGE);
	        }
		   return fecha;
	}
	@Override
	public int estadoOrden(int nroPedido) {
		String sql ="select estado from orden_retiro where nro_pedido=" + nroPedido;
		int estado;
		try (Connection conn = ConnectionManager.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql);
	             ResultSet rs = ps.executeQuery()) {
		   
			if(rs.next()) {
			   estado= rs.getInt(1);
			   return estado; // retornara 0,1 o 2.
			}
			
		}catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "Error al buscar al buscar el estado " + e.getMessage(), "Error SQL", JOptionPane.ERROR_MESSAGE);
		}
		return 100; // si no que retorne otro. lo hicimos asi para el front que utiliza un swich 
		
	}
	

	@Override
	public void marcarComoFinalizada(int nroOrden) throws SQLException, EntidadNoEncontradaException {
		String sql = "UPDATE orden_retiro SET estado = 2 WHERE nro_orden = ?"; 
		
	    try (Connection conn = ConnectionManager.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {
	
	        ps.setInt(1, nroOrden);
	        int filasAfectadas = ps.executeUpdate();
	
	        if (filasAfectadas == 0) {
	            throw new EntidadNoEncontradaException("No se encontró la orden número " + nroOrden);
	        }
	    }
	}
}









package ar.edu.unrn.seminario.accesos;
import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.swing.JOptionPane;

import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.EntidadNoEncontradaException;
import ar.edu.unrn.seminario.exception.ErrorDeleteException;
import ar.edu.unrn.seminario.exception.ErrorInsertException;
import ar.edu.unrn.seminario.exception.ErrorUpdateException;
import ar.edu.unrn.seminario.exception.ServiceException;
import ar.edu.unrn.seminario.modelo.OrdenDeRetiro;
import ar.edu.unrn.seminario.modelo.Visita;
import ar.edu.unrn.seminario.modelo.Voluntario;

public class VisitaDAOJDBC implements VisitaDao {
	
	public void create(Visita visita) throws ErrorInsertException, EntidadNoEncontradaException, ServiceException {
	    final int ESTADO_ORDEN_FINALIZADO = 2;
	    final int ESTADO_ORDEN_EN_EJECUCION = 1;   
	    
	    String sqlVisita = "INSERT INTO visita(fecha, hora, observacion, fin_orden, nro_orden) VALUES (?, ?, ?, ?, ?)";
	    String sqlOrden = "UPDATE orden_retiro SET estado=? WHERE nro_orden=?"; 
	    try (Connection conn = ConnectionManager.getConnection()) {
	        conn.setAutoCommit(false);	    
	        try (PreparedStatement statementVisita = conn.prepareStatement(sqlVisita)) {
	            
	            statementVisita.setDate(1, new java.sql.Date(visita.getFechaDeVisita().getTime()));
	            statementVisita.setTime(2, visita.getHoraDeVisita());
	            statementVisita.setString(3, visita.getObservaciones());
	            statementVisita.setBoolean(4, visita.isOrdenFinalizada());
	            statementVisita.setInt(5, visita.getOrden().getnOrden());

	            int cantidad = statementVisita.executeUpdate();
	            
	            if (cantidad == 0) {
	                throw new ErrorInsertException("Error al insertar la visita, no se afectaron filas.");
	            }
	        }
	        int nuevoEstado;        
	        if (visita.isOrdenFinalizada()) {
	            nuevoEstado = ESTADO_ORDEN_FINALIZADO;
	        } else {
	            nuevoEstado = ESTADO_ORDEN_EN_EJECUCION;
	        }
	        try (PreparedStatement statementOrden = conn.prepareStatement(sqlOrden)) {
	            statementOrden.setInt(1, nuevoEstado);
	            statementOrden.setInt(2, visita.getOrden().getnOrden());
	            int filasAfectadas = statementOrden.executeUpdate();
	            
	            if (filasAfectadas == 0) {
	                throw new EntidadNoEncontradaException("Error al actualizar OrdenDeRetiro, no fue encontrada.");
	            }
	        }
	        conn.commit();
	    } catch (SQLException e) {
	        throw new ServiceException("Error al crear la visita:" + e.getMessage());
	    }
	}	
	@Override
	public void update(Visita visita) throws ServiceException, ErrorUpdateException, EntidadNoEncontradaException, DataEmptyException {
		String sql = "UPDATE visita SET fecha=?, hora=? , observacion = ?, fin_orden =? ,nro_orden=? WHERE id=?";
		Visita vol = find(visita.getId());
			if (vol != null) {
				try(Connection conn = ConnectionManager.getConnection();
				PreparedStatement statement = conn
						.prepareStatement(sql)){
					statement.setDate(1, (java.sql.Date) visita.getFechaDeVisita());
					statement.setTime(2, visita.getHoraDeVisita());
					statement.setString(3, visita.getObservaciones());
					  statement.setBoolean(4, visita.isOrdenFinalizada());
					statement.setInt(5, visita.getOrden().getnOrden());
					statement.setLong(6, visita.getId());

			    int filasAfectadas = statement.executeUpdate();	
				if (filasAfectadas < 0) {
					 throw new ErrorUpdateException("no se pudo modificar la visita");
				}			
				}  catch (SQLException e) {
			        throw new ServiceException("Error al crear la visita:" + e.getMessage());
			    }
			}
			
		
	}

	@Override
	public void remove(Long id) throws ServiceException, ErrorDeleteException {
		String sql = "Delete from visita where id=?";
		try(Connection conn = ConnectionManager.getConnection();
		         PreparedStatement stmt = conn.prepareStatement(sql)){
			stmt.setLong(1, id);
			int cantidad = stmt.executeUpdate();
			if (cantidad < 0) {
				 throw new ErrorDeleteException ("no se pudo eliminar la visita");
			} }
			 catch (SQLException e) {
			        throw new ServiceException("Error al crear la visita:" + e.getMessage());
			    }
	}
	

	@Override
	public Visita find(Long id) throws ServiceException, EntidadNoEncontradaException, DataEmptyException  {
		Visita visita = null;
		String sql = "SELECT * FROM visita WHERE id=?";
		 OrdenRetiroDao dao = new OrdenRetiroDAOJDBC();
		 OrdenDeRetiro orden ;
	try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
    	stmt.setLong(1, id);  
        ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                orden = dao.find(rs.getInt("nro_orden"));
                if(orden == null) {
                	throw new EntidadNoEncontradaException ("no se encuentra una orden con esa id");
                }
		        Date fechaa = rs.getDate("fecha");
                Time hora = rs.getTime("hora");
		        Visita u = new Visita(
		        		rs.getLong("id"),
		        		rs.getBoolean("fin_orden"),
		        		orden,
		        		rs.getString("observacion")
		        		);
		        u.setFechaDeVisita(fechaa);
                u.setHoraDeVisita(hora);
                visita=u;
            }    
    }  catch (SQLException e) {
        throw new ServiceException("Error al crear la visita:" + e.getMessage());
    }

    return visita;
	}

	@Override
	public List<Visita> findAll() throws ServiceException, EntidadNoEncontradaException, DataEmptyException {		
		 List<Visita> visitas = new ArrayList<>();
		 OrdenRetiroDao dao = new OrdenRetiroDAOJDBC();
		 OrdenDeRetiro orden ;
		    String sql = "SELECT * FROM visita";
		    try (Connection conn = ConnectionManager.getConnection();
		         PreparedStatement ps = conn.prepareStatement(sql);
		         ResultSet rs = ps.executeQuery()) {
		        while (rs.next()) {		        	
		        orden = dao.find(rs.getInt("nro_orden"));	
		        if(orden == null) {
                	throw new EntidadNoEncontradaException ("no se encuentra una orden con esa id");
                }
		        Date fechaa = rs.getDate("fecha");
                Time hora = rs.getTime("hora");
		        Visita u = new Visita(
		        		rs.getLong("id"),
		        		rs.getBoolean("fin_orden"),
		        		orden,
		        		rs.getString("observacion")
		        		);
		        u.setFechaDeVisita(fechaa);
                u.setHoraDeVisita(hora);
                
		        	visitas.add(u);
		        }
		    } catch (SQLException e) {
		        throw new ServiceException("Error al crear la visita:" + e.getMessage());
		    }
		    return visitas;
	
	}


	

}
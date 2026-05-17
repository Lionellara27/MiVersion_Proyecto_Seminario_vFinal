package ar.edu.unrn.seminario.api;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import ar.edu.unrn.seminario.dto.*;
import ar.edu.unrn.seminario.exception.BeneficiarioException;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.EntidadNoEncontradaException;
import ar.edu.unrn.seminario.exception.ErrorDeleteException;
import ar.edu.unrn.seminario.exception.ErrorInsertException;
import ar.edu.unrn.seminario.exception.ErrorUpdateException;
import ar.edu.unrn.seminario.exception.PedidoInvalidoException;
import ar.edu.unrn.seminario.exception.ServiceException;
import ar.edu.unrn.seminario.exception.StateChangeException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;
import ar.edu.unrn.seminario.modelo.*;

public interface IApi {

	// METODOS PARA USUARIO
	void registrarUsuario(String username, String password, String email, String nombre, Integer rol, boolean activo) throws DataEmptyException, SQLException;
	UsuarioDTO obtenerUsuario(String username) throws DataEmptyException, SQLException;
	void eliminarUsuario(String username) throws StateChangeException;
	void updateUser(Usuario user) throws DataEmptyException, SQLException;
	List<UsuarioDTO> obtenerUsuarios() throws DataEmptyException, SQLException;
	void activarUsuario(String username) throws DataEmptyException, StateChangeException, SQLException;
	void desactivarUsuario(String username) throws StateChangeException, DataEmptyException, SQLException;

	// METODOS PARA ROLES 
	List<RolDTO> obtenerRoles() throws DataEmptyException;
	List<RolDTO> obtenerRolesActivos() throws DataEmptyException;
	void guardarRol(Integer codigo, String descripcion, boolean estado) throws StateChangeException;
	RolDTO obtenerRolPorCodigo(Integer codigo);
	void activarRol(Integer codigo) throws StateChangeException;
	void desactivarRol(Integer codigo) throws StateChangeException;

	// METODOS PARA VOLUNTARIOS 
	void registrarVoluntario(VoluntarioDTO dto)throws ErrorInsertException;
	void eliminarVoluntario(int dni)throws ErrorDeleteException;
	VoluntarioDTO obtenerVoluntario(int DNI)throws EntidadNoEncontradaException ;
	List<VoluntarioDTO> obtenerVoluntarios() throws EntidadNoEncontradaException;	void updateVol(VoluntarioDTO dto)throws ErrorUpdateException ;
	List<VoluntarioDTO> VoluntariosConLicencias()throws EntidadNoEncontradaException ; // retorna voluntarios con licencias vigentes

	// METODOS PARA DONANTES
	void registrarDonante(DonanteDTO don) throws SQLException, DataEmptyException;
	void eliminarDonante(int dni) throws SQLException;
	DonanteDTO obtenerDonante(int DNI) throws SQLException;
	List<DonanteDTO> obtenerDonantes() throws SQLException;
	void updateDonante(DonanteDTO dto) throws SQLException, DataEmptyException;

	// METODOS PARA DONACIONES 
	void eliminarDonacion(long id) throws ErrorDeleteException;
	List<DonacionDTO> obtenerDonaciones() throws EntidadNoEncontradaException;
	DonacionDTO obtenerDonacion(long id) throws EntidadNoEncontradaException;
	void updateDonacion(DonacionDTO dto) throws ErrorUpdateException;
	List<DonacionDTO> buscarDonaciones(int nroPedido) throws SQLException; 
	
	 //-> metodos para hacer donaciones dinamicas
	// 1. Este es para que la Tabla de la ventana se llene
    // (Si querés, podés borrarlo y usar 'buscarDonaciones' en la ventana, pero agregalo por ahora para que compile)
    List<DonacionDTO> obtenerDonacionesPorPedido(int idPedido) throws DataEmptyException, SQLException;

    // 2. ESTE ES EL CLAVE: El que hace la resta matemática y actualiza la base
    void registrarRetiroParcial(long idDonacion, int cantidadRetirada) throws ValorInvalidoException, EntidadNoEncontradaException, SQLException;
    
    
	// dado un pedido de donacion busca las donaciones que tiene asignadas.

	// METODOS PARA PEDIDOS DE DONACIÓN 
	void registrarPedidoDeDonacion(PedidoDonacionDTO dto) throws PedidoInvalidoException;
	void eliminarPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException;
	PedidoDonacionDTO obtenerPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException;
	List<PedidoDonacionDTO> obtenerPedidosDeDonacion() throws PedidoInvalidoException;
	void updatePedidoDeDonacion(PedidoDonacionDTO pedido) throws PedidoInvalidoException, EntidadNoEncontradaException;
	List<PedidoDonacionDTO> obtenerPedidosDeDonacionNoAsignados() throws EntidadNoEncontradaException;
	boolean cancelarPedido(int nropedido) throws PedidoInvalidoException;
	
	// METODOS PARA ORDENES DE RETIRO 
	void crearOrdenRetiro(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException;
	void eliminaarOrdendDeRetiro(int nOrden)throws ErrorDeleteException;
	OrdenDeRetiroDTO obtenerOrden(int nOrden) throws EntidadNoEncontradaException;
	List<OrdenDeRetiroDTO> obtenerOrdenes() throws EntidadNoEncontradaException;
	void updateOrden(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException, ErrorUpdateException;
	List<OrdenDeRetiroDTO> obtenerOrdenesNoFinalizadas() throws EntidadNoEncontradaException;
	Date FechaRealizacionOrden (int nroOrden)throws ServiceException; 
	int obtenerEstado (int nroOrden)throws ServiceException;
	//nuevo 
	void marcarOrdenComoFinalizada(int nOrden) throws EntidadNoEncontradaException, ErrorUpdateException;

	// METODOS PARA VISITAS 
	void registrarVisita(VisitaDTO dto) throws DataEmptyException;
	void eliminarVisita(long id); 
	VisitaDTO obtenerVisita(long id) throws DataEmptyException;
	List<VisitaDTO> obtenerVisitas() throws DataEmptyException;
	void updateVisita(VisitaDTO dto) throws DataEmptyException; // O EntidadNoEncontradaException si prefieres cambiarlo

	// METODOS PARA LICENCIAS DE CONDUCIR 
	void registrarLicencia(LicenciaConducirDTO dto) throws SQLException;
	void eliminarLicencia(int id);
	LicenciaConducirDTO obtenerLicencia(int id);
	List<LicenciaConducirDTO> obtenerLicencias();
	void updateLicencia(LicenciaConducirDTO dto);

	// METODOS PARA VEHICULOS 
	void registrarVehiculo(VehiculoDTO dto);
	void eliminarVehiculo(String patente);
	VehiculoDTO obtenerVehiculo(String patente);
	List<VehiculoDTO> obtenerVehiculos();
	void updateVehiculo(VehiculoDTO dto);
	void cambiarEstado(String patente);
	boolean tieneOrdenesActivas(String patente);
	
	// METODOS PARA  VIVIENDAS 
	public void eliminarVivienda(String calle, int numDir);
	ViviendaDTO obtenerVivienda(String calle, int numDir)throws EntidadNoEncontradaException ;
	List<ViviendaDTO> obtenerViviendas()throws EntidadNoEncontradaException ;
	
	//nueva parte del trabajo
	// METODOS PARA GESTION DE STOCK 
		void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia) throws Exception;
		void registrarSalidaStock(int idArticulo, int cantidad, String destino) throws Exception;
		List<ArticuloDTO> obtenerInventario() throws Exception;
		List<ArticuloDTO> obtenerInventarioPorCategoria(int idCategoria) throws Exception;

	// METODOS PARA HISTORIAL 
	List<MovimientoStockDTO> obtenerHistorialMovimientos() throws Exception;
	
	//linea nueva para gestionar el inventario!!!!!!!!!
	List<Object[]> obtenerPendientesClasificacion();	
	void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia, int idDonacionOrigen) throws Exception;
	// NUEVO: Para llenar la tabla de la ventana "Entregas" (Solo stock > 0 y formato tabla)
    List<Object[]> obtenerStockParaEntregas();
   
    // --- GESTIÓN DE BENEFICIARIOS ---

 	// 1. CREAR
 	void registrarBeneficiario(BeneficiarioDTO beneficiario) throws BeneficiarioException, ErrorInsertException, DataEmptyException, ValorInvalidoException;
 	// 2. LEER
 	List<BeneficiarioDTO> obtenerBeneficiariosActivos() throws BeneficiarioException;
 	List<BeneficiarioDTO> obtenerTodosLosBeneficiarios() throws BeneficiarioException;

 	// 3. ACTUALIZAR
 	void modificarBeneficiario(BeneficiarioDTO beneficiario) throws BeneficiarioException, ErrorUpdateException, DataEmptyException, ValorInvalidoException;
 	// 4. ESTADOS (Activar/Desactivar)
 	void activarBeneficiario(Integer id) throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException;
 	void desactivarBeneficiario(Integer id) throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException;
 	// 5. ELIMINAR (Físico)
 	void eliminarBeneficiario(Integer id) throws BeneficiarioException, ErrorDeleteException, EntidadNoEncontradaException;


 	
 	    // --- GESTIÓN DE ÓRDENES DE ENTREGA ---
 	    
 	    // 1. CREAR (Guardar la orden nueva)
 	    void crearOrdenEntrega(OrdenEntregaDTO dto) throws Exception;

 	    // 2. ELIMINAR (Borrar una orden pendiente)
 	    void eliminarOrdenEntrega(int idOrden) throws Exception;

 	    // 3. LEER UNA (Buscar por ID)
 	    OrdenEntregaDTO obtenerOrdenEntrega(int idOrden) throws Exception;

 	    // 4. LEER TODAS (Para la tabla de "Lista de Órdenes") <--- ¡ESTE ES EL QUE TE FALTABA!
 	    List<OrdenEntregaDTO> obtenerTodasLasOrdenesEntrega() throws Exception;

 	    // 5. ACTUALIZAR (Modificar datos generales)
 	    void actualizarOrdenEntrega(OrdenEntregaDTO dto) throws Exception;

 	    // 6. FILTROS (Solo las pendientes, para no llenar el combo de cosas viejas)
 	    List<OrdenEntregaDTO> obtenerOrdenesEntregaPendientes() throws Exception;

 	    // 7. ESTADOS Y FECHAS
 	    Date obtenerFechaRealizacionEntrega(int idOrden) throws Exception;
 	    int obtenerEstadoEntrega(int idOrden) throws Exception;

 	    // 8. FINALIZAR (Marcar como entregada)
 	    void marcarOrdenEntregaComoFinalizada(int idOrden) throws Exception;
 	    
 	    //registrar visitas
 	   void registrarVisitaEntrega(VisitaEntregaDTO visitaDTO) throws Exception;
 	   
 	   //VENTANA que ve productos:
 	  List<ArticuloDTO> obtenerItemsDeOrden(int idOrden) throws Exception;
 	  public List<VisitaEntregaDTO> obtenerTodasLasVisitasEntrega() throws Exception;
 	    
 	  
 	    public int obtenerAcumuladoEntregado(int idOrden, String producto);
}

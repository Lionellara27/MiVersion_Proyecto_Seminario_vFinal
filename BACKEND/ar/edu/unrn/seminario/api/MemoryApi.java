package ar.edu.unrn.seminario.api;

import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import javax.swing.JOptionPane;

import ar.edu.unrn.seminario.dto.ArticuloDTO;
import ar.edu.unrn.seminario.dto.BeneficiarioDTO;
import ar.edu.unrn.seminario.dto.DonacionDTO;
import ar.edu.unrn.seminario.dto.DonanteDTO;
import ar.edu.unrn.seminario.dto.LicenciaConducirDTO;
import ar.edu.unrn.seminario.dto.MovimientoStockDTO;
import ar.edu.unrn.seminario.dto.OrdenDeRetiroDTO;
import ar.edu.unrn.seminario.dto.OrdenEntregaDTO;
import ar.edu.unrn.seminario.dto.PedidoDonacionDTO;
import ar.edu.unrn.seminario.dto.RolDTO;
import ar.edu.unrn.seminario.dto.UsuarioDTO;
import ar.edu.unrn.seminario.dto.VehiculoDTO;
import ar.edu.unrn.seminario.dto.VisitaDTO;
import ar.edu.unrn.seminario.dto.VisitaEntregaDTO;
import ar.edu.unrn.seminario.dto.ViviendaDTO;
import ar.edu.unrn.seminario.dto.VoluntarioDTO;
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
import ar.edu.unrn.seminario.mapper.DonanteMapper;
import ar.edu.unrn.seminario.mapper.LicenciaConducirMapper;
import ar.edu.unrn.seminario.mapper.VoluntarioMapper;
import ar.edu.unrn.seminario.mapper.VisitaMapper;
import ar.edu.unrn.seminario.mapper.VehiculoMapper;
import ar.edu.unrn.seminario.mapper.ViviendaMapper;
import ar.edu.unrn.seminario.mapper.DonacionMapper;
import ar.edu.unrn.seminario.mapper.OrdenRetiroMapper;
import ar.edu.unrn.seminario.mapper.PedidoDonacionMapper;
import ar.edu.unrn.seminario.modelo.Donacion;
import ar.edu.unrn.seminario.modelo.Donante;
import ar.edu.unrn.seminario.modelo.LicenciaDeConducir;
import ar.edu.unrn.seminario.modelo.OrdenDeRetiro;
import ar.edu.unrn.seminario.modelo.PedidoDeDonacion;
import ar.edu.unrn.seminario.modelo.Rol;
import ar.edu.unrn.seminario.modelo.Usuario;
import ar.edu.unrn.seminario.modelo.Vehiculo;
import ar.edu.unrn.seminario.modelo.Visita;
import ar.edu.unrn.seminario.modelo.Vivienda;
import ar.edu.unrn.seminario.modelo.Voluntario;

public class MemoryApi implements IApi {

	@Override
	public void registrarUsuario(String username, String password, String email, String nombre, Integer rol,
			boolean activo) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public UsuarioDTO obtenerUsuario(String username) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void eliminarUsuario(String username) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateUser(Usuario user) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<UsuarioDTO> obtenerUsuarios() throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void activarUsuario(String username) throws DataEmptyException, StateChangeException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarUsuario(String username) throws StateChangeException, DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<RolDTO> obtenerRoles() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RolDTO> obtenerRolesActivos() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void guardarRol(Integer codigo, String descripcion, boolean estado) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public RolDTO obtenerRolPorCodigo(Integer codigo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void activarRol(Integer codigo) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarRol(Integer codigo) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVoluntario(VoluntarioDTO dto) throws ErrorInsertException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVoluntario(int dni) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VoluntarioDTO obtenerVoluntario(int DNI) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VoluntarioDTO> obtenerVoluntarios() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVol(VoluntarioDTO dto) throws ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<VoluntarioDTO> VoluntariosConLicencias() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarDonante(DonanteDTO don) throws SQLException, DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarDonante(int dni) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public DonanteDTO obtenerDonante(int DNI) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DonanteDTO> obtenerDonantes() throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateDonante(DonanteDTO dto) throws SQLException, DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarDonacion(long id) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<DonacionDTO> obtenerDonaciones() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public DonacionDTO obtenerDonacion(long id) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateDonacion(DonacionDTO dto) throws ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<DonacionDTO> buscarDonaciones(int nroPedido) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DonacionDTO> obtenerDonacionesPorPedido(int idPedido) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarRetiroParcial(long idDonacion, int cantidadRetirada)
			throws ValorInvalidoException, EntidadNoEncontradaException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarPedidoDeDonacion(PedidoDonacionDTO dto) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public PedidoDonacionDTO obtenerPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PedidoDonacionDTO> obtenerPedidosDeDonacion() throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updatePedidoDeDonacion(PedidoDonacionDTO pedido)
			throws PedidoInvalidoException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<PedidoDonacionDTO> obtenerPedidosDeDonacionNoAsignados() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean cancelarPedido(int nropedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void crearOrdenRetiro(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminaarOrdendDeRetiro(int nOrden) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public OrdenDeRetiroDTO obtenerOrden(int nOrden) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdenDeRetiroDTO> obtenerOrdenes() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateOrden(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException, ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<OrdenDeRetiroDTO> obtenerOrdenesNoFinalizadas() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Date FechaRealizacionOrden(int nroOrden) throws ServiceException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int obtenerEstado(int nroOrden) throws ServiceException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void marcarOrdenComoFinalizada(int nOrden) throws EntidadNoEncontradaException, ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVisita(VisitaDTO dto) throws DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVisita(long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VisitaDTO obtenerVisita(long id) throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VisitaDTO> obtenerVisitas() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVisita(VisitaDTO dto) throws DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarLicencia(LicenciaConducirDTO dto) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarLicencia(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public LicenciaConducirDTO obtenerLicencia(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<LicenciaConducirDTO> obtenerLicencias() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateLicencia(LicenciaConducirDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVehiculo(VehiculoDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVehiculo(String patente) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VehiculoDTO obtenerVehiculo(String patente) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VehiculoDTO> obtenerVehiculos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVehiculo(VehiculoDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cambiarEstado(String patente) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean tieneOrdenesActivas(String patente) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void eliminarVivienda(String calle, int numDir) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public ViviendaDTO obtenerVivienda(String calle, int numDir) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ViviendaDTO> obtenerViviendas() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia)
			throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarSalidaStock(int idArticulo, int cantidad, String destino) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<ArticuloDTO> obtenerInventario() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ArticuloDTO> obtenerInventarioPorCategoria(int idCategoria) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<MovimientoStockDTO> obtenerHistorialMovimientos() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Object[]> obtenerPendientesClasificacion() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia,
			int idDonacionOrigen) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Object[]> obtenerStockParaEntregas() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarBeneficiario(BeneficiarioDTO beneficiario)
			throws BeneficiarioException, ErrorInsertException, DataEmptyException, ValorInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<BeneficiarioDTO> obtenerBeneficiariosActivos() throws BeneficiarioException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BeneficiarioDTO> obtenerTodosLosBeneficiarios() throws BeneficiarioException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void modificarBeneficiario(BeneficiarioDTO beneficiario)
			throws BeneficiarioException, ErrorUpdateException, DataEmptyException, ValorInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void activarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorDeleteException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void crearOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarOrdenEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public OrdenEntregaDTO obtenerOrdenEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdenEntregaDTO> obtenerTodasLasOrdenesEntrega() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void actualizarOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<OrdenEntregaDTO> obtenerOrdenesEntregaPendientes() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Date obtenerFechaRealizacionEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int obtenerEstadoEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void marcarOrdenEntregaComoFinalizada(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		
	}/*

	@Override
	public void registrarUsuario(String username, String password, String email, String nombre, Integer rol,
			boolean activo) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public UsuarioDTO obtenerUsuario(String username) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void eliminarUsuario(String username) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateUser(Usuario user) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<UsuarioDTO> obtenerUsuarios() throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void activarUsuario(String username) throws DataEmptyException, StateChangeException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarUsuario(String username) throws StateChangeException, DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<RolDTO> obtenerRoles() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RolDTO> obtenerRolesActivos() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void guardarRol(Integer codigo, String descripcion, boolean estado) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public RolDTO obtenerRolPorCodigo(Integer codigo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void activarRol(Integer codigo) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarRol(Integer codigo) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVoluntario(VoluntarioDTO dto) throws ErrorInsertException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVoluntario(int dni) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VoluntarioDTO obtenerVoluntario(int DNI) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VoluntarioDTO> obtenerVoluntarios() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVol(VoluntarioDTO dto) throws ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<VoluntarioDTO> VoluntariosConLicencias() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarDonante(DonanteDTO don) throws SQLException, DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarDonante(int dni) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public DonanteDTO obtenerDonante(int DNI) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DonanteDTO> obtenerDonantes() throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateDonante(DonanteDTO dto) throws SQLException, DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarDonacion(long id) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<DonacionDTO> obtenerDonaciones() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public DonacionDTO obtenerDonacion(long id) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateDonacion(DonacionDTO dto) throws ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<DonacionDTO> buscarDonaciones(int nroPedido) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DonacionDTO> obtenerDonacionesPorPedido(int idPedido) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarRetiroParcial(long idDonacion, int cantidadRetirada)
			throws ValorInvalidoException, EntidadNoEncontradaException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarPedidoDeDonacion(PedidoDonacionDTO dto) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public PedidoDonacionDTO obtenerPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PedidoDonacionDTO> obtenerPedidosDeDonacion() throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updatePedidoDeDonacion(PedidoDonacionDTO pedido)
			throws PedidoInvalidoException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<PedidoDonacionDTO> obtenerPedidosDeDonacionNoAsignados() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean cancelarPedido(int nropedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void crearOrdenRetiro(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminaarOrdendDeRetiro(int nOrden) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public OrdenDeRetiroDTO obtenerOrden(int nOrden) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdenDeRetiroDTO> obtenerOrdenes() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateOrden(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException, ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<OrdenDeRetiroDTO> obtenerOrdenesNoFinalizadas() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Date FechaRealizacionOrden(int nroOrden) throws ServiceException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int obtenerEstado(int nroOrden) throws ServiceException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void marcarOrdenComoFinalizada(int nOrden) throws EntidadNoEncontradaException, ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVisita(VisitaDTO dto) throws DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVisita(long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VisitaDTO obtenerVisita(long id) throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VisitaDTO> obtenerVisitas() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVisita(VisitaDTO dto) throws DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarLicencia(LicenciaConducirDTO dto) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarLicencia(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public LicenciaConducirDTO obtenerLicencia(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<LicenciaConducirDTO> obtenerLicencias() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateLicencia(LicenciaConducirDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVehiculo(VehiculoDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVehiculo(String patente) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VehiculoDTO obtenerVehiculo(String patente) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VehiculoDTO> obtenerVehiculos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVehiculo(VehiculoDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cambiarEstado(String patente) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean tieneOrdenesActivas(String patente) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void eliminarVivienda(String calle, int numDir) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public ViviendaDTO obtenerVivienda(String calle, int numDir) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ViviendaDTO> obtenerViviendas() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia)
			throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarSalidaStock(int idArticulo, int cantidad, String destino) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<ArticuloDTO> obtenerInventario() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ArticuloDTO> obtenerInventarioPorCategoria(int idCategoria) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<MovimientoStockDTO> obtenerHistorialMovimientos() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Object[]> obtenerPendientesClasificacion() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia,
			int idDonacionOrigen) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Object[]> obtenerStockParaEntregas() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarBeneficiario(BeneficiarioDTO beneficiario)
			throws BeneficiarioException, ErrorInsertException, DataEmptyException, ValorInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<BeneficiarioDTO> obtenerBeneficiariosActivos() throws BeneficiarioException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BeneficiarioDTO> obtenerTodosLosBeneficiarios() throws BeneficiarioException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void modificarBeneficiario(BeneficiarioDTO beneficiario)
			throws BeneficiarioException, ErrorUpdateException, DataEmptyException, ValorInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void activarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorDeleteException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void crearOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarOrdenEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public OrdenEntregaDTO obtenerOrdenEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdenEntregaDTO> obtenerTodasLasOrdenesEntrega() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void actualizarOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<OrdenEntregaDTO> obtenerOrdenesEntregaPendientes() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Date obtenerFechaRealizacionEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int obtenerEstadoEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void marcarOrdenEntregaComoFinalizada(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarUsuario(String username, String password, String email, String nombre, Integer rol,
			boolean activo) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public UsuarioDTO obtenerUsuario(String username) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void eliminarUsuario(String username) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateUser(Usuario user) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<UsuarioDTO> obtenerUsuarios() throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void activarUsuario(String username) throws DataEmptyException, StateChangeException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarUsuario(String username) throws StateChangeException, DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<RolDTO> obtenerRoles() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RolDTO> obtenerRolesActivos() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void guardarRol(Integer codigo, String descripcion, boolean estado) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public RolDTO obtenerRolPorCodigo(Integer codigo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void activarRol(Integer codigo) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarRol(Integer codigo) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVoluntario(VoluntarioDTO dto) throws ErrorInsertException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVoluntario(int dni) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VoluntarioDTO obtenerVoluntario(int DNI) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VoluntarioDTO> obtenerVoluntarios() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVol(VoluntarioDTO dto) throws ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<VoluntarioDTO> VoluntariosConLicencias() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarDonante(DonanteDTO don) throws SQLException, DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarDonante(int dni) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public DonanteDTO obtenerDonante(int DNI) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DonanteDTO> obtenerDonantes() throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateDonante(DonanteDTO dto) throws SQLException, DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarDonacion(long id) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<DonacionDTO> obtenerDonaciones() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public DonacionDTO obtenerDonacion(long id) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateDonacion(DonacionDTO dto) throws ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<DonacionDTO> buscarDonaciones(int nroPedido) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DonacionDTO> obtenerDonacionesPorPedido(int idPedido) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarRetiroParcial(long idDonacion, int cantidadRetirada)
			throws ValorInvalidoException, EntidadNoEncontradaException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarPedidoDeDonacion(PedidoDonacionDTO dto) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public PedidoDonacionDTO obtenerPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PedidoDonacionDTO> obtenerPedidosDeDonacion() throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updatePedidoDeDonacion(PedidoDonacionDTO pedido)
			throws PedidoInvalidoException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<PedidoDonacionDTO> obtenerPedidosDeDonacionNoAsignados() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean cancelarPedido(int nropedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void crearOrdenRetiro(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminaarOrdendDeRetiro(int nOrden) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public OrdenDeRetiroDTO obtenerOrden(int nOrden) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdenDeRetiroDTO> obtenerOrdenes() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateOrden(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException, ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<OrdenDeRetiroDTO> obtenerOrdenesNoFinalizadas() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Date FechaRealizacionOrden(int nroOrden) throws ServiceException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int obtenerEstado(int nroOrden) throws ServiceException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void marcarOrdenComoFinalizada(int nOrden) throws EntidadNoEncontradaException, ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVisita(VisitaDTO dto) throws DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVisita(long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VisitaDTO obtenerVisita(long id) throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VisitaDTO> obtenerVisitas() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVisita(VisitaDTO dto) throws DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarLicencia(LicenciaConducirDTO dto) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarLicencia(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public LicenciaConducirDTO obtenerLicencia(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<LicenciaConducirDTO> obtenerLicencias() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateLicencia(LicenciaConducirDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVehiculo(VehiculoDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVehiculo(String patente) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VehiculoDTO obtenerVehiculo(String patente) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VehiculoDTO> obtenerVehiculos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVehiculo(VehiculoDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cambiarEstado(String patente) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean tieneOrdenesActivas(String patente) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void eliminarVivienda(String calle, int numDir) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public ViviendaDTO obtenerVivienda(String calle, int numDir) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ViviendaDTO> obtenerViviendas() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia)
			throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarSalidaStock(int idArticulo, int cantidad, String destino) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<ArticuloDTO> obtenerInventario() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ArticuloDTO> obtenerInventarioPorCategoria(int idCategoria) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<MovimientoStockDTO> obtenerHistorialMovimientos() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Object[]> obtenerPendientesClasificacion() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia,
			int idDonacionOrigen) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Object[]> obtenerStockParaEntregas() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarBeneficiario(BeneficiarioDTO beneficiario)
			throws BeneficiarioException, ErrorInsertException, DataEmptyException, ValorInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<BeneficiarioDTO> obtenerBeneficiariosActivos() throws BeneficiarioException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BeneficiarioDTO> obtenerTodosLosBeneficiarios() throws BeneficiarioException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void modificarBeneficiario(BeneficiarioDTO beneficiario)
			throws BeneficiarioException, ErrorUpdateException, DataEmptyException, ValorInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void activarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorDeleteException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void crearOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarOrdenEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public OrdenEntregaDTO obtenerOrdenEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdenEntregaDTO> obtenerTodasLasOrdenesEntrega() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void actualizarOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<OrdenEntregaDTO> obtenerOrdenesEntregaPendientes() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Date obtenerFechaRealizacionEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int obtenerEstadoEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void marcarOrdenEntregaComoFinalizada(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public void registrarUsuario(String username, String password, String email, String nombre, Integer rol,
			boolean activo) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public UsuarioDTO obtenerUsuario(String username) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void eliminarUsuario(String username) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateUser(Usuario user) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<UsuarioDTO> obtenerUsuarios() throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void activarUsuario(String username) throws DataEmptyException, StateChangeException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarUsuario(String username) throws StateChangeException, DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<RolDTO> obtenerRoles() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RolDTO> obtenerRolesActivos() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void guardarRol(Integer codigo, String descripcion, boolean estado) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public RolDTO obtenerRolPorCodigo(Integer codigo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void activarRol(Integer codigo) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarRol(Integer codigo) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVoluntario(VoluntarioDTO dto) throws ErrorInsertException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVoluntario(int dni) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VoluntarioDTO obtenerVoluntario(int DNI) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VoluntarioDTO> obtenerVoluntarios() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVol(VoluntarioDTO dto) throws ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<VoluntarioDTO> VoluntariosConLicencias() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarDonante(DonanteDTO don) throws SQLException, DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarDonante(int dni) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public DonanteDTO obtenerDonante(int DNI) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DonanteDTO> obtenerDonantes() throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateDonante(DonanteDTO dto) throws SQLException, DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarDonacion(long id) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<DonacionDTO> obtenerDonaciones() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public DonacionDTO obtenerDonacion(long id) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateDonacion(DonacionDTO dto) throws ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<DonacionDTO> buscarDonaciones(int nroPedido) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DonacionDTO> obtenerDonacionesPorPedido(int idPedido) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarRetiroParcial(long idDonacion, int cantidadRetirada)
			throws ValorInvalidoException, EntidadNoEncontradaException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarPedidoDeDonacion(PedidoDonacionDTO dto) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public PedidoDonacionDTO obtenerPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PedidoDonacionDTO> obtenerPedidosDeDonacion() throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updatePedidoDeDonacion(PedidoDonacionDTO pedido)
			throws PedidoInvalidoException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<PedidoDonacionDTO> obtenerPedidosDeDonacionNoAsignados() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean cancelarPedido(int nropedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void crearOrdenRetiro(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminaarOrdendDeRetiro(int nOrden) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public OrdenDeRetiroDTO obtenerOrden(int nOrden) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdenDeRetiroDTO> obtenerOrdenes() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateOrden(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException, ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<OrdenDeRetiroDTO> obtenerOrdenesNoFinalizadas() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Date FechaRealizacionOrden(int nroOrden) throws ServiceException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int obtenerEstado(int nroOrden) throws ServiceException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void marcarOrdenComoFinalizada(int nOrden) throws EntidadNoEncontradaException, ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVisita(VisitaDTO dto) throws DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVisita(long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VisitaDTO obtenerVisita(long id) throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VisitaDTO> obtenerVisitas() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVisita(VisitaDTO dto) throws DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarLicencia(LicenciaConducirDTO dto) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarLicencia(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public LicenciaConducirDTO obtenerLicencia(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<LicenciaConducirDTO> obtenerLicencias() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateLicencia(LicenciaConducirDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVehiculo(VehiculoDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVehiculo(String patente) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VehiculoDTO obtenerVehiculo(String patente) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VehiculoDTO> obtenerVehiculos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVehiculo(VehiculoDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cambiarEstado(String patente) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean tieneOrdenesActivas(String patente) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void eliminarVivienda(String calle, int numDir) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public ViviendaDTO obtenerVivienda(String calle, int numDir) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ViviendaDTO> obtenerViviendas() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia)
			throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarSalidaStock(int idArticulo, int cantidad, String destino) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<ArticuloDTO> obtenerInventario() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ArticuloDTO> obtenerInventarioPorCategoria(int idCategoria) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<MovimientoStockDTO> obtenerHistorialMovimientos() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Object[]> obtenerPendientesClasificacion() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia,
			int idDonacionOrigen) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Object[]> obtenerStockParaEntregas() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarBeneficiario(BeneficiarioDTO beneficiario)
			throws BeneficiarioException, ErrorInsertException, DataEmptyException, ValorInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<BeneficiarioDTO> obtenerBeneficiariosActivos() throws BeneficiarioException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BeneficiarioDTO> obtenerTodosLosBeneficiarios() throws BeneficiarioException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void modificarBeneficiario(BeneficiarioDTO beneficiario)
			throws BeneficiarioException, ErrorUpdateException, DataEmptyException, ValorInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void activarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorDeleteException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void crearOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarOrdenEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public OrdenEntregaDTO obtenerOrdenEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdenEntregaDTO> obtenerTodasLasOrdenesEntrega() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void actualizarOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<OrdenEntregaDTO> obtenerOrdenesEntregaPendientes() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Date obtenerFechaRealizacionEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int obtenerEstadoEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void marcarOrdenEntregaComoFinalizada(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarUsuario(String username, String password, String email, String nombre, Integer rol,
			boolean activo) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public UsuarioDTO obtenerUsuario(String username) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void eliminarUsuario(String username) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateUser(Usuario user) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<UsuarioDTO> obtenerUsuarios() throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void activarUsuario(String username) throws DataEmptyException, StateChangeException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarUsuario(String username) throws StateChangeException, DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<RolDTO> obtenerRoles() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RolDTO> obtenerRolesActivos() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void guardarRol(Integer codigo, String descripcion, boolean estado) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public RolDTO obtenerRolPorCodigo(Integer codigo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void activarRol(Integer codigo) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarRol(Integer codigo) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVoluntario(VoluntarioDTO dto) throws ErrorInsertException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVoluntario(int dni) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VoluntarioDTO obtenerVoluntario(int DNI) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VoluntarioDTO> obtenerVoluntarios() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVol(VoluntarioDTO dto) throws ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<VoluntarioDTO> VoluntariosConLicencias() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarDonante(DonanteDTO don) throws SQLException, DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarDonante(int dni) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public DonanteDTO obtenerDonante(int DNI) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DonanteDTO> obtenerDonantes() throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateDonante(DonanteDTO dto) throws SQLException, DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarDonacion(long id) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<DonacionDTO> obtenerDonaciones() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public DonacionDTO obtenerDonacion(long id) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateDonacion(DonacionDTO dto) throws ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<DonacionDTO> buscarDonaciones(int nroPedido) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DonacionDTO> obtenerDonacionesPorPedido(int idPedido) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarRetiroParcial(long idDonacion, int cantidadRetirada)
			throws ValorInvalidoException, EntidadNoEncontradaException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarPedidoDeDonacion(PedidoDonacionDTO dto) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public PedidoDonacionDTO obtenerPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PedidoDonacionDTO> obtenerPedidosDeDonacion() throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updatePedidoDeDonacion(PedidoDonacionDTO pedido)
			throws PedidoInvalidoException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<PedidoDonacionDTO> obtenerPedidosDeDonacionNoAsignados() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean cancelarPedido(int nropedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void crearOrdenRetiro(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminaarOrdendDeRetiro(int nOrden) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public OrdenDeRetiroDTO obtenerOrden(int nOrden) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdenDeRetiroDTO> obtenerOrdenes() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateOrden(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException, ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<OrdenDeRetiroDTO> obtenerOrdenesNoFinalizadas() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Date FechaRealizacionOrden(int nroOrden) throws ServiceException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int obtenerEstado(int nroOrden) throws ServiceException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void marcarOrdenComoFinalizada(int nOrden) throws EntidadNoEncontradaException, ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVisita(VisitaDTO dto) throws DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVisita(long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VisitaDTO obtenerVisita(long id) throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VisitaDTO> obtenerVisitas() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVisita(VisitaDTO dto) throws DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarLicencia(LicenciaConducirDTO dto) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarLicencia(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public LicenciaConducirDTO obtenerLicencia(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<LicenciaConducirDTO> obtenerLicencias() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateLicencia(LicenciaConducirDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVehiculo(VehiculoDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVehiculo(String patente) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VehiculoDTO obtenerVehiculo(String patente) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VehiculoDTO> obtenerVehiculos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVehiculo(VehiculoDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cambiarEstado(String patente) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean tieneOrdenesActivas(String patente) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void eliminarVivienda(String calle, int numDir) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public ViviendaDTO obtenerVivienda(String calle, int numDir) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ViviendaDTO> obtenerViviendas() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia)
			throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarSalidaStock(int idArticulo, int cantidad, String destino) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<ArticuloDTO> obtenerInventario() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ArticuloDTO> obtenerInventarioPorCategoria(int idCategoria) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<MovimientoStockDTO> obtenerHistorialMovimientos() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Object[]> obtenerPendientesClasificacion() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia,
			int idDonacionOrigen) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Object[]> obtenerStockParaEntregas() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarBeneficiario(BeneficiarioDTO beneficiario)
			throws BeneficiarioException, ErrorInsertException, DataEmptyException, ValorInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<BeneficiarioDTO> obtenerBeneficiariosActivos() throws BeneficiarioException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BeneficiarioDTO> obtenerTodosLosBeneficiarios() throws BeneficiarioException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void modificarBeneficiario(BeneficiarioDTO beneficiario)
			throws BeneficiarioException, ErrorUpdateException, DataEmptyException, ValorInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void activarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorDeleteException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void crearOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarOrdenEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public OrdenEntregaDTO obtenerOrdenEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdenEntregaDTO> obtenerTodasLasOrdenesEntrega() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void actualizarOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<OrdenEntregaDTO> obtenerOrdenesEntregaPendientes() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Date obtenerFechaRealizacionEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int obtenerEstadoEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void marcarOrdenEntregaComoFinalizada(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarUsuario(String username, String password, String email, String nombre, Integer rol,
			boolean activo) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public UsuarioDTO obtenerUsuario(String username) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void eliminarUsuario(String username) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateUser(Usuario user) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<UsuarioDTO> obtenerUsuarios() throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void activarUsuario(String username) throws DataEmptyException, StateChangeException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarUsuario(String username) throws StateChangeException, DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<RolDTO> obtenerRoles() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RolDTO> obtenerRolesActivos() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void guardarRol(Integer codigo, String descripcion, boolean estado) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public RolDTO obtenerRolPorCodigo(Integer codigo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void activarRol(Integer codigo) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarRol(Integer codigo) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVoluntario(VoluntarioDTO dto) throws ErrorInsertException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVoluntario(int dni) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VoluntarioDTO obtenerVoluntario(int DNI) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VoluntarioDTO> obtenerVoluntarios() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVol(VoluntarioDTO dto) throws ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<VoluntarioDTO> VoluntariosConLicencias() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarDonante(DonanteDTO don) throws SQLException, DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarDonante(int dni) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public DonanteDTO obtenerDonante(int DNI) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DonanteDTO> obtenerDonantes() throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateDonante(DonanteDTO dto) throws SQLException, DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarDonacion(long id) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<DonacionDTO> obtenerDonaciones() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public DonacionDTO obtenerDonacion(long id) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateDonacion(DonacionDTO dto) throws ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<DonacionDTO> buscarDonaciones(int nroPedido) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DonacionDTO> obtenerDonacionesPorPedido(int idPedido) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarRetiroParcial(long idDonacion, int cantidadRetirada)
			throws ValorInvalidoException, EntidadNoEncontradaException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarPedidoDeDonacion(PedidoDonacionDTO dto) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public PedidoDonacionDTO obtenerPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PedidoDonacionDTO> obtenerPedidosDeDonacion() throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updatePedidoDeDonacion(PedidoDonacionDTO pedido)
			throws PedidoInvalidoException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<PedidoDonacionDTO> obtenerPedidosDeDonacionNoAsignados() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean cancelarPedido(int nropedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void crearOrdenRetiro(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminaarOrdendDeRetiro(int nOrden) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public OrdenDeRetiroDTO obtenerOrden(int nOrden) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdenDeRetiroDTO> obtenerOrdenes() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateOrden(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException, ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<OrdenDeRetiroDTO> obtenerOrdenesNoFinalizadas() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Date FechaRealizacionOrden(int nroOrden) throws ServiceException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int obtenerEstado(int nroOrden) throws ServiceException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void marcarOrdenComoFinalizada(int nOrden) throws EntidadNoEncontradaException, ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVisita(VisitaDTO dto) throws DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVisita(long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VisitaDTO obtenerVisita(long id) throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VisitaDTO> obtenerVisitas() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVisita(VisitaDTO dto) throws DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarLicencia(LicenciaConducirDTO dto) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarLicencia(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public LicenciaConducirDTO obtenerLicencia(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<LicenciaConducirDTO> obtenerLicencias() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateLicencia(LicenciaConducirDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVehiculo(VehiculoDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVehiculo(String patente) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VehiculoDTO obtenerVehiculo(String patente) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VehiculoDTO> obtenerVehiculos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVehiculo(VehiculoDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cambiarEstado(String patente) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean tieneOrdenesActivas(String patente) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void eliminarVivienda(String calle, int numDir) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public ViviendaDTO obtenerVivienda(String calle, int numDir) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ViviendaDTO> obtenerViviendas() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia)
			throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarSalidaStock(int idArticulo, int cantidad, String destino) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<ArticuloDTO> obtenerInventario() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ArticuloDTO> obtenerInventarioPorCategoria(int idCategoria) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<MovimientoStockDTO> obtenerHistorialMovimientos() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Object[]> obtenerPendientesClasificacion() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia,
			int idDonacionOrigen) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Object[]> obtenerStockParaEntregas() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarBeneficiario(BeneficiarioDTO beneficiario)
			throws BeneficiarioException, ErrorInsertException, DataEmptyException, ValorInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<BeneficiarioDTO> obtenerBeneficiariosActivos() throws BeneficiarioException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BeneficiarioDTO> obtenerTodosLosBeneficiarios() throws BeneficiarioException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void modificarBeneficiario(BeneficiarioDTO beneficiario)
			throws BeneficiarioException, ErrorUpdateException, DataEmptyException, ValorInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void activarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorDeleteException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void crearOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarOrdenEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public OrdenEntregaDTO obtenerOrdenEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdenEntregaDTO> obtenerTodasLasOrdenesEntrega() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void actualizarOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<OrdenEntregaDTO> obtenerOrdenesEntregaPendientes() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Date obtenerFechaRealizacionEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int obtenerEstadoEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void marcarOrdenEntregaComoFinalizada(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		
	}
	
	
	@Override
	public void registrarUsuario(String username, String password, String email, String nombre, Integer rol,
			boolean activo) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public UsuarioDTO obtenerUsuario(String username) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void eliminarUsuario(String username) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateUser(Usuario user) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<UsuarioDTO> obtenerUsuarios() throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void activarUsuario(String username) throws DataEmptyException, StateChangeException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarUsuario(String username) throws StateChangeException, DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<RolDTO> obtenerRoles() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RolDTO> obtenerRolesActivos() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void guardarRol(Integer codigo, String descripcion, boolean estado) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public RolDTO obtenerRolPorCodigo(Integer codigo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void activarRol(Integer codigo) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarRol(Integer codigo) throws StateChangeException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVoluntario(VoluntarioDTO dto) throws ErrorInsertException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVoluntario(int dni) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VoluntarioDTO obtenerVoluntario(int DNI) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VoluntarioDTO> obtenerVoluntarios() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVol(VoluntarioDTO dto) throws ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<VoluntarioDTO> VoluntariosConLicencias() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarDonante(DonanteDTO don) throws SQLException, DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarDonante(int dni) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public DonanteDTO obtenerDonante(int DNI) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DonanteDTO> obtenerDonantes() throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateDonante(DonanteDTO dto) throws SQLException, DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarDonacion(long id) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<DonacionDTO> obtenerDonaciones() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public DonacionDTO obtenerDonacion(long id) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateDonacion(DonacionDTO dto) throws ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<DonacionDTO> buscarDonaciones(int nroPedido) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DonacionDTO> obtenerDonacionesPorPedido(int idPedido) throws DataEmptyException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarRetiroParcial(long idDonacion, int cantidadRetirada)
			throws ValorInvalidoException, EntidadNoEncontradaException, SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarPedidoDeDonacion(PedidoDonacionDTO dto) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public PedidoDonacionDTO obtenerPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PedidoDonacionDTO> obtenerPedidosDeDonacion() throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updatePedidoDeDonacion(PedidoDonacionDTO pedido)
			throws PedidoInvalidoException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<PedidoDonacionDTO> obtenerPedidosDeDonacionNoAsignados() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean cancelarPedido(int nropedido) throws PedidoInvalidoException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void crearOrdenRetiro(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminaarOrdendDeRetiro(int nOrden) throws ErrorDeleteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public OrdenDeRetiroDTO obtenerOrden(int nOrden) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdenDeRetiroDTO> obtenerOrdenes() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateOrden(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException, ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<OrdenDeRetiroDTO> obtenerOrdenesNoFinalizadas() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Date FechaRealizacionOrden(int nroOrden) throws ServiceException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int obtenerEstado(int nroOrden) throws ServiceException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void marcarOrdenComoFinalizada(int nOrden) throws EntidadNoEncontradaException, ErrorUpdateException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVisita(VisitaDTO dto) throws DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVisita(long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VisitaDTO obtenerVisita(long id) throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VisitaDTO> obtenerVisitas() throws DataEmptyException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVisita(VisitaDTO dto) throws DataEmptyException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarLicencia(LicenciaConducirDTO dto) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarLicencia(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public LicenciaConducirDTO obtenerLicencia(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<LicenciaConducirDTO> obtenerLicencias() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateLicencia(LicenciaConducirDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarVehiculo(VehiculoDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarVehiculo(String patente) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public VehiculoDTO obtenerVehiculo(String patente) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<VehiculoDTO> obtenerVehiculos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateVehiculo(VehiculoDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cambiarEstado(String patente) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean tieneOrdenesActivas(String patente) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void eliminarVivienda(String calle, int numDir) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public ViviendaDTO obtenerVivienda(String calle, int numDir) throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ViviendaDTO> obtenerViviendas() throws EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia)
			throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarSalidaStock(int idArticulo, int cantidad, String destino) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<ArticuloDTO> obtenerInventario() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ArticuloDTO> obtenerInventarioPorCategoria(int idCategoria) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<MovimientoStockDTO> obtenerHistorialMovimientos() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Object[]> obtenerPendientesClasificacion() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia,
			int idDonacionOrigen) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Object[]> obtenerStockParaEntregas() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void registrarBeneficiario(BeneficiarioDTO beneficiario)
			throws BeneficiarioException, ErrorInsertException, DataEmptyException, ValorInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<BeneficiarioDTO> obtenerBeneficiariosActivos() throws BeneficiarioException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BeneficiarioDTO> obtenerTodosLosBeneficiarios() throws BeneficiarioException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void modificarBeneficiario(BeneficiarioDTO beneficiario)
			throws BeneficiarioException, ErrorUpdateException, DataEmptyException, ValorInvalidoException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void activarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void desactivarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarBeneficiario(Integer id)
			throws BeneficiarioException, ErrorDeleteException, EntidadNoEncontradaException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void crearOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarOrdenEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public OrdenEntregaDTO obtenerOrdenEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdenEntregaDTO> obtenerTodasLasOrdenesEntrega() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void actualizarOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<OrdenEntregaDTO> obtenerOrdenesEntregaPendientes() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Date obtenerFechaRealizacionEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int obtenerEstadoEntrega(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void marcarOrdenEntregaComoFinalizada(int idOrden) throws Exception {
		// TODO Auto-generated method stub
		
		
	}

	private List<Rol>  roles = new ArrayList<Rol>();
	private Set<Usuario> usuarios = new HashSet<Usuario>();
	private Map<String, Integer> auten =new HashMap<String, Integer>();
	private List<Voluntario>  voluntarios = new ArrayList<Voluntario>();
	private List<Donante>  donantes = new ArrayList<Donante>();
	private List<Donacion>  donaciones = new ArrayList<Donacion>();
	private List<PedidoDeDonacion> pedidosDeDonacion = new ArrayList<>();
	private List<OrdenDeRetiro>  ordenes = new ArrayList<OrdenDeRetiro>();
	private List<Visita>  visitas = new ArrayList<Visita>();
	private List<LicenciaDeConducir>  licencias = new ArrayList<LicenciaDeConducir>();
	private List<Vehiculo>  vehiculos = new ArrayList<Vehiculo>();
	private List<Vivienda>  viviendas = new ArrayList<Vivienda>();
	 

	//Instancias de mappers 
	private final DonanteMapper donanteMapper = new DonanteMapper();
	private final VoluntarioMapper voluntarioMapper = new VoluntarioMapper();
	private final VisitaMapper visitaMapper = new VisitaMapper();
	 private final LicenciaConducirMapper licenciaMapper = new LicenciaConducirMapper();
	 private final VehiculoMapper vehiculoMapper = new VehiculoMapper();
	    private final ViviendaMapper vivendaMapper = new ViviendaMapper();
	    private final OrdenRetiroMapper ordenMapper = new OrdenRetiroMapper();
	    private final DonacionMapper donacionMapper = new DonacionMapper();
	    private final PedidoDonacionMapper pedidoMapper = new PedidoDonacionMapper();
	public MemoryApi() throws DataEmptyException {

		// datos iniciales
		this.roles.add(new Rol(1, "ADMIN"));
		this.roles.add(new Rol(2, "ESTUDIANTE"));
		this.roles.add(new Rol(3, "INVITADO"));
		inicializarUsuarios();
		
		for (Usuario usu : usuarios) {
			String username = usu.getUsuario();
			int contra = Integer.parseInt( usu.getContrasena());
			auten.put(username, contra);
		}
	}
	
	
	public boolean Autenticar(String user, int password) {
		boolean existe= false;
		if (auten.containsKey(user) && auten.get(user) == password) {
		    existe = true;
		}

		return existe;
	}
	private void inicializarUsuarios() throws DataEmptyException {
		registrarUsuario("admin", "1234", "admin@unrn.edu.ar", "Admin", 1, true);
		registrarUsuario("ldifabio", "4", "ldifabio@unrn.edu.ar", "Lucas ", 2, false);
		registrarUsuario("bjgorosito", "1234", "@unrn.edu.ar", "Bruno", 3,false);
	}
//usuariossssssssssssssss
	@Override
	public void updateUser(Usuario u) throws DataEmptyException, SQLException {
		eliminarUsuario(u.getUsuario());
		usuarios.add(u);
	}
	
	public void registrarUsuario(String username, String password, String email, String nombre, Integer rol, boolean activo) throws DataEmptyException {

		Rol role = this.buscarRol(rol);
		Usuario usuario = new Usuario(username, password, nombre, email, role, activo);
		this.usuarios.add(usuario);
	}
	@Override
	public List<UsuarioDTO> obtenerUsuarios() {
		List<UsuarioDTO> dtos = new ArrayList<>();
		for (Usuario u : this.usuarios) {
			dtos.add(new UsuarioDTO(u.getUsuario(), u.getContrasena(), u.getNombre(), u.getEmail(),
					u.getRol().getNombre(), u.isActivo()));
		}
		return dtos;
		return usuarios.stream()
		.map(this::mapUsuarioToDTO)
		.collect(Collectors.toList());
	}
	@Override
	public UsuarioDTO obtenerUsuario(String username) {
	    return usuarios.stream()
	        .filter(u -> u.getUsuario().equals(username))
	        .map(this::mapUsuarioToDTO)
	        .findFirst()
	        .orElseGet(() -> { // ejecuta el bloque solo si no se encontro je
	            JOptionPane.showMessageDialog(null, 
	                "Error al buscar el usuario: " + username, 
	                "Error", 
	                JOptionPane.ERROR_MESSAGE);
	            return null;
	        });
	}
	@Override
	public void eliminarUsuario(String username) {
		usuarios.removeIf(u -> u.getUsuario().equals(username));//busca en la lista y elimina con la condicion
			Usuario user = this.buscarUsuario(username);
			usuarios.remove(user);
	}
	public void activarUsuario(String usuario) throws StateChangeException {
		Usuario user = this.buscarUsuario(usuario);
		 if (user != null) {		     
					user.activar();				
		    } else {
		        System.out.println("Usuario no encontrado para desactivar");
		    }
		usuarios.stream()
		.filter(u->u.getUsuario().equals(usuario))
		.findFirst()
		.ifPresentOrElse(
				t -> {
					try {
						t.activar();
					} catch (StateChangeException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}, 
				()-> System.out.println("no se encontró el usuario para activar")
				);
		}
	@Override
	public void desactivarUsuario(String usuario) throws StateChangeException {
		usuarios.stream()
		.filter(u->u.getUsuario().equals(usuario))
		.findFirst()
		.ifPresentOrElse(
				t -> {
					try {
						t.desactivar();
					} catch (StateChangeException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}, 
				()-> System.out.println("no se encontró el usuario para desactivar")
				);
		}
//rolesssssssssssssssss
	@Override
	public List<RolDTO> obtenerRoles() {
		return roles.stream()
		.map(this::mapRolDTO)
		.collect(Collectors.toList());
	}
	@Override
	public List<RolDTO> obtenerRolesActivos() {
		return roles.stream()
		.filter(Rol::isActivo)
		.map(this::mapRolDTO)
		.collect(Collectors.toList());
	}
public List<RolDTO> obtenerRolesActivos() {
  List<RolDTO> dtos = new ArrayList<>();
		for (Rol r : this.roles) {
			if (r.isActivo())
				dtos.add(new RolDTO(r.getCodigo(), r.getNombre()));
		}
		return dtos; }
	@Override
	public void guardarRol(Integer codigo, String nombre, boolean estado) {
		Rol rol = new Rol(codigo, nombre);
		rol.setActivo(estado);
		this.roles.add(rol);
	}
	public RolDTO obtenerRolPorCodigo(Integer codigo) {
		return roles.stream()
		.filter(r-> r.getCodigo().equals(codigo))
		.findFirst() 
		.map(this::mapRolDTO) // o se puede usar  .map(s-> mapRolDTO(s))
		.orElse(null);
	}
		public void activarRol(Integer codigo) {
		    roles.stream()
		         .filter(rol -> rol.getCodigo().equals(codigo))
		         .findFirst()
		         .ifPresentOrElse(
			             Rol::activar,
			             () -> System.out.println("no se encontró el rol para activar")
			         );
		}	
	public void desactivarRol(Integer codigo) { //busco con el metodo buscarRol().
	 Rol x = this.buscarRol(codigo);
	 if(x !=null) { x.desactivar();}
	 else { System.out.println("no se encontro el rol para desactivar");}}
	public void desactivarRol(Integer codigo) {
	    roles.stream()
	         .filter(rol -> rol.getCodigo().equals(codigo))
	         .findFirst()
	         .ifPresentOrElse(
	             Rol::desactivar,
	             () -> System.out.println("no se encontró el rol para desactivar")
	         );
	}
	private Rol buscarRol(Integer codigo) {  cofigo sin stream
		for (Rol rol : roles) {
			if (rol.getCodigo().equals(codigo))
				return rol;
		}
		return null;
	}
	private Rol buscarRol(Integer codigo) { // codigo con stream 
		return roles.stream()
		.filter(r-> r.getCodigo().equals(codigo))
		.findFirst() 
		.orElse(null);
	}
	public RolDTO mapRolDTO(Rol rol) {
	  	  RolDTO dto = new RolDTO(rol.getCodigo(), rol.getNombre(), rol.isActivo());
	  	   return dto;
	     }
	    public UsuarioDTO mapUsuarioToDTO(Usuario u) {
	        return new UsuarioDTO(
	                u.getUsuario(),
	                u.getContrasena(),
	                u.getNombre(),
	                u.getEmail(),
	                u.getRol() != null ? u.getRol().getNombre() : null,
	                u.isActivo()
	        );
	    }
// voluntariossssssssssssssssssssssss
	
	
	    //MAPEAR VOLUNTARIOS-------------------------------------------
	    @Override
		public VoluntarioDTO obtenerVoluntario(int DNI) {
			return voluntarios.stream()
					.filter(v-> v.getDni()== DNI)
					.map(voluntarioMapper::entidadADto)
					.findFirst()
			        .orElseGet(() -> { // ejecuta el bloque solo si no se encontro je
			            JOptionPane.showMessageDialog(null, 
			                "Error al buscar el voluntario: " + DNI, 
			                "Error", 
			                JOptionPane.ERROR_MESSAGE);
			            return null;
			        });
		}
	    
		@Override
		public List<VoluntarioDTO> obtenerVoluntario() {
			return voluntarios.stream()
					.map(voluntarioMapper::entidadADto)
					.collect(Collectors.toList());
		}
		//-----------------------------------------------------------
		public void eliminarVoluntario(int dni) {
			 voluntarios.removeIf(v->v.getDni()== dni);
		}

		@Override
		public void updateVol(VoluntarioDTO vol) {
			eliminarVoluntario(vol.getDNI());
			Voluntario volun = voluntarioMapper.dtoAEntidad(vol);
			voluntarios.add(volun);
		}
		
		
		
// donantessssssssssssssssssssssss
		@Override
		public void eliminarDonante(int dni) {
		 donantes.removeIf(d->d.getDni()==dni);					
		}
		@Override
		public DonanteDTO obtenerDonante(int DNI) {
			return donantes.stream()
					.filter(d->d.getDni() == DNI)
					.map(donanteMapper::entidadADto)
					.findFirst()
			        .orElseGet(() -> { // ejecuta el bloque solo si no se encontro je
			            JOptionPane.showMessageDialog(null, 
			                "Error al buscar el donante: " + DNI, 
			                "Error", 
			                JOptionPane.ERROR_MESSAGE);
			            return null;
			        });
		}
		@Override
		public List<DonanteDTO> obtenerDonantes() {
			return donantes.stream()
					.map(donanteMapper::entidadADto)
					.collect(Collectors.toList());
		}
		
		@Override
		public void updateDonante(DonanteDTO vol) throws DataEmptyException {
		    eliminarDonante(vol.getDni());
		    Donante don = donanteMapper.dtoAEntidad(vol);  // Usar donanteMapper aquí
		    donantes.add(don);
		}

		
//donacionesssssssssssssssssssssssssssssssssssssss
		@Override
		public void eliminarDonacion(long id) {
			donaciones.removeIf(d->d.getId() == id);
		}
		@Override
		public void updateDonacion(DonacionDTO d) {
			eliminarDonacion(d.getId());
			Donacion de = donacionMapper.dtoAEntidad(d);
			donaciones.add(de);
		}

		
		@Override
		public List<DonacionDTO> obtenerDonaciones() {
			return donaciones.stream()
			.map(donacionMapper::entidadADto)
			.collect(Collectors.toList());
		}


		@Override
		public DonacionDTO obtenerDonacion(long id) {
			return donaciones.stream()
					.filter(d->d.getId()== id)
					.map(donacionMapper::entidadADto)
					.findFirst()
					.orElseGet(() -> { 
			            JOptionPane.showMessageDialog(null, 
			                "Error al buscar la donacion: " + id, 
			                "Error", 
			                JOptionPane.ERROR_MESSAGE);
			            return null;
			        });
		}
	////////////////////  pedido donacionnes
	

		@Override
		public void eliminarPedidoDeDonacion(int nroPedido) {
		    pedidosDeDonacion.removeIf(p -> p.getNroPedido() == nroPedido);
		}

		@Override
		public PedidoDonacionDTO obtenerPedidoDeDonacion(int nroPedido) {
		    return pedidosDeDonacion.stream()
		            .filter(p -> p.getNroPedido() == nroPedido)
		            .map(pedidoMapper::entidadADto)
		            .findFirst()
		            .orElseGet(() -> {
		                JOptionPane.showMessageDialog(null,
		                        "Error al buscar el pedido: " + nroPedido,
		                        "Error",
		                        JOptionPane.ERROR_MESSAGE);
		                return null;
		            });
		}

		

		@Override
		public void updatePedidoDeDonacion(PedidoDonacionDTO pedidoDTO) {
		    eliminarPedidoDeDonacion(pedidoDTO.getNroPedido());

		    Donante don = donantes.stream()
		            .filter(d -> d.getDni() == pedidoDTO.getdniDonante())
		            .findFirst()
		            .orElse(null);

		    PedidoDeDonacion nuevo = pedidoMapper.dtoAEntidad(pedidoDTO, don);;
		    pedidosDeDonacion.add(nuevo);
		}

		
		

		
// ORDENES DE RETIROOOOOO	O	O	O	O	O	O	O	O	O	O	O	O	O	O	
		@Override
		public void eliminaarOrdendDeRetiro(int nOrden) {
			ordenes.removeIf(r->r.getnOrden() == nOrden);
		}


		@Override
		public OrdenDeRetiroDTO obtenerOrden(int nOrden) {
			return ordenes.stream()
				.filter(o-> o.getnOrden()== nOrden)
				.map(ordenMapper::entidadADto)
				.findFirst()
				.orElseGet(() -> {
		                JOptionPane.showMessageDialog(null,
		                        "Error al buscar la orden de retiro: " + nOrden,
		                        "Error",
		                        JOptionPane.ERROR_MESSAGE);
		                return null;
		            });
		}
	
		@Override
		public List<OrdenDeRetiroDTO> obtenerOrdenes() {
			return ordenes.stream()
					.map(ordenMapper::entidadADto)
					.collect(Collectors.toList());
		}


	

		///// visitasssssssssssssssssssssssssssssssssssssssssss
		@Override
		public void eliminarVisita(long id) {
			visitas.removeIf(v->v.getId()== id);
		}
		@Override
		public VisitaDTO obtenerVisita(long id) {
			return visitas.stream()
				.map(visitaMapper::entidadADto)
				.findFirst()
				.orElseGet(() -> {
	                JOptionPane.showMessageDialog(null,
	                        "Error al buscar la Visita: " + id,
	                        "Error",
	                        JOptionPane.ERROR_MESSAGE);
	                return null;
	            });
		}
		@Override
		public List<VisitaDTO> obtenerVisitas() {
			return visitas.stream()
					.map(visitaMapper::entidadADto)
					.toList();
		}
				
		///////////////////// licencias de conducir
		
		

		@Override
		public void eliminarLicencia(int id) {
		    licencias.removeIf(l -> l.getId() == id);
		}

	
		public  LicenciaConducirDTO mapLicencia(LicenciaDeConducir donante) {
			return licenciaMapper.entidadADto(donante);
		}		
		public LicenciaDeConducir mapLicenciaDto(LicenciaConducirDTO dto) {
			return licenciaMapper.dtoAEntidad(dto);
		}


		

		// VEHÍCULOS 🚗🚙----------------------------------------------
		
		@Override
		public void eliminarVehiculo(String patente) {
		    vehiculos.removeIf(v -> v.getPatente().equalsIgnoreCase(patente));
		}

		@Override
		public VehiculoDTO obtenerVehiculo(String patente) {
		    return vehiculos.stream()
		            .filter(v -> v.getPatente().equalsIgnoreCase(patente))
		            .map(vehiculoMapper::entidadADto)
		            .findFirst()
		            .orElseGet(() -> {
		                JOptionPane.showMessageDialog(null,
		                        "Error al buscar el vehículo con patente: " + patente,
		                        "Error",
		                        JOptionPane.ERROR_MESSAGE);
		                return null;
		            });
		}

		@Override
		public List<VehiculoDTO> obtenerVehiculos() {
			return vehiculos.stream()
					.map(vehiculoMapper::entidadADto)
					.toList();
		}


		@Override
		public void updateVehiculo(VehiculoDTO vehiculo) {
			eliminarVehiculo(vehiculo.getPatente());
			Vehiculo vehi = vehiculoMapper.dtoAEntidad(vehiculo); 
			vehiculos.add(vehi);
			
		}
 /////////viviendaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa
		

		@Override
		public void eliminarVivienda(String calle, int numDir) {
		    viviendas.removeIf(v -> v.getCalle().equalsIgnoreCase(calle) && v.getNumero() == numDir);
		}

		@Override
		public ViviendaDTO obtenerVivienda(String calle, int numDir) {
		    return viviendas.stream()
		            .filter(v -> v.getCalle().equalsIgnoreCase(calle) && v.getNumDir() == numDir)
		            .findFirst()
		            .map(vivendaMapper::entidadADto)
		            .orElse(null); 
		}


		@Override
		public List<ViviendaDTO> obtenerViviendas() {
			    return viviendas.stream()            
			            .map(vivendaMapper::entidadADto)
			            .collect(Collectors.toList());	
		}


		@Override
		public void registrarVoluntario(VoluntarioDTO dto) {
			Voluntario vol = voluntarioMapper.dtoAEntidad(dto);
			voluntarios.add(vol);
			
		}


		@Override
		public void registrarDonante(DonanteDTO don) throws DataEmptyException {
			Donante  vol = donanteMapper.dtoAEntidad(don);
			donantes.add(vol);
		}
		@Override
		public void registrarPedidoDeDonacion(PedidoDonacionDTO dto) throws DataEmptyException {
			DonanteDTO don = obtenerDonante(dto.getdniDonante());
			Donante  vol = donanteMapper.dtoAEntidad(don);
			PedidoDeDonacion ped = pedidoMapper.dtoAEntidad(dto, vol);
			pedidosDeDonacion.add(ped);
			
			
		}


		@Override
		public void crearOrdenRetiro(OrdenDeRetiroDTO dto) throws DataEmptyException {
			VoluntarioDTO vol = obtenerVoluntario(dto.getDniVoluntario());
			Voluntario voluntario = voluntarioMapper.dtoAEntidad(vol);
			PedidoDonacionDTO ped = obtenerPedidoDeDonacion(dto.getnOrden());
			DonanteDTO don = obtenerDonante(ped.getdniDonante());
			Donante donante = donanteMapper.dtoAEntidad(don);
			PedidoDeDonacion pedido = pedidoMapper.dtoAEntidad(ped,donante);
			VehiculoDTO vehi = obtenerVehiculo(dto.getPatente());
			Optional<Vehiculo> vehiculoo = Optional.ofNullable(vehiculoMapper.dtoAEntidad(vehi));
			OrdenDeRetiro ordem = ordenMapper.dtoAEntidad(dto, voluntario, pedido, vehiculoo);
			ordenes.add(ordem);
			
			
		}
		

		@Override
		public void registrarVisita(VisitaDTO dto) {
			
			
		}


		@Override
		public void registrarLicencia(LicenciaConducirDTO dto) {
			LicenciaDeConducir vol = licenciaMapper.dtoAEntidad(dto);
			licencias.add(vol);
			
		}


		@Override
		public void registrarVehiculo(VehiculoDTO dto) {
			Vehiculo vehiculoo = vehiculoMapper.dtoAEntidad(dto);
			vehiculos.add(vehiculoo);
		}

		@Override
		public List<PedidoDonacionDTO> obtenerPedidosDeDonacion() {
		    return pedidosDeDonacion.stream()
		            .map(pedidoMapper::entidadADto)
		            .collect(Collectors.toList());
		}

		@Override
		public void updateOrden(OrdenDeRetiroDTO dto) throws DataEmptyException {
		    eliminaarOrdendDeRetiro(dto.getnOrden());
		    Voluntario voluntario = voluntarioMapper.dtoAEntidad(obtenerVoluntario(dto.getDniVoluntario()));
		    Donante donante = donanteMapper.dtoAEntidad(obtenerDonante(obtenerPedidoDeDonacion(dto.getnOrden()).getdniDonante()));
		    PedidoDeDonacion pedido = pedidoMapper.dtoAEntidad(obtenerPedidoDeDonacion(dto.getnOrden()), donante);
		    Optional<Vehiculo> vehiculo = Optional.ofNullable(vehiculoMapper.dtoAEntidad(obtenerVehiculo(dto.getPatente())));
		    OrdenDeRetiro orden = ordenMapper.dtoAEntidad(dto, voluntario, pedido, vehiculo);
		    ordenes.add(orden);
		}

		@Override
		public void updateVisita(VisitaDTO dto) {
		    eliminarVisita(dto.getId());
		    OrdenDeRetiro orden = ordenes.stream()
		            .filter(o -> o.getnOrden() == dto.getNroOrden())
		            .findFirst().orElse(null);
		    Visita visita = null;
			try {
				visita = visitaMapper.dtoAEntidad(dto, orden);
			} catch (DataEmptyException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		    visitas.add(visita);
		}

		@Override
		public LicenciaConducirDTO obtenerLicencia(int id) {
		    return licencias.stream()
		            .filter(l -> l.getId() == id)
		            .map(licenciaMapper::entidadADto)
		            .findFirst()
		            .orElse(null);
		}

		@Override
		public List<LicenciaConducirDTO> obtenerLicencias() {
		    return licencias.stream()
		            .map(licenciaMapper::entidadADto)
		            .collect(Collectors.toList());
		}

		@Override
		public void updateLicencia(LicenciaConducirDTO dto) {
		    LicenciaDeConducir licencia = licenciaMapper.dtoAEntidad(dto);
		    eliminarLicencia(licencia.getId());
		    eliminarLicencia(licencia.getId());
		    LicenciaDeConducir lic = licenciaMapper.dtoAEntidad(dto);
		    licencias.add(lic);
		}


		@Override
		public List<DonacionDTO> buscarDonaciones(int nroPedido) {
			return donaciones.stream()
					.filter(d->d.getNroPedido() == nroPedido)
					.map(donacionMapper::entidadADto)
					.collect(Collectors.toList());
		}


		@Override
		public List<VoluntarioDTO> VoluntariosConLicencias() {
		    return voluntarios.stream()
		        .filter(v -> licencias.stream()
		            .anyMatch(l -> l.getDniVoluntario() == v.getDni() && l.estaVigente()))
		        .map(voluntarioMapper::entidadADto)
		        .collect(Collectors.toList());
		}


		@Override
		public void cambiarEstado(String patente) {
			 vehiculos.stream()
		        .filter(v -> v.getPatente().equals(patente))
		        .forEach(Vehiculo::cambiarEstado);
		}


		@Override
		public List<OrdenDeRetiroDTO> obtenerOrdenesNoFinalizadas() {
			return ordenes.stream().filter(o->o.getEstado()==3).map(ordenMapper::entidadADto).collect(Collectors.toList());
		}


		@Override
		public List<PedidoDonacionDTO> obtenerPedidosDeDonacionNoAsignados()
				throws EntidadNoEncontradaException, SQLException {
			Set<Integer> pedidosAsignados = pedidosDeDonacion.stream()
					.map(PedidoDeDonacion::getNroPedido)
					.collect(Collectors.toSet());

			return pedidosDeDonacion.stream()
					.filter(pedido -> !pedidosAsignados.contains(pedido.getNroPedido()))
					.map(pedidoMapper::entidadADto)
					.collect(Collectors.toList());
		}


		@Override
		public Date FechaRealizacionOrden(int nroOrden) {
		    visitas.sort(null); 
		    Date fecha = visitas.stream()
		            .filter(v -> v.getOrden().getnOrden() == nroOrden) 
		            .map(Visita::getFechaDeVisita)
		            .findFirst() 
		            .orElse(null);		            
		    return fecha;
		}
		
		@Override
		public boolean cancelarPedido(int nroPedido) {

		    OrdenDeRetiro orden = ordenes.stream()
		            .filter(o -> o.getPedido().getNroPedido() == nroPedido)
		            .findFirst()
		            .orElse(null);
		    if (orden == null) {
		        return true;
		    }
		    if (orden.getEstado() != 0) {
		        return false;
		    }
		    return true;
		}


		@Override
		public int obtenerEstado(int nroOrden) {
			return ordenes.stream().filter(o->o.getnOrden()==nroOrden).map(OrdenDeRetiro::getEstado).findFirst().orElse(100); //si no que retorne otro
		}


		@Override
		public boolean tieneOrdenesActivas(String patente) {
		    return ordenes.stream()
		                  .filter(o -> o.getVehiculo() != null) // se asegura que haya vehículo
		                  .filter(o -> o.getVehiculo().getPatente().equalsIgnoreCase(patente))
		                  .anyMatch(o -> o.getEstado() != OrdenDeRetiro.COMPLETADO); // estado activo
		}


		@Override
		public List<VoluntarioDTO> obtenerVoluntarios() throws EntidadNoEncontradaException {
			// TODO Auto-generated method stub
			return null;
		}


		@Override
		public List<DonacionDTO> obtenerDonacionesPorPedido(int idPedido) throws DataEmptyException, SQLException {
			// TODO Auto-generated method stub
			return null;
		}


		@Override
		public void registrarRetiroParcial(long idDonacion, int cantidadRetirada)
				throws ValorInvalidoException, EntidadNoEncontradaException, SQLException {
			// TODO Auto-generated method stub
			
		}


		@Override
		public void marcarOrdenComoFinalizada(int nOrden) throws EntidadNoEncontradaException, ErrorUpdateException {
			// TODO Auto-generated method stub
			
		}


		@Override
		public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia)
				throws Exception {
			// TODO Auto-generated method stub
			
		}


		@Override
		public void registrarSalidaStock(int idArticulo, int cantidad, String destino) throws Exception {
			// TODO Auto-generated method stub
			
		}


		@Override
		public List<ArticuloDTO> obtenerInventario() throws Exception {
			// TODO Auto-generated method stub
			return null;
		}


		@Override
		public List<ArticuloDTO> obtenerInventarioPorCategoria(int idCategoria) throws Exception {
			// TODO Auto-generated method stub
			return null;
		}


		@Override
		public List<MovimientoStockDTO> obtenerHistorialMovimientos() throws Exception {
			// TODO Auto-generated method stub
			return null;
		}


		@Override
		public List<Object[]> obtenerPendientesClasificacion() {
			// TODO Auto-generated method stub
			return null;
		}


		@Override
		public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia,
				int idDonacionOrigen) throws Exception {
			// TODO Auto-generated method stub
			
		}


		@Override
		public List<Object[]> obtenerStockParaEntregas() {
			// TODO Auto-generated method stub
			return null;
		}


		@Override
		public void registrarBeneficiario(BeneficiarioDTO beneficiario)
				throws BeneficiarioException, ErrorInsertException, DataEmptyException, ValorInvalidoException {
			// TODO Auto-generated method stub
			
		}


		@Override
		public List<BeneficiarioDTO> obtenerBeneficiariosActivos() throws BeneficiarioException {
			// TODO Auto-generated method stub
			return null;
		}


		@Override
		public List<BeneficiarioDTO> obtenerTodosLosBeneficiarios() throws BeneficiarioException {
			// TODO Auto-generated method stub
			return null;
		}


		@Override
		public void modificarBeneficiario(BeneficiarioDTO beneficiario)
				throws BeneficiarioException, ErrorUpdateException, DataEmptyException, ValorInvalidoException {
			// TODO Auto-generated method stub
			
		}


		@Override
		public void activarBeneficiario(Integer id)
				throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
			// TODO Auto-generated method stub
			
		}


		@Override
		public void desactivarBeneficiario(Integer id)
				throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
			// TODO Auto-generated method stub
			
		}


		@Override
		public void eliminarBeneficiario(Integer id)
				throws BeneficiarioException, ErrorDeleteException, EntidadNoEncontradaException {
			// TODO Auto-generated method stub
			
		}


		@Override
		public void crearOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
			// TODO Auto-generated method stub
			
		}


		@Override
		public void eliminarOrdenEntrega(int idOrden) throws Exception {
			// TODO Auto-generated method stub
			
		}


		@Override
		public OrdenEntregaDTO obtenerOrdenEntrega(int idOrden) throws Exception {
			// TODO Auto-generated method stub
			return null;
		}


		@Override
		public List<OrdenEntregaDTO> obtenerTodasLasOrdenesEntrega() throws Exception {
			// TODO Auto-generated method stub
			return null;
		}


		@Override
		public void actualizarOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
			// TODO Auto-generated method stub
			
		}


		@Override
		public List<OrdenEntregaDTO> obtenerOrdenesEntregaPendientes() throws Exception {
			// TODO Auto-generated method stub
			return null;
		}


		@Override
		public Date obtenerFechaRealizacionEntrega(int idOrden) throws Exception {
			// TODO Auto-generated method stub
			return null;
		}


		@Override
		public int obtenerEstadoEntrega(int idOrden) throws Exception {
			// TODO Auto-generated method stub
			return 0;
		}


		@Override
		public void marcarOrdenEntregaComoFinalizada(int idOrden) throws Exception {
			// TODO Auto-generated method stub
			
		}







		

	*/

	@Override
	public void registrarVisitaEntrega(VisitaEntregaDTO visitaDTO) throws Exception {
		// TODO Auto-generated method stub
		
	}	
} 

	

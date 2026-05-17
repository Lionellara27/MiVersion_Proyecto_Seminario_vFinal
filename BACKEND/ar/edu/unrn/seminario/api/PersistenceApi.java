package ar.edu.unrn.seminario.api;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import ar.edu.unrn.seminario.accesos.ArticuloDAOJDBC;
import ar.edu.unrn.seminario.accesos.ArticuloDao;
import ar.edu.unrn.seminario.accesos.BeneficiarioDAOJDBC;
import ar.edu.unrn.seminario.accesos.BeneficiarioDao;
import ar.edu.unrn.seminario.accesos.DonacionDAOJDBC;
import ar.edu.unrn.seminario.accesos.DonacionDao;
import ar.edu.unrn.seminario.accesos.DonanteDAOJDBC;
import ar.edu.unrn.seminario.accesos.DonanteDao;
import ar.edu.unrn.seminario.accesos.LicenciaConducirDAOJDBC;
import ar.edu.unrn.seminario.accesos.LicenciaConducirDao;
import ar.edu.unrn.seminario.accesos.MovimientoStockDAOJDBC;
import ar.edu.unrn.seminario.accesos.MovimientoStockDao;
import ar.edu.unrn.seminario.accesos.OrdenRetiroDAOJDBC;
import ar.edu.unrn.seminario.accesos.OrdenRetiroDao;
import ar.edu.unrn.seminario.accesos.PedidoDonacionDAOJDBC;
import ar.edu.unrn.seminario.accesos.PedidoDonacionDao;
import ar.edu.unrn.seminario.accesos.RolDAOJDBC;
import ar.edu.unrn.seminario.accesos.RolDao;
import ar.edu.unrn.seminario.accesos.UsuarioDAOJDBC;
import ar.edu.unrn.seminario.accesos.UsuarioDao;
import ar.edu.unrn.seminario.accesos.VehiculoDAOJDBC;
import ar.edu.unrn.seminario.accesos.VehiculoDao;
import ar.edu.unrn.seminario.accesos.VisitaDAOJDBC;
import ar.edu.unrn.seminario.accesos.VisitaDao;
import ar.edu.unrn.seminario.accesos.VisitaEntregaDao;
import ar.edu.unrn.seminario.accesos.VisitaEntregaDaoJDBC;
import ar.edu.unrn.seminario.accesos.ViviendaDAOJDBC;
import ar.edu.unrn.seminario.accesos.ViviendaDao;
import ar.edu.unrn.seminario.accesos.VoluntarioDAOJDBC;
import ar.edu.unrn.seminario.accesos.VoluntarioDao;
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
import ar.edu.unrn.seminario.exception.ErrorDeConexionException;
import ar.edu.unrn.seminario.exception.ErrorDeleteException;
import ar.edu.unrn.seminario.exception.ErrorInsertException;
import ar.edu.unrn.seminario.exception.ErrorUpdateException;
import ar.edu.unrn.seminario.exception.PedidoInvalidoException;
import ar.edu.unrn.seminario.exception.StateChangeException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;
import ar.edu.unrn.seminario.mapper.ArticuloMapper;
import ar.edu.unrn.seminario.mapper.BeneficiarioMapper;
import ar.edu.unrn.seminario.mapper.DonacionMapper;
import ar.edu.unrn.seminario.mapper.DonanteMapper;
import ar.edu.unrn.seminario.mapper.LicenciaConducirMapper;
import ar.edu.unrn.seminario.mapper.MovimientoStockMapper;
import ar.edu.unrn.seminario.mapper.OrdenRetiroMapper;
import ar.edu.unrn.seminario.mapper.PedidoDonacionMapper;
import ar.edu.unrn.seminario.mapper.VehiculoMapper;
import ar.edu.unrn.seminario.mapper.VisitaMapper;
import ar.edu.unrn.seminario.mapper.ViviendaMapper;
import ar.edu.unrn.seminario.mapper.VoluntarioMapper;
import ar.edu.unrn.seminario.modelo.Articulo;
import ar.edu.unrn.seminario.modelo.Beneficiario;
import ar.edu.unrn.seminario.modelo.Donacion;
import ar.edu.unrn.seminario.modelo.Donante;
import ar.edu.unrn.seminario.modelo.LicenciaDeConducir;
import ar.edu.unrn.seminario.modelo.OrdenDeRetiro;
import ar.edu.unrn.seminario.modelo.OrdenEntrega;
import ar.edu.unrn.seminario.modelo.PedidoDeDonacion;
import ar.edu.unrn.seminario.modelo.Rol;
import ar.edu.unrn.seminario.modelo.Usuario;
import ar.edu.unrn.seminario.modelo.Vehiculo;
import ar.edu.unrn.seminario.modelo.Visita;
import ar.edu.unrn.seminario.modelo.VisitaEntrega;
import ar.edu.unrn.seminario.modelo.Vivienda;
import ar.edu.unrn.seminario.modelo.Voluntario;

import ar.edu.unrn.seminario.accesos.OrdenEntregaDao;
import ar.edu.unrn.seminario.accesos.OrdenEntregaDaoJDBC;
import ar.edu.unrn.seminario.dto.OrdenEntregaDTO;
import ar.edu.unrn.seminario.modelo.OrdenEntrega;

public class PersistenceApi implements IApi {

    private RolDao rolDao = new RolDAOJDBC();
    private UsuarioDao usuarioDao = new UsuarioDAOJDBC();
    private VoluntarioDao volDao = new VoluntarioDAOJDBC();
    private DonanteDao donantedao = new DonanteDAOJDBC();
    private DonacionDao donaciondao = new DonacionDAOJDBC();
    private OrdenRetiroDao ordendao = new OrdenRetiroDAOJDBC();
    private VisitaDao visitadao = new VisitaDAOJDBC();
    private LicenciaConducirDao licenciaDao = new LicenciaConducirDAOJDBC();
    private PedidoDonacionDao pedidoDao = new PedidoDonacionDAOJDBC();
    private VehiculoDao vehiculodao = new VehiculoDAOJDBC();
    private ViviendaDao viviendadao = new ViviendaDAOJDBC();
    //nuevos daos
    private DonacionDao donacionDao = new DonacionDAOJDBC();
    private ArticuloDao articuloDao = new ArticuloDAOJDBC();
    private MovimientoStockDao movimientoDao = new MovimientoStockDAOJDBC();
    private BeneficiarioDao beneficiarioDao = new BeneficiarioDAOJDBC();
    
    //vieviendaaaaa
    private ViviendaDao viviendaDao = new ViviendaDAOJDBC();

   //Instancias de Mappers---
    private final DonanteMapper donanteMapper = new DonanteMapper();
    private final VoluntarioMapper voluntarioMapper = new VoluntarioMapper();
	private final VisitaMapper visitaMapper = new VisitaMapper();
	private final OrdenRetiroMapper ordenRetiroMapper = new OrdenRetiroMapper();
    private final LicenciaConducirMapper licenciaMapper = new LicenciaConducirMapper();
    private final VehiculoMapper vehiculoMapper = new VehiculoMapper();
    private final ViviendaMapper viviendaMapper = new ViviendaMapper();
    private final DonacionMapper donacionMapper = new DonacionMapper();
    private final PedidoDonacionMapper pedidoMapper = new PedidoDonacionMapper();
    private static boolean contadoresInicializados = false;
    //NUEVOS MAPPERS
    private ArticuloMapper articuloMapper = new ArticuloMapper();
    private MovimientoStockMapper movimientoMapper = new MovimientoStockMapper();
    private BeneficiarioMapper beneficiarioMapper = new BeneficiarioMapper();
    
    private OrdenEntregaDaoJDBC ordenEntregaDao;
    private VisitaEntregaDao visitaEntregaDao;
 // --- CONSTRUCTOR ---
 // --- CONSTRUCTOR ---
    public PersistenceApi() {
        //  Inicializamos los DAOs básicos (Beneficiario, Voluntario, Vehículo ya deben estar arriba)
        
        // Inicializamos el DAO de Orden Entrega 
        this.ordenEntregaDao = new OrdenEntregaDaoJDBC(beneficiarioDao, volDao, vehiculodao);

        // Necesitamos pasarle el DAO de Ordenes, el de Beneficiarios y el de Voluntarios
        this.visitaEntregaDao = new VisitaEntregaDaoJDBC(ordenEntregaDao, beneficiarioDao, volDao);
    }
 
    
    public void registrarUsuario(String username, String password, String email, String nombre, Integer codigoRol, boolean activo)
            throws DataEmptyException, SQLException {
        Rol rol = rolDao.find(codigoRol);       
        Usuario usuario = new Usuario(username, password, nombre, email, rol, activo);
        usuarioDao.create(usuario);
    }
    @Override
    public List<UsuarioDTO> obtenerUsuarios() throws DataEmptyException, SQLException {
        List<Usuario> usuarios = usuarioDao.findAll();
        List<UsuarioDTO> dtos = new ArrayList<>();
        for (Usuario u : usuarios) {
            dtos.add(mapUsuarioToDTO(u));
        }
        return dtos;
    }

    @Override
    public void eliminarUsuario(String username) throws StateChangeException {
        try {
            usuarioDao.remove(username);
        } catch (Exception e) {
            throw new StateChangeException("Error al eliminar el usuario: " + username);
        }
    }
    @Override
    public void activarUsuario(String username) throws DataEmptyException, StateChangeException, SQLException {
            Usuario opt = usuarioDao.find(username);
            opt.activar(); 
            updateUser(opt);
            
    }
   @Override
    public void desactivarUsuario(String username) throws StateChangeException, DataEmptyException, SQLException {    
           Usuario opt = usuarioDao.find(username);
           opt.desactivar(); 
           updateUser(opt);
    }
    @Override
    public List<RolDTO> obtenerRoles() throws DataEmptyException {
        List<Rol> roles = rolDao.findAll();
        if (roles == null || roles.isEmpty()) {
            throw new DataEmptyException("No hay roles registrados.");
        }

        List<RolDTO> rolesDTO = new ArrayList<>();
        for (Rol rol : roles) {
            rolesDTO.add(new RolDTO(rol.getCodigo(), rol.getNombre(), rol.isActivo()));
        }
        return rolesDTO;
    }

    @Override
    public List<RolDTO> obtenerRolesActivos() throws DataEmptyException {
        List<Rol> roles = rolDao.findAll();
        List<RolDTO> rolesDTO = new ArrayList<>();

        if (roles != null) {
            for (Rol rol : roles) {
                if (rol.isActivo()) {
                    rolesDTO.add(new RolDTO(rol.getCodigo(), rol.getNombre(), rol.isActivo()));
                }
            }
        }

        if (rolesDTO.isEmpty()) {
            throw new DataEmptyException("No hay roles activos.");
        }

        return rolesDTO;
    }

    @Override
    public void guardarRol(Integer codigo, String nombre, boolean estado) throws StateChangeException {
        try {
            Rol rol = new Rol(codigo, nombre);
            if (estado) {
                rol.activar();
            } else {
                rol.desactivar();
            }
            rolDao.create(rol);
        } catch (Exception e) {
            throw new StateChangeException("Error al guardar el rol con código: " + codigo);
        }
    }

    @Override
    public RolDTO obtenerRolPorCodigo(Integer codigo) {
    	Rol rol = rolDao.find(codigo);
    	RolDTO dto = mapRol(rol);
        return dto;
      
    }

    @Override
    public void activarRol(Integer codigo) throws StateChangeException {
        try {
            Rol rol = rolDao.find(codigo);
            if (rol == null) {
                throw new StateChangeException("No existe el rol con código: " + codigo);
            }
            rol.activar();
            rolDao.update(rol);
        } catch (Exception e) {
            throw new StateChangeException("No se pudo activar el rol: " + codigo);
        }
    }

    @Override
    public void desactivarRol(Integer codigo) throws StateChangeException {
        try {
            Rol rol = rolDao.find(codigo);
            if (rol == null) {
                throw new StateChangeException("No existe el rol con código: " + codigo);
            }
            rol.desactivar();
            rolDao.update(rol);
        } catch (Exception e) {
            throw new StateChangeException("No se pudo desactivar el rol: " + codigo);
        }
    }
    public RolDTO mapRol(Rol rol) {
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
	
    @Override
    public UsuarioDTO obtenerUsuario(String username) throws DataEmptyException, SQLException {		
      Usuario opt = usuarioDao.find(username);
      UsuarioDTO usu = mapUsuarioToDTO(opt);
      return usu;
    }
	public void updateUser(Usuario usuario) throws DataEmptyException, SQLException {
		usuarioDao.update(usuario);
	}

	//MAPEO VOLUNTARIOS-------------------------------------
	@Override
	//AVISO que esto puede fallar 
	public void registrarVoluntario(VoluntarioDTO dto) throws ErrorInsertException { 
	    
	    try {
	        Voluntario vol = voluntarioMapper.dtoAEntidad(dto);
	        volDao.create(vol); 
	        
	    } catch (Exception e) { 

	        throw new ErrorInsertException("No se pudo registrar el voluntario. Intente nuevamente.", e);
	    }
	}
	/*@Override
	public void eliminarVoluntario(int dni) {
		volDao.remove(dni);
	}*/
	 @Override
	 public void eliminarVoluntario(int dni) {

	     Optional<LicenciaDeConducir> licenciaOpt = licenciaDao.findByDniVoluntario(dni); // ver si voluntario tiene lic

	     if (licenciaOpt.isPresent()) {
	         LicenciaDeConducir lic = licenciaOpt.get(); 
	         licenciaDao.remove(lic.getId()); //SI tiene borrarla
	     }
	     try {
	     volDao.remove(dni);
	     } catch(Exception e) {
	    	 throw new ErrorDeleteException("No se pudo eliminar el voluntario", e);
	     }
	     
	     }

	@Override
	public void updateVol(VoluntarioDTO dto) throws ErrorUpdateException {
		try {
			Voluntario voluntario = voluntarioMapper.dtoAEntidad(dto);
			volDao.update(voluntario); //ejecuto actualizacion
		}catch (Exception e) {
			//si hay un error lo atrapo y lanzo el mio, le paso msj y causa e
			throw new ErrorUpdateException ("No se pudo actualizar el voluntario", e);
			}
		}
	
	@Override
	public VoluntarioDTO obtenerVoluntario(int DNI) {
		try {
			return voluntarioMapper.entidadADto(volDao.find(DNI));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	/*@Override
	 * 	public List<VoluntarioDTO> obtenerVoluntario() {
		return volDao.findAll().stream()
				.map(voluntarioMapper :: entidadADto)
				.collect(Collectors.toList());
	}*/
	@Override
	public List<VoluntarioDTO> obtenerVoluntarios() throws EntidadNoEncontradaException {
	    try {
	        List<Voluntario> voluntarios = volDao.findAll(); // Línea 310 que fallaba

	        if (voluntarios == null || voluntarios.isEmpty()) {
	            throw new EntidadNoEncontradaException("No hay voluntarios registrados.");
	        }

	        return voluntarios.stream()
	                .map(voluntarioMapper::entidadADto)
	                .collect(Collectors.toList());

	    } catch (SQLException e) {
	        // Atrapás el error de SQL y lo mandás al front como ErrorDeConexion
	        throw new ErrorDeConexionException("Error de base de datos", e);
	    }
	}
	//------------------------------------------------------
	
	//MAPEO DONANTE-------------------------------------------
	@Override
	public void eliminarDonante(int dni) throws SQLException {
		donantedao.remove(dni);
	}

	@Override
	public void updateDonante(DonanteDTO don) throws SQLException, DataEmptyException {
		Donante donante = donanteMapper.dtoAEntidad(don);
		donantedao.update(donante);
		
	}
	@Override
	public void registrarDonante(DonanteDTO dto) throws ValorInvalidoException, ErrorInsertException {
	    try {
	        Donante donante = donanteMapper.dtoAEntidad(dto);
	        Vivienda vivienda = donante.getVivienda();

	        // Usamos la variable 'viviendaDao
	        //Buscamos si la vivienda ya existe
	        Optional<Vivienda> viviendaExistente = viviendaDao.find(vivienda.getCalle(), vivienda.getNumero());

	        //Si la cajita está vacía , significa que NO existe la CREAMOS
	        if (viviendaExistente.isEmpty()) {
	            viviendaDao.create(vivienda); // 
	        }
	        
	        // Ahora que estamos seguros de que la vivienda existe, guardamos el donante
	        donantedao.create(donante);

	    } catch (SQLException e) {
	        if (e.getMessage().contains("Duplicate entry")) {
	             throw new ValorInvalidoException("Ya existe un donante con ese DNI.");
	        }
	        throw new ErrorInsertException("Error al registrar el donante.", e);
	    }
	}
	
	@Override
	public DonanteDTO obtenerDonante(int DNI) { // Sin el throws SQLException en la firma
	    try {
	        Donante donante = donantedao.find(DNI);
	        
	        if (donante == null) {
	            throw new EntidadNoEncontradaException("El donante con DNI " + DNI + " no existe.");
	        }
	        
	        return donanteMapper.entidadADto(donante);
	        
	    } catch (SQLException e) {
	        // Atrapás la chequeada y lanzás la tuya (Runtime) que no necesita estar en la firma
	        throw new ErrorDeConexionException("Error al buscar el donante en la base de datos", e);
	    }
	}
	@Override
	

	public List<DonanteDTO> obtenerDonantes() throws SQLException {
		return donantedao.findAll().stream()
				.map(donanteMapper:: entidadADto)
				.collect(Collectors.toList());
	}

	
// MAPEO DONACIONES-------------------------------------------------
    
    @Override
    public void eliminarDonacion(long id) { // <--- ¡Sin throws SQLException!
        try {
            donaciondao.remove(id);
        } catch (SQLException e) {
            throw new ErrorDeleteException("No se pudo eliminar la donación con ID " + id, e);
        }
    }

    @Override
    public List<DonacionDTO> obtenerDonaciones() { // <--- ¡Sin throws SQLException!
        try {
            return donaciondao.findAll().stream()
                .map(donacionMapper::entidadADto)
                .collect(Collectors.toList());
        } catch (SQLException e) {
            throw new ErrorDeConexionException("Error al obtener la lista de donaciones.", e);
        }
    }

    @Override
    public DonacionDTO obtenerDonacion(long id) { // <--- ¡Sin throws SQLException!
        try {
            var donacion = donaciondao.find(id);
            
            if (donacion == null) {
                throw new EntidadNoEncontradaException("La donación con ID " + id + " no existe.");
            }
            
            return donacionMapper.entidadADto(donacion);
            
        } catch (SQLException e) {
            throw new ErrorDeConexionException("Error al buscar la donación.", e);
        }
    }

    @Override
    public void updateDonacion(DonacionDTO dto) throws ValorInvalidoException { // <--- Mantenemos ValorInvalido, quitamos SQL
        try {
            Donacion donacion = donacionMapper.dtoAEntidad(dto);
            donaciondao.update(donacion);
        } catch (SQLException e) {
            throw new ErrorUpdateException("Error al actualizar la donación.", e);
        }
    }
    
    //---> NUEVOS METODOS PARA RETIRO PARCIAl
    @Override
    public List<DonacionDTO> obtenerDonacionesPorPedido(int idPedido) throws DataEmptyException, SQLException {
        //Buscamos en la base de datos las donaciones de ese pedido
        List<Donacion> donaciones = donaciondao.findAllByPedidoId(idPedido);
        
        List<DonacionDTO> dtos = new ArrayList<>();
        
        //Las convertimos a DTO para que la ventana las entienda
        for (Donacion d : donaciones) {
            dtos.add(donacionMapper.entidadADto(d));
        }
        return dtos;
    }

    @Override
    public void registrarRetiroParcial(long idDonacion, int cantidadRetirada) 
            throws ValorInvalidoException, EntidadNoEncontradaException, SQLException {
        
        //Recuperamos la donación real
        Donacion donacion = donaciondao.find(idDonacion);
        
        if (donacion == null) {
            throw new EntidadNoEncontradaException("La donación con ID " + idDonacion + " no existe.");
        }

 
        // este método tira ValorInvalidoException si querés sacar más de lo que hay
        donacion.retirarStock(cantidadRetirada);

        //Guardamos el nuevo saldo en la base de datos
        donaciondao.update(donacion);
    }
	//--------------------------------------------------------------------
	
	//PEDIDO DE DONACION MAPPER-------------------------------------------
	//para inicializar contadores con los id de la base de datos
	//ya que no usamos autoincrementales en la base de datos para que funcione la memory
	private void inicializarContadoresSiEsNecesario() throws SQLException {
        if (!contadoresInicializados) {
            int ultimoIdPedido = pedidoDao.obtenerUltimoNumeroDePedido();
            PedidoDeDonacion.inicializarContador(ultimoIdPedido);

           // long maxIdDonacion = donaciondao.obtenerUltimoIdDonacion();
            //Donacion.inicializarContador(maxIdDonacion);

            contadoresInicializados = true;
        }
    }
	@Override
	public void registrarPedidoDeDonacion(PedidoDonacionDTO dto) throws PedidoInvalidoException{
        try {
        	inicializarContadoresSiEsNecesario();
        }catch(SQLException e) {
        	throw new PedidoInvalidoException("Error al inicializar contadores: " + e.getMessage());
        }
        //validaciones de datos
        if(dto == null) {
        	throw new PedidoInvalidoException("El pedido no puede ser nulo");
        }
        Donante donante;
        try {
        	donante = donantedao.find(dto.getdniDonante());
        }catch(SQLException e) {
        	throw new PedidoInvalidoException("Error buscando el donante: " + e.getMessage());
        }
        
        if(donante == null) {
        	throw new PedidoInvalidoException("No existe el donante con DNI: " + dto.getdniDonante());
        }
        //mapeo(lanza mapper exception si falla)
        PedidoDeDonacion pedido = pedidoMapper.dtoAEntidad(dto, donante);
        try {
        	pedidoDao.create(pedido);
        }catch(SQLException e) {
        	throw new PedidoInvalidoException("Error al guardar el pedido: " + e.getMessage());
        }
	}

	@Override
	public void eliminarPedidoDeDonacion(int nroPedido) throws PedidoInvalidoException {
	    try {
	        pedidoDao.remove(nroPedido);
	    } catch (SQLException e) {
	        //traduzco sqlExcept a propias
	        throw new PedidoInvalidoException("Error al eliminar el pedido: ", e);
	    } catch (RuntimeException e) {
	        // atrapar las Runtime que devuelve el DAO
	        throw new PedidoInvalidoException("Error reconstruyendo datos del pedido al eliminar: ", e);
	    }
	}
	@Override
    public PedidoDonacionDTO obtenerPedidoDeDonacion(int nroPedido) throws EntidadNoEncontradaException { // <--- Sin throws SQLException
        try {
            var pedido = pedidoDao.find(nroPedido);
            
            // Verificamos si existe antes de mapear
            if (pedido == null) {
                throw new EntidadNoEncontradaException("El pedido número " + nroPedido + " no existe.");
            }
            
            return pedidoMapper.entidadADto(pedido);
            
        } catch (SQLException e) {
            throw new ErrorDeConexionException("Error al buscar el pedido.", e);
        }
    }

    @Override
    public List<PedidoDonacionDTO> obtenerPedidosDeDonacion() { // <--- Sin throws SQLException
        try {
            return pedidoDao.findAll().stream()
                    .map(pedidoMapper::entidadADto)
                    .collect(Collectors.toList());
        } catch (SQLException e) {
            throw new ErrorDeConexionException("Error al listar los pedidos de donación.", e);
        }
    }

    @Override
    public void updatePedidoDeDonacion(PedidoDonacionDTO pedidoDTO) { // <--- Sin throws SQLException
        try {
            // Buscamos el donante
            Donante donante = donantedao.find(pedidoDTO.getdniDonante());
            
            if (donante == null) {
                // Usamos una excepción propia en vez de RuntimeException genérica
                throw new EntidadNoEncontradaException("No se encontró el donante con DNI " + pedidoDTO.getdniDonante());
            }

            // Convertir y actualizar
            PedidoDeDonacion pedido = pedidoMapper.dtoAEntidad(pedidoDTO, donante);
            pedidoDao.update(pedido);
            
        } catch (SQLException e) {
            throw new ErrorUpdateException("Error al actualizar el pedido de donación.", e);
        } catch (Exception e) {
             // Capturamos cualquier otro error (como mapper o validación)
            throw new ErrorUpdateException("No se pudo actualizar el pedido: " + e.getMessage(), e);
        }
    }
	//------------------------------------------------------------------------
	
	// ORDEN DE RETIRO MAPEO--------------------------------------------------

    @Override
    public void crearOrdenRetiro(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException, ErrorInsertException {
        try {
            //Validaciones previas
            Voluntario voluntario = volDao.find(dto.getDniVoluntario());
            if (voluntario == null) {
                throw new EntidadNoEncontradaException("No se encontró el voluntario con DNI: " + dto.getDniVoluntario());
            }

            PedidoDeDonacion pedidoDonacion = pedidoDao.find(dto.getPedidoId());
            if (pedidoDonacion == null) {
                throw new EntidadNoEncontradaException("No se encontró el pedido con ID: " + dto.getPedidoId());
            }

            Optional<Vehiculo> vehiculo = vehiculodao.find(dto.getPatente());

            // Mapeo y Guardado
            OrdenDeRetiro entidad = ordenRetiroMapper.dtoAEntidad(dto, voluntario, pedidoDonacion, vehiculo);
            ordendao.create(entidad);

        } catch (SQLException e) {
            throw new ErrorInsertException("Error técnico al crear la orden de retiro.", e);
        }
    }

    @Override
    public void eliminaarOrdendDeRetiro(int nOrden) { 
        
        try {
            ordendao.remove(nOrden);
        } catch (SQLException e) {
            throw new ErrorDeleteException("No se pudo eliminar la orden de retiro #" + nOrden, e);
        }
    }

    @Override
    public OrdenDeRetiroDTO obtenerOrden(int nOrden) throws EntidadNoEncontradaException {
        try {
            OrdenDeRetiro orden = ordendao.find(nOrden);
            
            // Validación si devuelve null
            if (orden == null) {
                throw new EntidadNoEncontradaException("La orden de retiro #" + nOrden + " no existe.");
            }
            
            return ordenRetiroMapper.entidadADto(orden);
            
        } catch (SQLException e) {
            throw new ErrorDeConexionException("Error al buscar la orden.", e);
        }
    }

    @Override
    public List<OrdenDeRetiroDTO> obtenerOrdenes() throws DataEmptyException {
        try {
            List<OrdenDeRetiro> lista = ordendao.findAll();
            
            if (lista.isEmpty()) {
                throw new DataEmptyException("No hay órdenes de retiro registradas.");
            }

            return lista.stream()
                .map(ordenRetiroMapper::entidadADto)
                .collect(Collectors.toList());
                
        } catch (SQLException e) {
            throw new ErrorDeConexionException("Error al listar las órdenes.", e);
        }
    }

    @Override
    public void updateOrden(OrdenDeRetiroDTO dto) throws EntidadNoEncontradaException, ErrorUpdateException {
        try {
            // Validaciones igual que en crear
            Voluntario voluntario = volDao.find(dto.getDniVoluntario());
            if (voluntario == null) throw new EntidadNoEncontradaException("Voluntario no encontrado.");

            PedidoDeDonacion pedidoDonacion = pedidoDao.find(dto.getPedidoId());
            if (pedidoDonacion == null) throw new EntidadNoEncontradaException("Pedido no encontrado.");

            Optional<Vehiculo> vehiculo = vehiculodao.find(dto.getPatente());

            OrdenDeRetiro orden = ordenRetiroMapper.dtoAEntidad(dto, voluntario, pedidoDonacion, vehiculo);
            ordendao.update(orden);
            
        } catch (SQLException e) {
            throw new ErrorUpdateException("Error al actualizar la orden de retiro.", e);
        }
    }
    //nuevo
    @Override
    public void marcarOrdenComoFinalizada(int nOrden) throws EntidadNoEncontradaException, ErrorUpdateException {
        try {
            // Llamamos al DAO que creamos recién
            ordendao.marcarComoFinalizada(nOrden);
        } catch (SQLException e) {
            
            throw new ErrorUpdateException("Error técnico al intentar finalizar la orden de retiro.", e);
        }
    }
	//------------------------------------------------------------------------
	
 // VISITA MAPEO ----------------------------------------------------------

    @Override
    public void registrarVisita(VisitaDTO dto) throws DataEmptyException {
        try {
            //  Validar Orden
            OrdenDeRetiro ordenRet = ordendao.find(dto.getNroOrden());
            if (ordenRet == null) {
                throw new DataEmptyException("No se encontró la Orden de Retiro #" + dto.getNroOrden());
            }

            // Guardar
            Visita visita = visitaMapper.dtoAEntidad(dto, ordenRet);
            visitadao.create(visita);

        } catch (DataEmptyException e) {
            throw e; // Reenviamos la nuestra
        } catch (Exception e) { 
            // Atrapamos Exception general porque el DAO no lanza SQLException
            throw new RuntimeException("Error técnico al registrar la visita.", e);
        }
    }

    @Override
    public void eliminarVisita(long id) {
        try {
            visitadao.remove(id);
        } catch (Exception e) { 
            // ¡AQUÍ ESTABA EL ERROR! Cambiamos SQLException por Exception
            throw new ErrorDeleteException("No se pudo eliminar la visita.", e);
        }
    }

    @Override
    public VisitaDTO obtenerVisita(long id) throws DataEmptyException {
        try {
            Visita visita = visitadao.find(id);
            if (visita == null) {
                throw new DataEmptyException("La visita con ID " + id + " no existe.");
            }
            return visitaMapper.entidadADto(visita);
        } catch (DataEmptyException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error al buscar la visita.", e);
        }
    }

    @Override
    public List<VisitaDTO> obtenerVisitas() throws DataEmptyException {
        try {
            List<Visita> lista = visitadao.findAll();
            if (lista.isEmpty()) {
                throw new DataEmptyException("No hay visitas registradas.");
            }
            return lista.stream()
                    .map(visitaMapper::entidadADto)
                    .collect(Collectors.toList());
        } catch (DataEmptyException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error al listar las visitas.", e);
        }
    }

    @Override
    public void updateVisita(VisitaDTO dto) throws DataEmptyException {
        try {
            OrdenDeRetiro orden = ordendao.find(dto.getNroOrden());
            if (orden == null) {
                throw new DataEmptyException("No existe la Orden de Retiro para actualizar esta visita.");
            }
            Visita visita = visitaMapper.dtoAEntidad(dto, orden);
            visitadao.update(visita);
        } catch (DataEmptyException e) {
            throw e;
        } catch (Exception e) { 
            // Usamos Exception para cubrir cualquier error del DAO
            throw new ErrorUpdateException("Error al actualizar la visita.", e);
        }
    }
	
	//LICENCIA DE CONDUCIR MAPPEO---------------------------------------------
    
    /*sin catches
	@Override
	public void registrarLicencia(LicenciaConducirDTO dto) throws SQLException {
	    LicenciaDeConducir licencia = licenciaMapper.dtoAEntidad(dto);
	    licenciaDao.create(licencia);
	}

	@Override
	public void eliminarLicencia(int id) {
	    licenciaDao.remove(id);
	}

	@Override
	public LicenciaConducirDTO obtenerLicencia(int id) {
		return licenciaDao.find(id)
				.map(licenciaMapper :: entidadADto)
				.orElse(null);
	    }

	@Override
	public List<LicenciaConducirDTO> obtenerLicencias() {
		return licenciaDao.findAll().stream()
				.map(licenciaMapper :: entidadADto)
				.collect(Collectors.toList());
	}

	@Override
	public void updateLicencia(LicenciaConducirDTO dto) {
		LicenciaDeConducir licencia = licenciaMapper.dtoAEntidad(dto);
	    licenciaDao.update(licencia);
	}*/
 // LICENCIA DE CONDUCIR MAPPEO(con exeptions) ---------------------------------------------

    @Override
    public void registrarLicencia(LicenciaConducirDTO dto) {
        try {
            // Si funciona joya, esto pasa directo.
            // Si falla algo raro, el catch te salva.
            LicenciaDeConducir licencia = licenciaMapper.dtoAEntidad(dto);
            licenciaDao.create(licencia);
        } catch (Exception e) {
            throw new RuntimeException("Error al registrar la licencia.", e);
        }
    }

    @Override
    public void eliminarLicencia(int id) {
        try {
            licenciaDao.remove(id);
        } catch (Exception e) {
            throw new ErrorDeleteException("No se pudo eliminar la licencia.", e);
        }
    }

    @Override
    public LicenciaConducirDTO obtenerLicencia(int id) {
        try {
            return licenciaDao.find(id)
                    .map(licenciaMapper::entidadADto)
                    .orElse(null);
        } catch (Exception e) {
            throw new RuntimeException("Error al buscar la licencia.", e);
        }
    }

    @Override
    public List<LicenciaConducirDTO> obtenerLicencias() {
        try {
            return licenciaDao.findAll().stream()
                    .map(licenciaMapper::entidadADto)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Error al listar licencias.", e);
        }
    }

    @Override
    public void updateLicencia(LicenciaConducirDTO dto) {
        try {
            LicenciaDeConducir licencia = licenciaMapper.dtoAEntidad(dto);
            licenciaDao.update(licencia);
        } catch (Exception e) {
            throw new ErrorUpdateException("Error al actualizar la licencia.", e);
        }
    }
	
	// ---------------------------------------------------------

	// VEHICULOS MAPEO---------------------------------------------------------
    @Override
    public void registrarVehiculo(VehiculoDTO dto) {
        try {
            Vehiculo vehiculo = vehiculoMapper.dtoAEntidad(dto);
            vehiculodao.create(vehiculo);
        } catch (Exception e) { // Atrapamos cualquier error (SQL o lógico)
            throw new RuntimeException("Error al registrar el vehículo.", e);
        }
    }

    @Override
    public void eliminarVehiculo(String patente) {
        try {
            vehiculodao.remove(patente);
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar el vehículo " + patente, e);
        }
    }

    @Override
    public VehiculoDTO obtenerVehiculo(String patente) {
        try {
            // El DAO devuelve Optional, así que lo mapeamos
            return vehiculodao.find(patente)
                    .map(vehiculoMapper::entidadADto)
                    .orElse(null); 
        } catch (Exception e) {
            // ¡Aquí es donde estaba el error rojo! Ahora lo atrapamos.
            throw new RuntimeException("Error al buscar el vehículo.", e);
        }
    }

    @Override
    public List<VehiculoDTO> obtenerVehiculos() {
        try {
            return vehiculodao.findAll().stream()
                    .map(vehiculoMapper::entidadADto)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Error al listar los vehículos.", e);
        }
    }

    @Override
    public void updateVehiculo(VehiculoDTO dto) {
        try {
            Vehiculo vehiculo = vehiculoMapper.dtoAEntidad(dto);
            vehiculodao.update(vehiculo);
        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar el vehículo.", e);
        }
    }
	
	//VIVIENDA MAPER--------------------------------------------------------
    @Override
    public void eliminarVivienda(String calle, int numDir) {
        try {
            viviendadao.remove(calle, numDir);
        } catch (Exception e) {
         
            throw new RuntimeException("Error al eliminar la vivienda en " + calle + " " + numDir, e);
        }
    }

    @Override
    public ViviendaDTO obtenerVivienda(String calle, int numDir) throws EntidadNoEncontradaException {
        try {
            return viviendadao.find(calle, numDir)
                    .map(viviendaMapper::entidadADto)
                    .orElseThrow(() -> new EntidadNoEncontradaException("No se encontró la vivienda en " + calle + " " + numDir));
                    
        } catch (EntidadNoEncontradaException e) {
            throw e; // Esta la dejamos pasar porque es la que espera el Front
        } catch (Exception e) {
            throw new RuntimeException("Error técnico al buscar la vivienda.", e);
        }
    }

    @Override
    public List<ViviendaDTO> obtenerViviendas() throws EntidadNoEncontradaException {
        try {
            List<ViviendaDTO> lista = viviendadao.findAll().stream()
                    .map(viviendaMapper::entidadADto)
                    .collect(Collectors.toList());

           
            if (lista.isEmpty()) {
                throw new EntidadNoEncontradaException("No hay viviendas registradas.");
            }
            
            return lista;

        } catch (EntidadNoEncontradaException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error técnico al listar las viviendas.", e);
        }
    }
	
	//------------------------------------------------------------
	@Override
	public List<DonacionDTO> buscarDonaciones(int nroPedido) throws SQLException {
		return pedidoDao.findDonaciones(nroPedido).stream()
				.map(donacionMapper::entidadADto)
				.collect(Collectors.toList());
	}
	@Override
	public List<VoluntarioDTO> VoluntariosConLicencias() throws EntidadNoEncontradaException {
	    try {
	        // Esta es la línea 628 que está tirando el error
	        List<Voluntario> conLicencia = volDao.finConLicencias(); 

	        if (conLicencia == null || conLicencia.isEmpty()) {
	            throw new EntidadNoEncontradaException("No hay voluntarios con licencias vigentes.");
	        }

	        return conLicencia.stream()
	                .map(voluntarioMapper::entidadADto)
	                .collect(Collectors.toList());

	    } catch (SQLException e) {
	        // Atrapamos la SQLException y la pateamos como ErrorDeConexion
	        throw new ErrorDeConexionException("Error al consultar licencias en la base de datos", e);
	    }
	}
	@Override
	public void cambiarEstado(String patente) {
		   vehiculodao.cambiarEstado(patente);
	}
	@Override
	public List<OrdenDeRetiroDTO> obtenerOrdenesNoFinalizadas() throws DataEmptyException { //arreglado ordenes de retiro
	    try {
	        // Atrapamos el error SQL aquí
	        List<OrdenDeRetiro> vol = ordendao.findAllOrdenesNoFinalizadas();
	        
	        return vol.stream()
	                .map(ordenRetiroMapper::entidadADto)
	                .collect(Collectors.toList());

	    } catch (SQLException e) {
	        // Convertimos el error técnico en uno de Runtime
	        throw new ErrorDeConexionException("Error al buscar órdenes no finalizadas.", e);
	    }
	}
	@Override
	public List<PedidoDonacionDTO> obtenerPedidosDeDonacionNoAsignados() { 
	    // NOTA: Quita el "throws SQLException" de la firma del método en la interfaz IApi si aún lo tienes.
	    
	    try {
	        return pedidoDao.obtenerPedidosDeDonacionNoAsignados().stream()
	                .map(pedidoMapper::entidadADto)
	                .collect(Collectors.toList());

	    } catch (SQLException e) {
	        throw new ErrorDeConexionException("Error al obtener los pedidos pendientes.", e);
	    }
	}
	
	@Override
    public Date FechaRealizacionOrden(int nroOrden) {
        try {
            return ordendao.findPrimeraVisita(nroOrden);
        } catch (SQLException e) {
            throw new ErrorDeConexionException("Error al obtener la fecha de la orden " + nroOrden, e);
        }
    }

    @Override
    public boolean cancelarPedido(int nropedido) { // Nota: Ya no tiene "throws SQLException"
        try {
            return pedidoDao.eliminarPedido(nropedido);
        } catch (SQLException e) {
            throw new ErrorDeleteException("No se pudo cancelar el pedido debido a un error técnico.", e);
        }
    }

    @Override
    public int obtenerEstado(int nroOrden) {
        try {
            return ordendao.estadoOrden(nroOrden);
        } catch (SQLException e) {
            throw new ErrorDeConexionException("Error al consultar el estado de la orden.", e);
        }
    }

    @Override
    public boolean tieneOrdenesActivas(String patente) {
        try {
            return vehiculodao.tieneOrdenesActivas(patente);
        } catch (Exception e) { // Atrapamos Exception por si el DAO lanza RuntimeException
            throw new ErrorDeConexionException("Error al verificar el estado del vehículo.", e);
        }
    }

	//----------------------------------------------------------------------
    //NUEVOS METODOS PARA ESTA PARTE DEL PROYECTO, articulos y movimientos de stock!
 // --- MÉTODOS DE INVENTARIO ---

    public List<ArticuloDTO> obtenerInventario() throws Exception {
        List<Articulo> listaEntidades = articuloDao.findAll();
        List<ArticuloDTO> listaDtos = new ArrayList<>();
        
        for (Articulo a : listaEntidades) {
            listaDtos.add(articuloMapper.entidadADto(a));
        }
        return listaDtos;
    }
    
    // Este sirve si querés filtrar directo desde la base de datos (más rápido)
    public List<ArticuloDTO> obtenerInventarioPorCategoria(int idCategoria) throws Exception {
        List<Articulo> listaEntidades = articuloDao.findAllByCategoria(idCategoria);
        List<ArticuloDTO> listaDtos = new ArrayList<>();
        
        for (Articulo a : listaEntidades) {
            listaDtos.add(articuloMapper.entidadADto(a));
        }
        return listaDtos;
    }
    @Override
    public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia) throws Exception {
        Connection c = null;
        try {
            
            c = ar.edu.unrn.seminario.accesos.ConnectionManager.getConnection(); 
            
            // INICIAMOS LA TRANSACCIÓN (El modo "Manual")
            c.setAutoCommit(false); 

            // llamos A LOS DAOS (Pasándoles la conexión 'c')
            
            // ArticuloDAO: Actualiza o Crea (sin cerrar la conexión)
            articuloDao.actualizarStock(c, nombreArticulo, idCategoria, cantidad);
            
            // MovimientoDAO: Registra historial (sin cerrar la conexión)
            MovimientoStockDTO mov = new MovimientoStockDTO();
            mov.setFecha(new java.util.Date());
            mov.setTipo("ENTRADA");
            mov.setNombreArticulo(nombreArticulo);
            mov.setCantidad(cantidad);
            mov.setReferencia(referencia);
            
            movimientoDao.registrar(c, mov); 
            
            // SI LLEGAMOS ACÁ SIN ERRORES, CONFIRMAMOS TODO
            c.commit(); 
            System.out.println("✅ Transacción de stock exitosa.");

        } catch (Exception e) {
            // 5. SI ALGO FALLÓ, DESHACEMOS TODO (ROLLBACK)
            if (c != null) {
                try { 
                    c.rollback(); 
                    System.out.println("job: Rollback ejecutado por error.");
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e; 
        } finally {
   
            if (c != null) {
                try { c.close(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
        }
    }
    @Override
	public void registrarSalidaStock(int idArticulo, int cantidad, String destino) throws Exception {
		Connection c = null;
		try {

			ar.edu.unrn.seminario.modelo.Articulo art = articuloDao.find(idArticulo);

			if (art == null) {
				throw new Exception("El artículo con ID " + idArticulo + " no existe.");
			}
			if (art.getCantidad() < cantidad) {
				throw new Exception("No hay stock suficiente. Hay: " + art.getCantidad() + ", intentás sacar: " + cantidad);
			}

			// INICIO TRANSACCIÓN
			c = ar.edu.unrn.seminario.accesos.ConnectionManager.getConnection();
			c.setAutoCommit(false);

			// DESCONTAR STOCK
			// TRUCO: Reutilizamos el método transaccional 'actualizarStock'.
			// Le pasamos la cantidad en NEGATIVO para que la base de datos reste.
			articuloDao.actualizarStock(c, art.getNombre(), art.getIdCategoria(), -cantidad);

			// REGISTRAR EN HISTORIAL
			MovimientoStockDTO mov = new MovimientoStockDTO();
			mov.setFecha(new java.util.Date());
			mov.setTipo("SALIDA");
			mov.setNombreArticulo(art.getNombre()); // El nombre lo sacamos del objeto que buscamos arriba
			mov.setCantidad(cantidad);
			mov.setReferencia(destino); // Ej: "Entrega a Familia Perez"

			// Usamos el método transaccional que recibe 'c'
			movimientoDao.registrar(c, mov);

			// 5. CONFIRMAR TODO
			c.commit();
			
		} catch (Exception e) {
			// SI FALLA, VOLVEMOS ATRÁS
			if (c != null) {
				try { c.rollback(); } catch (java.sql.SQLException ex) { ex.printStackTrace(); }
			}
			throw e;
		} finally {
			// CERRAMOS LA CONEXIÓN
			if (c != null) {
				try { c.close(); } catch (java.sql.SQLException ex) { ex.printStackTrace(); }
			}
		}
	}

	@Override
	public List<MovimientoStockDTO> obtenerHistorialMovimientos() throws Exception {
		// Acá simplemente delegamos al DAO que ya tiene el SQL con el JOIN listo.
		// No hace falta transacción porque es solo lectura.
		return movimientoDao.findAll();
	}
	
	@Override
    public java.util.List<Object[]> obtenerPendientesClasificacion() {
        try {
            // Delegamos la tarea al DAO de Donaciones
            return donacionDao.traerPendientesDeClasificacion();
        } catch (Exception e) {
            e.printStackTrace();
            return new java.util.ArrayList<>(); // Retorna lista vacía si falla
        }
    }
    @Override
    public void registrarIngresoStock(String nombreArticulo, int idCategoria, int cantidad, String referencia, int idDonacionOrigen) throws Exception {
        Connection c = null;
        try {
            c = ar.edu.unrn.seminario.accesos.ConnectionManager.getConnection();
            c.setAutoCommit(false); // INICIO TRANSACCIÓN

            // Guardar/Actualizar el Artículo
            articuloDao.actualizarStock(c, nombreArticulo, idCategoria, cantidad);
            
            //Registrar en Historial
            ar.edu.unrn.seminario.dto.MovimientoStockDTO mov = new ar.edu.unrn.seminario.dto.MovimientoStockDTO();
            mov.setFecha(new java.util.Date());
            mov.setTipo("ENTRADA");
            mov.setNombreArticulo(nombreArticulo);
            mov.setCantidad(cantidad);
            mov.setReferencia(referencia);
            movimientoDao.registrar(c, mov);
            
            // DESCONTAR DE LA DONACIÓN PENDIENTE
            if (idDonacionOrigen > 0) {
                donacionDao.descontarCantidadRestante(c, idDonacionOrigen, cantidad);
            }

            c.commit(); // CONFIRMAR TODO
            
        } catch (Exception e) {
            if (c != null) c.rollback();
            throw e;
        } finally {
            if (c != null) c.close();
        }
    }
    @Override
    public List<Object[]> obtenerStockParaEntregas() {
        try {
            // Llamamos al DAO que tiene la consulta SQL con el WHERE cantidad > 0
            return donacionDao.obtenerStockDisponible(); 
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
 // --- IMPLEMENTACIÓN DE BENEFICIARIOS ---

 	@Override
 	public void registrarBeneficiario(BeneficiarioDTO dto) 
 			throws BeneficiarioException, ErrorInsertException, DataEmptyException, ValorInvalidoException {
 		
 		// Usamos el Mapper para convertir y VALIDAR (tira DataEmpty o ValorInvalido si falla)
 		Beneficiario beneficiario = beneficiarioMapper.dtoAEntidad(dto);
 		
 		// Guardamos en BD
 		beneficiarioDao.crear(beneficiario);
 	}

 	@Override
 	public List<BeneficiarioDTO> obtenerBeneficiariosActivos() throws BeneficiarioException {
 		List<BeneficiarioDTO> listaDtos = new ArrayList<>();
 		
 		// Traemos del DAO
 		List<Beneficiario> listaModelos = beneficiarioDao.listarActivos();
 		
 		//  Convertimos a DTO con el Mapper
 		for (Beneficiario b : listaModelos) {
 			listaDtos.add(beneficiarioMapper.entidadADto(b));
 		}
 		return listaDtos;
 	}

 	@Override
 	public List<BeneficiarioDTO> obtenerTodosLosBeneficiarios() throws BeneficiarioException {
 		List<BeneficiarioDTO> listaDtos = new ArrayList<>();
 		
 		List<Beneficiario> listaModelos = beneficiarioDao.listarTodos();
 		
 		for (Beneficiario b : listaModelos) {
 			listaDtos.add(beneficiarioMapper.entidadADto(b));
 		}
 		return listaDtos;
 	}

 	@Override
 	public void modificarBeneficiario(BeneficiarioDTO dto) 
 			throws BeneficiarioException, ErrorUpdateException, DataEmptyException, ValorInvalidoException {
 		
 		// Validamos y convertimos
 		Beneficiario beneficiario = beneficiarioMapper.dtoAEntidad(dto);
 		// Actualizamos en BD
 		beneficiarioDao.modificar(beneficiario);
 	}

 	@Override
 	public void activarBeneficiario(Integer id) 
 			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
 		
 		// Verificamos que exista (opcional, pero seguro)
 		if (beneficiarioDao.buscarPorId(id) == null) {
 			throw new EntidadNoEncontradaException("No existe el beneficiario con ID: " + id);
 		}
 		beneficiarioDao.cambiarEstado(id, true);
 	}

 	@Override
 	public void desactivarBeneficiario(Integer id) 
 			throws BeneficiarioException, ErrorUpdateException, EntidadNoEncontradaException {
 		
 		if (beneficiarioDao.buscarPorId(id) == null) {
 			throw new EntidadNoEncontradaException("No existe el beneficiario con ID: " + id);
 		}
 		beneficiarioDao.cambiarEstado(id, false);
 	}

 	@Override
 	public void eliminarBeneficiario(Integer id) 
 			throws BeneficiarioException, ErrorDeleteException, EntidadNoEncontradaException {
 		
 		if (beneficiarioDao.buscarPorId(id) == null) {
 			throw new EntidadNoEncontradaException("No existe el beneficiario con ID: " + id);
 		}
 		beneficiarioDao.eliminar(id);
 	}
 	
 	
 	 //GESTIÓN DE ÓRDENES DE ENTREGA ----------------------------
    @Override
    public void crearOrdenEntrega(OrdenEntregaDTO dto) throws Exception {

        // Beneficiario (por ID)
        Beneficiario ben = beneficiarioDao.buscarPorId(dto.getIdBeneficiario());
        // Voluntario (por DNI)
        Voluntario vol = volDao.find(dto.getDniVoluntario()); 
        // Vehículo (por Patente)
        Vehiculo veh = null;
        if (dto.getPatenteVehiculo() != null && !dto.getPatenteVehiculo().isEmpty()) {
            veh = vehiculodao.find(dto.getPatenteVehiculo()).orElse(null);
        }

        //creo la Entidad 
        OrdenEntrega orden = new OrdenEntrega(0, dto.getFechaCreacion(), ben, vol, veh, dto.getEstado());
        
         // Recorremos los artículos que vienen en el DTO (la mochila que llenamos en la ventana)
        if (dto.getItems() != null) {
            for (ArticuloDTO artDto : dto.getItems()) {
                // Convertimos cada ArticuloDTO a la Entidad Articulo
                // (Usamos el constructor nuevo que creamos hoy)
                Articulo artEntidad = new Articulo(artDto.getNombre(), artDto.getCantidad());
                
                // Agregamos el artículo a la orden
                orden.agregarArticulo(artEntidad); 
            }
        }
        
        // Ahora sí, guardamos la orden con su contenido
        ordenEntregaDao.create(orden);
    }

    @Override
    public void eliminarOrdenEntrega(int idOrden) throws Exception {
        throw new UnsupportedOperationException("Falta implementar remove en OrdenEntregaDao");
    }

    @Override
    public OrdenEntregaDTO obtenerOrdenEntrega(int idOrden) throws Exception {
        OrdenEntrega o = ordenEntregaDao.findById(idOrden);
        if (o == null) return null;
        return mapearOrdenEntregaADTO(o);
    }

    @Override
    public List<OrdenEntregaDTO> obtenerTodasLasOrdenesEntrega() throws Exception {
    	System.out.println("🔵 [API] Entrando a obtenerTodasLasOrdenesEntrega..."); // <--- CHIVATO 222222222222222222222
        List<OrdenEntrega> ordenes = ordenEntregaDao.findAll();
        System.out.println("🔵 [API] Recuperadas del DAO: " + ordenes.size() + " ordenes");        List<OrdenEntregaDTO> dtos = new ArrayList<>();
        
        for (OrdenEntrega o : ordenes) {
            // Si el mapeo falla, asegurate de que no rompa el bucle
            if (o != null) {
                dtos.add(mapearOrdenEntregaADTO(o));
            }
        }
        return dtos;
    }

    @Override
    public void actualizarOrdenEntrega(OrdenEntregaDTO dto) throws Exception {
        ordenEntregaDao.updateEstado(dto.getId(), dto.getEstado());
    }

    @Override
    public List<OrdenEntregaDTO> obtenerOrdenesEntregaPendientes() throws Exception {
        List<OrdenEntrega> todas = ordenEntregaDao.findAll();
        List<OrdenEntregaDTO> pendientes = new ArrayList<>();
        
        for (OrdenEntrega o : todas) {
            if (o.getEstado() == 0) { // 0 = PENDIENTE
                pendientes.add(mapearOrdenEntregaADTO(o));
            }
        }
        return pendientes;
    }

    @Override
    public Date obtenerFechaRealizacionEntrega(int idOrden) throws Exception {
        return null; // Implementar si la tabla tiene fecha de realización
    }

    @Override
    public int obtenerEstadoEntrega(int idOrden) throws Exception {
        OrdenEntrega o = ordenEntregaDao.findById(idOrden);
        return (o != null) ? o.getEstado() : -1;
    }

    @Override
    public void marcarOrdenEntregaComoFinalizada(int idOrden) throws Exception {
        ordenEntregaDao.updateEstado(idOrden, 1); // 1 = FINALIZADA
    }

    // MAPPER PRIVADO
    private OrdenEntregaDTO mapearOrdenEntregaADTO(OrdenEntrega o) {
    	String nombreBen = (o.getBeneficiario() != null) ? o.getBeneficiario().getNombre() : "Desconocido";
    	String nombreVol = (o.getVoluntario() != null) ? o.getVoluntario().getNombre() + " " + o.getVoluntario().getApellido() : "Sin Asignar";
        String patente = (o.getVehiculo() != null) ? o.getVehiculo().getPatente() : "A pie";

        // Usamos el constructor para listar (sin IDs internos)
        return new OrdenEntregaDTO(
            o.getId(),
            o.getFecha(),
            nombreBen,
            nombreVol,
            patente,
            o.getEstado()
        );
    }


    @Override
    public void registrarVisitaEntrega(VisitaEntregaDTO dto) throws Exception {
        // Buscamos la Orden Real en la BD 
        OrdenEntrega orden = ordenEntregaDao.findById(dto.getIdOrden());
        
        // creamos la Entidad Visita y le pasamos los datos del DTO
        VisitaEntrega visita = new VisitaEntrega();
        visita.setOrden(orden);
        visita.setFecha(dto.getFecha());
        visita.setObservacion(dto.getObservacion()); // El texto largo
        visita.setExitosa(dto.isExitosa()); // El checkbox
        
        // Guardamos la Visita
        int idVisitaGenerado = visitaEntregaDao.create(visita); 

        // GUARDAMOS LOS DETALLES (La clave para que funcione la resta)
        if (dto.getItemsEntregados() != null) {
            for (ArticuloDTO item : dto.getItemsEntregados()) {
                // Guardamos: ID Visita | Producto | Cantidad
                visitaEntregaDao.guardarDetalleVisita(idVisitaGenerado, item.getNombre(), item.getCantidad());
            }
        }

        //Actualizamos estado de la orden solo si el checkbox estaba marcado
        if (dto.isExitosa()) {
            ordenEntregaDao.actualizarEstado(dto.getIdOrden(), 1); // 1 = FINALIZADA
        }
    }

    @Override
    public int obtenerAcumuladoEntregado(int idOrden, String producto) {
        // Este método suma todo lo que guardamos en el paso 4 en visitas anteriores
        return visitaEntregaDao.sumarEntregasAnteriores(idOrden, producto);
    }
    

    @Override
    public List<ArticuloDTO> obtenerItemsDeOrden(int idOrden) throws Exception {
        //Buscamos la lista de objetos de Dominio (Articulo) usando el DAO
        List<Articulo> itemsModelo = ordenEntregaDao.obtenerItems(idOrden);

        //Preparamos la lista de DTOs para devolver a la ventana
        List<ArticuloDTO> itemsDTO = new ArrayList<>();

        //Convertimos cada Articulo del modelo a un ArticuloDTO
        for (Articulo art : itemsModelo) {
            // Usamos el constructor (int id, String nombre, int cantidad)
            // Ponemos 0 en el ID porque en este caso es solo para visualizar la lista
            itemsDTO.add(new ArticuloDTO(0, art.getNombre(), art.getCantidad()));
        }

        return itemsDTO;
    }
    @Override
    public List<VisitaEntregaDTO> obtenerTodasLasVisitasEntrega() throws Exception {
        List<VisitaEntrega> listaModelo = visitaEntregaDao.findAll(); 
        List<VisitaEntregaDTO> listaDTO = new ArrayList<>();

        for (VisitaEntrega v : listaModelo) {
            VisitaEntregaDTO dto = new VisitaEntregaDTO();
            dto.setIdOrden(v.getOrden().getId());
            dto.setFecha(v.getFecha());
            dto.setObservacion(v.getObservacion());
            dto.setExitosa(v.isExitosa());
            
            // !!! ACÁ VA LA MAGIA !!!
            // Le pedimos el nombre al beneficiario de la orden y se lo pasamos al DTO
            dto.setNombreBeneficiario(v.getOrden().getBeneficiario().getNombre());
            
            listaDTO.add(dto);
        }
        return listaDTO;
    }
}

package ar.edu.unrn.seminario.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import ar.edu.unrn.seminario.api.PersistenceApi;
import java.util.List;

public class VGestionarMercaderia extends JFrame {

    private static final long serialVersionUID = 1L;
    private PersistenceApi api;

    // --- TUS 12 CATEGORÍAS (CONSTANTES) ---
    public static final int ROPA = 1;
    public static final int MUEBLES = 2;
    public static final int ALIMENTOS = 3;
    public static final int JUGUETES = 4;
    public static final int ELECTRODOMESTICOS = 5;
    public static final int MEDICAMENTOS = 6;
    public static final int LIBROS = 7;
    public static final int UTILES = 8;
    public static final int HIGIENE = 9;
    public static final int BEBES = 10;
    public static final int LIMPIEZA = 11;
    public static final int OTRO = 12;

    // EL DICCIONARIO: Relaciona ID Categoría -> Lista de Productos //utilizamos el mapa
    private Map<Integer, String[]> mapaSubcategorias;

    // Colores
    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    private static final Color SECTION_BG = new Color(22, 27, 34);

    // Componentes Visuales
    private JTable tablaPendientes;
    private DefaultTableModel modeloPendientes;
    private JLabel lblTituloSeleccion;
    private JLabel lblDisponible;
    private JComboBox<String> cmbArticulosEspecificos;
    private JSpinner spinnerCantidad;
    private JButton btnConfirmarClasificacion;

    // Variables de control
    private int cantidadRestante = 0;

    public VGestionarMercaderia(PersistenceApi api) {
        this.api = api;
        
        //inicializar
        mapaSubcategorias = new HashMap<>();
        
     // 1. ROPA
        mapaSubcategorias.put(ROPA, new String[]{
            "Remera manga corta", "Remera manga larga", "Pantalón corto", 
            "Pantalón largo", "Buzo / Sweater", "Campera / Abrigo", 
            "Ropa interior", "Calzado"
        });

        // 2. MUEBLES
        mapaSubcategorias.put(MUEBLES, new String[]{
            "Mesa", "Silla", "Cama / Colchón", 
            "Mueble de guardado (ropero/cómoda)", "Estantería"
        });

        // 3. ALIMENTOS
        mapaSubcategorias.put(ALIMENTOS, new String[]{
            "Arroz", "Fideos comunes", "Fideos sin TACC", "Harina", 
            "Aceite", "Leche común", "Leche sin lactosa", 
            "Azúcar", "Yerba", "Conservas (arvejas/lentejas/atún)"
        });

        // 4. JUGUETES
        mapaSubcategorias.put(JUGUETES, new String[]{
            "Autito", "Muñeca", "Pelota", "Juguete para niño", 
            "Juguete para niña", "Juguete unisex", "Juego de mesa simple"
        });

        // 5. ELECTRODOMÉSTICOS
        mapaSubcategorias.put(ELECTRODOMESTICOS, new String[]{
            "Televisor", "Computadora", "Heladera", "Cocina / Anafe", 
            "Microondas", "Lavarropas", "Ventilador", "Pava eléctrica"
        });

        // 6. MEDICAMENTOS
        mapaSubcategorias.put(MEDICAMENTOS, new String[]{
            "Analgésicos", "Antitérmicos", "Alcohol", 
            "Gasas", "Vendas", "Medicación crónica (sellada)"
        });

        // 7. LIBROS
        mapaSubcategorias.put(LIBROS, new String[]{
            "Libros escolares", "Libros infantiles", 
            "Libros educativos", "Libros recreativos"
        });

        // 8. ÚTILES
        mapaSubcategorias.put(UTILES, new String[]{
            "Cuaderno", "Lápiz", "Lapicera", 
            "Regla", "Mochila", "Cartuchera"
        });

        // 9. HIGIENE
        mapaSubcategorias.put(HIGIENE, new String[]{
            "Jabón", "Shampoo", "Acondicionador", 
            "Cepillo de dientes", "Pasta dental", "Papel higiénico"
        });

        // 10. BEBÉS
        mapaSubcategorias.put(BEBES, new String[]{
            "Pañales", "Ropa de bebé", "Mamadera", 
            "Chupete", "Manta", "Cochecito"
        });

        // 11. LIMPIEZA
        mapaSubcategorias.put(LIMPIEZA, new String[]{
            "Lavandina", "Detergente", "Jabón para ropa", 
            "Esponja", "Trapo de piso"
        });

        // 12. OTRO (Para los que dicen "Varios")
        mapaSubcategorias.put(OTRO, new String[]{
            "Otro / No clasificado", "Varios"
        });
      

        // --- CONFIGURACIÓN DE VENTANA ---
        setTitle("Clasificación de Mercadería");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(PANEL_BACKGROUND);
        setContentPane(mainPanel);

        // Header
        JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER));
        header.setBackground(DARK_BLUE);
        header.setPreferredSize(new Dimension(1100, 60));
        JLabel title = new JLabel("Clasificación de Donaciones por Pedido");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title);
        mainPanel.add(header, BorderLayout.NORTH);

        // SPLIT PANE (Dividir pantalla)
        JSplitPane splitPane = new JSplitPane();
        splitPane.setDividerLocation(550); 
        splitPane.setDividerSize(5);
        splitPane.setBackground(PANEL_BACKGROUND);
        splitPane.setBorder(null);

        // === PANEL IZQUIERDO (Tabla) ===
        JPanel panelIzq = new JPanel(new BorderLayout(10, 10));
        panelIzq.setBackground(PANEL_BACKGROUND);
        panelIzq.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel lblIzq = new JLabel("1. Seleccioná una Categoría de un Pedido:");
        lblIzq.setForeground(Color.CYAN);
        lblIzq.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panelIzq.add(lblIzq, BorderLayout.NORTH);

        String[] colsIzq = {"Orden #", "Donante", "Categoría Genérica", "Total", "A Clasificar", "ID_CAT", "ID_DON"};
        modeloPendientes = new DefaultTableModel(colsIzq, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        tablaPendientes = new JTable(modeloPendientes);
        tablaPendientes.setRowHeight(30);
        
     // --- TRUCO DE MAGIA: OCULTAR LAS COLUMNAS DE IDs ---
        // (Las hacemos de ancho 0 para que existan en datos pero no se vean)
     // Ocultamos la Columna 5 (ID Categoría)
        tablaPendientes.getColumnModel().getColumn(5).setMinWidth(0);
        tablaPendientes.getColumnModel().getColumn(5).setMaxWidth(0);
        tablaPendientes.getColumnModel().getColumn(5).setWidth(0);
        tablaPendientes.getColumnModel().getColumn(5).setPreferredWidth(0); // <--- El seguro extra

        // Ocultamos la Columna 6 (ID Donación)
        tablaPendientes.getColumnModel().getColumn(6).setMinWidth(0);
        tablaPendientes.getColumnModel().getColumn(6).setMaxWidth(0);
        tablaPendientes.getColumnModel().getColumn(6).setWidth(0);
        tablaPendientes.getColumnModel().getColumn(6).setPreferredWidth(0); // <--- El seguro extra
        
        // EVENTO CLAVE: Al tocar una fila, se dispara la inteligencia
        tablaPendientes.getSelectionModel().addListSelectionListener(e -> actualizarPanelDerecho());

        panelIzq.add(new JScrollPane(tablaPendientes), BorderLayout.CENTER);

        // === PANEL DERECHO (Formulario) ===
        JPanel panelDer = new JPanel(new BorderLayout(10, 10));
        panelDer.setBackground(SECTION_BG);
        panelDer.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(SECTION_BG);
        panelForm.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY), " 2. Detallar Artículos ", 
            0, 0, new Font("Segoe UI", Font.BOLD, 14), Color.WHITE));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        lblTituloSeleccion = new JLabel("Seleccioná algo de la izquierda...");
        lblTituloSeleccion.setForeground(Color.ORANGE);
        lblTituloSeleccion.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panelForm.add(lblTituloSeleccion, gbc);

        lblDisponible = new JLabel("Disponible: -");
        lblDisponible.setForeground(Color.WHITE);
        gbc.gridy = 1;
        panelForm.add(lblDisponible, gbc);

        gbc.gridwidth = 1; gbc.gridy = 2; gbc.gridx = 0;
        JLabel lblArt = new JLabel("Clasificar como:");
        lblArt.setForeground(Color.WHITE);
        panelForm.add(lblArt, gbc);

        cmbArticulosEspecificos = new JComboBox<>();
        cmbArticulosEspecificos.setEnabled(false); // Nace apagado
        gbc.gridx = 1;
        panelForm.add(cmbArticulosEspecificos, gbc);

        gbc.gridy = 3; gbc.gridx = 0;
        JLabel lblCant = new JLabel("Cantidad:");
        lblCant.setForeground(Color.WHITE);
        panelForm.add(lblCant, gbc);

        spinnerCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 10000, 1));
        gbc.gridx = 1;
        panelForm.add(spinnerCantidad, gbc);

        btnConfirmarClasificacion = new JButton("Confirmar y Guardar Stock");
        btnConfirmarClasificacion.setBackground(new Color(40, 167, 69));
        btnConfirmarClasificacion.setForeground(Color.WHITE);
        btnConfirmarClasificacion.setEnabled(false);
        btnConfirmarClasificacion.addActionListener(e -> clasificarItem());
        
        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2;
        panelForm.add(btnConfirmarClasificacion, gbc);

        panelDer.add(panelForm, BorderLayout.NORTH);

        splitPane.setLeftComponent(panelIzq);
        splitPane.setRightComponent(panelDer);
        mainPanel.add(splitPane, BorderLayout.CENTER);

        cargarPendientes();
    }

    // --- MÉTODOS DE LÓGICA ---

    private void cargarPendientes() {
        modeloPendientes.setRowCount(0);
        
        try {
            // 1. LLAMAMOS A LA API (Que a su vez llama al DAO)
            // Asegurate de importar java.util.List en los imports de arriba
            List<Object[]> datosReales = api.obtenerPendientesClasificacion();
            
            // 2. SI NO HAY NADA, AVISAMOS (Opcional)
            if (datosReales.isEmpty()) {
                // System.out.println("No hay pendientes en la base de datos.");
            }

            // 3. LLENAMOS LA TABLA CON DATOS REALES
            for (Object[] fila : datosReales) {
                modeloPendientes.addRow(new Object[]{
                    fila[0], // Orden #
                    fila[1], // Donante
                    fila[2], // Categoría Texto
                    fila[3], // Total Original
                    fila[4], // Cantidad Restante
                    fila[5], // ID Categoría (Ahora sí lo guardamos)
                    fila[6]  // ID Donación (Ahora sí lo guardamos)
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar datos reales: " + e.getMessage());
            e.printStackTrace();
        }
    }
    // EL CEREBRO: Detecta qué categoría es y llena el combo solo
    private void actualizarPanelDerecho() {
        int fila = tablaPendientes.getSelectedRow();
        
        if (fila == -1) {
            limpiarPanelDerecho();
            return;
        }

        // 1. Leo qué dice la tabla
        String categoriaTexto = modeloPendientes.getValueAt(fila, 2).toString();
        String orden = modeloPendientes.getValueAt(fila, 0).toString();
        cantidadRestante = Integer.parseInt(modeloPendientes.getValueAt(fila, 4).toString());

        // 2. Actualizo etiquetas
        lblTituloSeleccion.setText("Clasificando: " + categoriaTexto + " (Orden #" + orden + ")");
        lblDisponible.setText("Tenés " + cantidadRestante + " ítems disponibles.");
        
        // 3. DETECCIÓN AUTOMÁTICA
        int idCategoria = detectarIdPorNombre(categoriaTexto);
        
        // 4. Llenar el combo con lo que diga el mapa
        if (mapaSubcategorias.containsKey(idCategoria)) {
            String[] items = mapaSubcategorias.get(idCategoria);
            cmbArticulosEspecificos.setModel(new DefaultComboBoxModel<>(items));
            cmbArticulosEspecificos.setEnabled(true);
        } else {
            cmbArticulosEspecificos.setModel(new DefaultComboBoxModel<>(new String[]{"- Sin items -"}));
            cmbArticulosEspecificos.setEnabled(false);
        }

        spinnerCantidad.setModel(new SpinnerNumberModel(1, 1, cantidadRestante, 1));
        btnConfirmarClasificacion.setEnabled(true);
    }
    
    private void limpiarPanelDerecho() {
        lblTituloSeleccion.setText("Seleccioná algo de la izquierda...");
        lblDisponible.setText("Disponible: -");
        btnConfirmarClasificacion.setEnabled(false);
        cmbArticulosEspecificos.removeAllItems();
        cmbArticulosEspecificos.setEnabled(false);
    }

    // Traduce "Ropa (Genérico)" -> 1 (ROPA)
    private int detectarIdPorNombre(String textoEnTabla) {
        if (textoEnTabla == null) return OTRO;
        
        String texto = textoEnTabla.toUpperCase();
        
        if (texto.contains("ROPA")) return ROPA;
        if (texto.contains("MUEBLE")) return MUEBLES;
        if (texto.contains("ALIMENTO")) return ALIMENTOS;
        if (texto.contains("JUGUETE")) return JUGUETES;
        if (texto.contains("ELECTRO")) return ELECTRODOMESTICOS;
        if (texto.contains("MEDICA") || texto.contains("FARMACIA")) return MEDICAMENTOS;
        if (texto.contains("LIBRO")) return LIBROS;
        if (texto.contains("UTIL") || texto.contains("ESCOLAR")) return UTILES;
        if (texto.contains("HIGIENE")) return HIGIENE;
        if (texto.contains("BEBE") || texto.contains("BEBÉ")) return BEBES;
        if (texto.contains("LIMPIEZA")) return LIMPIEZA;
        
        // ACÁ ESTÁ LA SOLUCIÓN PARA TUS "VARIOS":
        if (texto.contains("VARIO") || texto.contains("OTRO")) return OTRO;
        
        return OTRO; // Por defecto
    }

    private void clasificarItem() {
        // 1. VALIDAR QUE HAYA UNA FILA SELECCIONADA
        int filaSeleccionada = tablaPendientes.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccioná un pedido de la tabla izquierda.");
            return;
        }

        try {
            // 2. OBTENER DATOS DE LA PANTALLA
        	String nombreArticulo = "";
        	if (cmbArticulosEspecificos.getSelectedItem() != null) {
        	    nombreArticulo = cmbArticulosEspecificos.getSelectedItem().toString();
        	}
            // Si usás combo box sería: comboClasificarComo.getSelectedItem().toString();
            
            int cantidadAClasificar = (Integer) spinnerCantidad.getValue();

            // 3. OBTENER DATOS DE LA TABLA (INCLUIDOS LOS OCULTOS)
            // Columna 0: Nro Orden (Solo para referencia visual)
            int nroOrden = (int) modeloPendientes.getValueAt(filaSeleccionada, 0);
            
            // Columna 4: Cantidad Restante (Para validar que no te pases)
            int cantidadRestante = (int) modeloPendientes.getValueAt(filaSeleccionada, 4);
            
            // Columna 5: ID Categoría (Oculto - Lo necesitamos para crear el artículo)
            int idCategoria = (int) modeloPendientes.getValueAt(filaSeleccionada, 5);
            
            // Columna 6: ID Donación (Oculto - ¡CLAVE PARA EL DESCUENTO!)
            int idDonacion = (int) modeloPendientes.getValueAt(filaSeleccionada, 6);

            // 4. VALIDACIONES LÓGICAS
            if (nombreArticulo.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Escribí un nombre para el artículo.");
                return;
            }
            if (cantidadAClasificar <= 0) {
                JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a 0.");
                return;
            }
            if (cantidadAClasificar > cantidadRestante) {
                JOptionPane.showMessageDialog(this, "¡Error! Solo faltan clasificar " + cantidadRestante + " unidades.");
                return;
            }

            // 5. LLAMADA A LA API
            // Le mandamos todo: Qué guardar, cuánto y de qué donación descontar.
            String referencia = "Clasif. Orden #" + nroOrden;
            
            api.registrarIngresoStock(nombreArticulo, idCategoria, cantidadAClasificar, referencia, idDonacion);

            // 6. ÉXITO
            JOptionPane.showMessageDialog(this, "¡Guardado correctamente!");
            
            //para que se cierre al finalizar
            dispose();
            
            // Limpiamos los campos
            if (cmbArticulosEspecificos.getItemCount() > 0) {
                cmbArticulosEspecificos.setSelectedIndex(0);
            }
            spinnerCantidad.setValue(1);
            
            // ¡IMPORTANTE! Recargamos la tabla para ver que el número bajó
            cargarPendientes(); 

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al clasificar: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

}
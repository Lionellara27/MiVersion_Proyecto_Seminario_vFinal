package ar.edu.unrn.seminario.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import ar.edu.unrn.seminario.api.PersistenceApi;

public class VMovimientosStock extends JFrame {

    private static final long serialVersionUID = 1L;
    private PersistenceApi api;

    // Colores
    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    private static final Color SEARCH_BG = new Color(30, 41, 59);
    
    // Colores para el estado
    private static final Color COLOR_ENTRADA = new Color(40, 167, 69); // Verde
    private static final Color COLOR_SALIDA = new Color(220, 53, 69);  // Rojo

    private JTable tablaMovimientos;
    private DefaultTableModel modeloTabla;
    private TableRowSorter<DefaultTableModel> sorter;
    
    private JTextField txtBuscador;
    private JComboBox<String> cmbFiltroTipo;
    
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public VMovimientosStock(PersistenceApi api) {
        this.api = api;

        setTitle("Historial de Movimientos de Stock");
        setSize(1100, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(PANEL_BACKGROUND);
        setContentPane(mainPanel);

        // --- 1. HEADER (TÍTULO + FILTROS) ---
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(DARK_BLUE);
        headerPanel.setPreferredSize(new Dimension(1100, 80));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel lblTitulo = new JLabel("Movimientos (Entradas / Salidas)");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(Color.WHITE);
        headerPanel.add(lblTitulo, BorderLayout.WEST);

        // Panel de Filtros a la derecha
        JPanel searchContainer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        searchContainer.setOpaque(false);

        JLabel lblFiltrar = new JLabel("🔍 Filtrar:");
        lblFiltrar.setForeground(Color.LIGHT_GRAY);
        searchContainer.add(lblFiltrar);

        // Combo Tipo (Entrada/Salida)
        String[] tipos = {"- Todos -", "ENTRADA", "SALIDA"};
        cmbFiltroTipo = new JComboBox<>(tipos);
        cmbFiltroTipo.setPreferredSize(new Dimension(100, 30));
        cmbFiltroTipo.addActionListener(e -> aplicarFiltros());
        searchContainer.add(cmbFiltroTipo);

        // Buscador Texto
        txtBuscador = new JTextField(15);
        txtBuscador.setBackground(SEARCH_BG);
        txtBuscador.setForeground(Color.WHITE);
        txtBuscador.setCaretColor(Color.WHITE);
        txtBuscador.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        txtBuscador.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                aplicarFiltros();
            }
        });
        searchContainer.add(txtBuscador);

        headerPanel.add(searchContainer, BorderLayout.EAST);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // --- 2. TABLA CENTRAL ---
        JPanel contentPanel = new JPanel(new BorderLayout(15, 15));
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String[] columnas = {"Fecha", "Tipo", "Artículo", "Cantidad", "Motivo / Referencia"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        
        tablaMovimientos = new JTable(modeloTabla);
        tablaMovimientos.setRowHeight(30);
        tablaMovimientos.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        // Asignamos el Renderer Personalizado (Para los colores Rojo/Verde)
        tablaMovimientos.getColumnModel().getColumn(1).setCellRenderer(new TipoMovimientoRenderer());

        // Configurar Sorter
        sorter = new TableRowSorter<>(modeloTabla);
        tablaMovimientos.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(tablaMovimientos);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // --- 3. FOOTER ---
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 20));
        
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBackground(Color.WHITE);
        btnCerrar.addActionListener(e -> dispose());
        
        footer.add(btnCerrar);
        mainPanel.add(footer, BorderLayout.SOUTH);

        // Cargar datos 
        cargarMovimientos();
    }

    private void cargarMovimientos() {
        // 1. Limpiamos la tabla primero
        modeloTabla.setRowCount(0);
        
        try {
            // 2. Buscamos los datos
            java.util.List<ar.edu.unrn.seminario.dto.MovimientoStockDTO> lista = api.obtenerHistorialMovimientos();
            
            // --- ESCUDO ANTI-ERROR ---
            // Si la lista es null (base vacía) o está vacía, frenamos acá.
            // La tabla queda blanca y limpia, sin errores molestos.
            if (lista == null || lista.isEmpty()) {
                return; 
            }
            // --------------------------

            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm");

            for (ar.edu.unrn.seminario.dto.MovimientoStockDTO m : lista) {
                
                // Texto puro para que el Renderer lo pinte
                modeloTabla.addRow(new Object[]{
                    sdf.format(m.getFecha()),   
                    m.getTipo(),                
                    m.getNombreArticulo(),      
                    (m.getTipo().equals("ENTRADA") ? "+" : "-") + m.getCantidad(), 
                    m.getReferencia()           
                });
            }
        } catch (Exception e) {
            // Solo mostramos error si es algo grave de conexión, no por estar vacío
            javax.swing.JOptionPane.showMessageDialog(this, "Error de conexión: " + e.getMessage());
        }
    }

    private void aplicarFiltros() {
        String texto = txtBuscador.getText();
        String tipoSeleccionado = (String) cmbFiltroTipo.getSelectedItem();
        
        List<RowFilter<Object, Object>> filtros = new ArrayList<>();
        
        // Filtro Texto (Busca en Artículo o Referencia)
        if (texto.trim().length() > 0) {
            RowFilter<Object, Object> f1 = RowFilter.regexFilter("(?i)" + texto, 2); // Articulo
            RowFilter<Object, Object> f2 = RowFilter.regexFilter("(?i)" + texto, 4); // Referencia
            filtros.add(RowFilter.orFilter(List.of(f1, f2)));
        }
        
        // Filtro Tipo
        if (!"- Todos -".equals(tipoSeleccionado)) {
            filtros.add(RowFilter.regexFilter(tipoSeleccionado, 1)); // Columna Tipo
        }
        
        if (filtros.isEmpty()) sorter.setRowFilter(null);
        else sorter.setRowFilter(RowFilter.andFilter(filtros));
    }

    // --- CLASE INTERNA PARA PINTAR VERDE/ROJO ---
    class TipoMovimientoRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            String tipo = (String) value;
            setFont(new Font("Segoe UI", Font.BOLD, 12));
            
            if ("ENTRADA".equals(tipo)) {
                setForeground(COLOR_ENTRADA); // Verde
            } else if ("SALIDA".equals(tipo)) {
                setForeground(COLOR_SALIDA);  // Rojo
            } else {
                setForeground(Color.BLACK);
            }
            
            // Si está seleccionado, mantenemos el blanco del selection
            if (isSelected) {
                setForeground(Color.WHITE);
            }
            
            return c;
        }
    }
}
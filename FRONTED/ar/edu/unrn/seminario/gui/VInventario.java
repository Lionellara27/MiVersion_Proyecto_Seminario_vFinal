package ar.edu.unrn.seminario.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import ar.edu.unrn.seminario.api.PersistenceApi;

public class VInventario extends JFrame {

    private static final long serialVersionUID = 1L;
    private PersistenceApi api;

    // Colores
    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    private static final Color SEARCH_BG = new Color(30, 41, 59);

    private JTable tablaStock;
    private DefaultTableModel modeloStock;
    private TableRowSorter<DefaultTableModel> sorter; // El motor del buscador
    
    private JTextField txtBuscador;
    private JComboBox<String> cmbFiltroCategoria;

    public VInventario(PersistenceApi api) {
        this.api = api;

        setTitle("Gestión de Inventario (Stock Real)");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(PANEL_BACKGROUND);
        setContentPane(mainPanel);

        // --- 1. HEADER (TÍTULO + BUSCADOR) ---
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(DARK_BLUE);
        headerPanel.setPreferredSize(new Dimension(1100, 80));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // Título
        JLabel lblTitulo = new JLabel("Stock en Depósito");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(Color.WHITE);
        headerPanel.add(lblTitulo, BorderLayout.WEST);

        // Panel Derecho: Filtros
        JPanel searchContainer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        searchContainer.setOpaque(false);

        JLabel lblBuscar = new JLabel("🔍 Buscar:");
        lblBuscar.setForeground(Color.LIGHT_GRAY);
        searchContainer.add(lblBuscar);

        // BUSCADOR DE TEXTO
        txtBuscador = new JTextField(20);
        txtBuscador.setBackground(SEARCH_BG);
        txtBuscador.setForeground(Color.WHITE);
        txtBuscador.setCaretColor(Color.WHITE);
        txtBuscador.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtBuscador.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        
        // Evento: Filtrar mientras escribís
        txtBuscador.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                aplicarFiltros();
            }
        });
        searchContainer.add(txtBuscador);

        // FILTRO DE CATEGORÍA
        String[] categorias = {"- Todas -", "Ropa", "Muebles", "Alimentos", "Juguetes", "Electrodomésticos", "Medicamentos", "Útiles", "Higiene", "Bebés", "Limpieza", "Otros"};
        cmbFiltroCategoria = new JComboBox<>(categorias);
        cmbFiltroCategoria.setPreferredSize(new Dimension(150, 30));
        cmbFiltroCategoria.addActionListener(e -> aplicarFiltros());
        searchContainer.add(cmbFiltroCategoria);

        headerPanel.add(searchContainer, BorderLayout.EAST);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // --- 2. TABLA CENTRAL ---
        JPanel contentPanel = new JPanel(new BorderLayout(15, 15));
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String[] columnas = {"ID", "Artículo / Producto", "Categoría", "Cantidad Disponible", "Estado de Stock"};
        modeloStock = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        
        tablaStock = new JTable(modeloStock);
        tablaStock.setRowHeight(35); // Filas altas para leer bien
        
     // --- TRUCO: OCULTAR LA COLUMNA 0 (ID) ---
        tablaStock.getColumnModel().getColumn(0).setMinWidth(0);
        tablaStock.getColumnModel().getColumn(0).setMaxWidth(0);
        tablaStock.getColumnModel().getColumn(0).setWidth(0);
        tablaStock.getColumnModel().getColumn(0).setPreferredWidth(0);
        
        tablaStock.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaStock.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        // Configuramos el SORTER (Ordenador/Filtrador)
        sorter = new TableRowSorter<>(modeloStock);
        tablaStock.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(tablaStock);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        // --- 3. FOOTER (BOTONES) ---
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 20));
        
        JButton btnCerrar = new JButton("Cerrar Inventario");
        btnCerrar.setBackground(new Color(220, 53, 69)); // Rojo
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFocusPainted(false);
        btnCerrar.addActionListener(e -> dispose());
        
        footer.add(btnCerrar);
        mainPanel.add(footer, BorderLayout.SOUTH);

        // Cargar datos (
        cargarDatos();
    }
    
    // Método público para darle foco al buscador desde afuera
    public void enfocarBuscador() {
        txtBuscador.requestFocus();
    }

    private void cargarDatos() {
        // 1. Limpiamos la tabla
        modeloStock.setRowCount(0);
        
        try {
            // 2. Pedimos la lista real a la API
            List<ar.edu.unrn.seminario.dto.ArticuloDTO> lista = api.obtenerInventario();
            
            for (ar.edu.unrn.seminario.dto.ArticuloDTO a : lista) {
                
                // 3. Calculamos el estado visual (Iconos)
                String estadoStr = "✅ Normal";
                if (a.getCantidad() == 0) {
                    estadoStr = "❌ Sin Stock";
                } else if (a.isStockBajo()) { // Usamos el método que agregamos al DTO
                    estadoStr = "⚠️ Bajo";
                }

                // 4. Convertimos el ID de categoría a Nombre (ej: 1 -> "Ropa")
                String nombreCategoria = obtenerNombreCategoria(a.getIdCategoria());

                // 5. Agregamos la fila a la tabla
                modeloStock.addRow(new Object[]{
                	    a.getId(),        // <--- NUEVO: El ID oculto en la columna 0
                	    a.getNombre(),
                	    nombreCategoria,
                	    a.getCantidad(),
                	    estadoStr
                	});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar inventario: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // --- AYUDANTE PARA TRADUCIR ID -> NOMBRE ---
    private String obtenerNombreCategoria(int id) {
        // Asegurate que estos IDs coincidan con los que guardás al clasificar
        switch (id) {
            case 1: return "Ropa";
            case 2: return "Muebles";
            case 3: return "Alimentos";
            case 4: return "Juguetes";
            case 5: return "Electrodomésticos";
            case 6: return "Medicamentos";
            case 7: return "Útiles";
            case 8: return "Higiene";
            case 9: return "Bebés";
            case 10: return "Limpieza";
            default: return "Otros";
        }
    }

    private void aplicarFiltros() {
        String texto = txtBuscador.getText();
        String catSeleccionada = (String) cmbFiltroCategoria.getSelectedItem();
        
        List<RowFilter<Object, Object>> filtros = new ArrayList<>();
        
        // 1. Filtro de Texto (AHORA Busca en la columna 1: Nombre Artículo)
        if (texto.trim().length() > 0) {
            filtros.add(RowFilter.regexFilter("(?i)" + texto, 1)); // <--- CAMBIAR 0 POR 1
        }
        
        // 2. Filtro de Categoría (AHORA Busca en la columna 2: Categoría)
        if (!"- Todas -".equals(catSeleccionada)) {
            filtros.add(RowFilter.regexFilter(catSeleccionada, 2)); // <--- CAMBIAR 1 POR 2
        }
        
        // Combinar filtros (AND)
        if (filtros.isEmpty()) {
            sorter.setRowFilter(null); // Mostrar todo
        } else {
            sorter.setRowFilter(RowFilter.andFilter(filtros));
        }
    }
}
package ar.edu.unrn.seminario.gui;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.List;
import java.util.function.Consumer;
import java.util.ArrayList;

// IMPORTANTE: Importa tus DTOs reales aquí
import ar.edu.unrn.seminario.api.PersistenceApi;
import ar.edu.unrn.seminario.dto.ArticuloDTO;
import ar.edu.unrn.seminario.dto.OrdenEntregaDTO;
// import ar.edu.unrn.seminario.dto.OrdenEntregaDTO;
// import ar.edu.unrn.seminario.dto.ItemEntregaDTO;
// import ar.edu.unrn.seminario.dto.VisitaDTO;
import ar.edu.unrn.seminario.dto.VisitaEntregaDTO;

public class VRegistrarVisitaEntrega extends JFrame {

    private static final long serialVersionUID = 1L;

    // --- COLORES (Tu paleta exacta) ---
    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);

    private JComboBox<OrdenEntregaWrapper> cmbNroOrden; 
    private JCheckBox chkTerminada;
    private JTextField txtObservaciones;
    private JTable tablaItems;
    private DefaultTableModel modeloTabla;
    
    // API y Callback
    private PersistenceApi api;
    // private Consumer<VisitaDTO> callback; // Descomentar si usas callback

    public VRegistrarVisitaEntrega(PersistenceApi api) {
        this.api = api;
        // this.callback = callback; 

        // Configuración de la Tabla
        // Columnas: ID Item | Producto | Cantidad Total | Ya Entregado | A ENTREGAR HOY
        modeloTabla = new DefaultTableModel(new Object[]{"ID", "Producto", "Total Pedido", "Falta Entregar", "A ENTREGAR"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4; // Solo la última columna es editable
            }
        };

        tablaItems = new JTable(modeloTabla);
        tablaItems.putClientProperty("terminateEditOnFocusLost", Boolean.TRUE);
        tablaItems.setRowHeight(25);
        
        // Configuración Ventana
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setTitle("Registrar Entrega a Beneficiario"); // Título adaptado
        setSize(600, 650); 
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(mainPanel);

        // Header Reutilizado
        HeaderPanel header = new HeaderPanel("Registrar Entrega");
        header.setBounds(0, 0, 600, 100);
        mainPanel.add(header);

        // Panel Central
        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(null);
        contentPanel.setBounds(30, 90, 540, 480); // Un pelín más alto
        mainPanel.add(contentPanel);

        int y_start = 30;
        int y_gap = 40;
        int label_x = 20;
        int field_x = 140;
        int width = 350;
        int height = 30;

        // 1. Selector de Orden de Entrega
        JLabel labelNroOrden = new JLabel("Orden de Entrega:");
        labelNroOrden.setBounds(label_x, y_start, 120, height);
        labelNroOrden.setForeground(Color.WHITE);
        contentPanel.add(labelNroOrden);

        cmbNroOrden = new JComboBox<>();
        cmbNroOrden.setBounds(field_x, y_start, width, height);
        cmbNroOrden.addActionListener(e -> cargarItemsDeLaOrden()); 
        contentPanel.add(cmbNroOrden);
        
        y_start += y_gap;

        // 2. Observaciones
        JLabel labelObs = new JLabel("Observaciones:");
        labelObs.setBounds(label_x, y_start, 120, height);
        labelObs.setForeground(Color.WHITE);
        contentPanel.add(labelObs);

        txtObservaciones = new JTextField();
        txtObservaciones.setBounds(field_x, y_start, width, height);
        // Filtro de caracteres (Tu lógica de seguridad)
        txtObservaciones.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                if (txtObservaciones.getText().length() >= 150) {
                    evt.consume();
                    java.awt.Toolkit.getDefaultToolkit().beep();
                }
            }
        });
        contentPanel.add(txtObservaciones);
        
        y_start += y_gap;

        // 3. Tabla de Ítems
        JLabel labelTabla = new JLabel("Indique qué mercadería entrega hoy:");
        labelTabla.setBounds(label_x, y_start, 300, 20);
        labelTabla.setForeground(Color.CYAN); // Mantenemos el cian que destaca bien
        contentPanel.add(labelTabla);
        
        y_start += 25;

        JScrollPane scrollPane = new JScrollPane(tablaItems);
        scrollPane.setBounds(label_x, y_start, 500, 180);
        contentPanel.add(scrollPane);

        y_start += 200;

        // 4. Checkbox
        chkTerminada = new JCheckBox("Marcar Entrega como COMPLETADA (Finalizar Orden)");
        chkTerminada.setBounds(label_x, y_start, 350, 25);
        chkTerminada.setForeground(Color.WHITE);
        chkTerminada.setOpaque(false);
        contentPanel.add(chkTerminada);
        
        y_start += 50;

        // Botones
        JButton btnConfirmar = new JButton("Confirmar Entrega");
        btnConfirmar.setUI(new RoundedButtonUI());
        btnConfirmar.setForeground(Color.BLACK);
        btnConfirmar.setBounds(100, y_start, 160, 35);
        contentPanel.add(btnConfirmar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setUI(new RoundedButtonUI());
        btnCancelar.setForeground(Color.BLACK);
        btnCancelar.setBounds(280, y_start, 160, 35);
        contentPanel.add(btnCancelar);
        btnCancelar.addActionListener(e -> dispose());

        // Lógica Inicial
        cargarOrdenesPendientes();
        btnConfirmar.addActionListener(e -> procesarEntrega());
    }

    // --- MÉTODOS DE LÓGICA ---

    private void cargarOrdenesPendientes() {
        cmbNroOrden.removeAllItems();
        try {
            // 1. Llamamos a la API real (Método que creamos hace un rato)
            List<OrdenEntregaDTO> ordenes = api.obtenerOrdenesEntregaPendientes();
            
            // 2. Llenamos el combo
            for (OrdenEntregaDTO dto : ordenes) {
                cmbNroOrden.addItem(new OrdenEntregaWrapper(dto));
            }
            
            // Si no hay nada, avisamos
            if (ordenes.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No hay órdenes pendientes de entrega.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al cargar órdenes: " + e.getMessage());
        }
    }

    private void cargarItemsDeLaOrden() {
        modeloTabla.setRowCount(0); 
        
        Object seleccionado = cmbNroOrden.getSelectedItem();
        if (!(seleccionado instanceof OrdenEntregaWrapper)) return;

        OrdenEntregaWrapper wrapper = (OrdenEntregaWrapper) seleccionado;
        int idOrden = wrapper.getOrden().getId();

        System.out.println("--- CALCULANDO RESTAS PARA ORDEN ID: " + idOrden + " ---");

        try {
            List<ArticuloDTO> items = api.obtenerItemsDeOrden(idOrden);

            for (ArticuloDTO item : items) {
                int totalPedido = item.getCantidad();
                
                // 1. LLAMAMOS A LA API PARA SABER CUÁNTO SE ENTREGÓ ANTES
                int yaEntregado = api.obtenerAcumuladoEntregado(idOrden, item.getNombre());
                
                // 2. IMPRIMIMOS EL VALOR PARA VER SI LA BASE DE DATOS RESPONDE
                System.out.println("Producto: " + item.getNombre() + 
                                   " | Total: " + totalPedido + 
                                   " | Ya Entregado (BD): " + yaEntregado);

                // 3. HACEMOS LA RESTA
                int falta = totalPedido - yaEntregado; 

                // 4. Si falta es menor a 0, algo raro pasó, lo dejamos en 0
                if (falta < 0) falta = 0;

                // SOLO MOSTRAMOS SI FALTA ENTREGAR ALGO
                if (falta > 0) {
                    modeloTabla.addRow(new Object[]{
                        0,               // ID
                        item.getNombre(), // Producto
                        totalPedido,     // Total Pedido
                        falta,           // <--- AQUÍ TIENE QUE IR LA RESTA
                        0                // A ENTREGAR HOY
                    });
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al recuperar productos.");
        }
    }
    
    private void procesarEntrega() {
        OrdenEntregaWrapper wrapper = (OrdenEntregaWrapper) cmbNroOrden.getSelectedItem();
        if (wrapper == null) return;

        // 1. Preparamos TEXTO (para ojos humanos) y LISTA (para la base de datos)
        StringBuilder detalleReal = new StringBuilder();
        String obsUsuario = txtObservaciones.getText().trim();
        
        if (!obsUsuario.isEmpty()) {
            detalleReal.append(obsUsuario).append(" | ");
        }
        detalleReal.append("Entregado en esta visita: ");
        
        // --- ESTO ES LO QUE TE FALTABA ---
        List<ArticuloDTO> itemsParaLaBase = new ArrayList<>(); 
        // ---------------------------------
        
        boolean entregoAlgo = false;

        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            // Leemos la columna "A ENTREGAR"
            int cantHoy = Integer.parseInt(modeloTabla.getValueAt(i, 4).toString());
            
            if (cantHoy > 0) {
                String nombreProd = modeloTabla.getValueAt(i, 1).toString();
                
                // A) Guardamos en el texto (Visual)
                detalleReal.append("[").append(nombreProd).append(": ").append(cantHoy).append("] ");
                
                // B) Guardamos en la lista (Matemática para la BD)
                ArticuloDTO itemMatematico = new ArticuloDTO();
                itemMatematico.setNombre(nombreProd);
                itemMatematico.setCantidad(cantHoy);
                itemsParaLaBase.add(itemMatematico);
                
                entregoAlgo = true;
            }
        }

        if (!entregoAlgo && !chkTerminada.isSelected()) {
            JOptionPane.showMessageDialog(this, "Debe indicar cantidades a entregar o finalizar la orden.");
            return;
        }

        try {
            VisitaEntregaDTO visita = new VisitaEntregaDTO();
            visita.setIdOrden(wrapper.getOrden().getId());
            visita.setFecha(new java.util.Date());
            visita.setObservacion(detalleReal.toString());
            visita.setExitosa(chkTerminada.isSelected()); 

            // 2. ¡CRUCIAL! Pasamos la lista llena al DTO
            visita.setItemsEntregados(itemsParaLaBase); 

            api.registrarVisitaEntrega(visita);

            // 3. Si marcó el checkbox, finalizamos
            if (chkTerminada.isSelected()) {
                api.marcarOrdenEntregaComoFinalizada(wrapper.getOrden().getId());
            }

            JOptionPane.showMessageDialog(this, "Visita registrada con éxito.");
            dispose();

        } catch (Exception ex) {
            ex.printStackTrace(); // Esto imprimirá el error real en la consola de Eclipse
            JOptionPane.showMessageDialog(this, "Error al procesar la entrega: " + ex.getMessage());
        }
    }

    // --- CLASES INTERNAS DE ESTILO (IDÉNTICAS A LA ANTERIOR) ---

    // Wrapper para el Combo (Para mostrar texto lindo)
 // Clase interna para manejar el ComboBox
    private class OrdenEntregaWrapper {
        private OrdenEntregaDTO orden; // <--- GUARDAMOS EL DTO REAL ACÁ

        public OrdenEntregaWrapper(OrdenEntregaDTO orden) {
            this.orden = orden;
        }

        public OrdenEntregaDTO getOrden() {
            return orden;
        }

        @Override
        public String toString() {
            // Esto es lo que se ve en la pantalla
            return "Orden #" + orden.getId() + " - " + orden.getNombreBeneficiario();
        }
    }

    // HeaderPanel (Copia Exacta)
    private class HeaderPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        private final String titleText;
        public HeaderPanel(String title) {
            this.titleText = title;
            setLayout(new GridBagLayout());
            setOpaque(false);
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(); int h = getHeight();
            g2.setColor(DARK_BLUE); g2.fillRect(0, 0, w, h);
            g2.setColor(MEDIUM_BLUE); g2.fillArc(-w / 2, 30, w * 2, h, 180, -180);
            g2.setColor(PANEL_BACKGROUND); g2.fillArc(-w / 2, 85, w * 2, h, 180, -180);
            
            // Cartelito blanco
            int titleW = 220; // Un poco más ancho para "Registrar Entrega"
            int titleH = 40;
            int titleX = (w - titleW) / 2;
            int titleY = 30;
            g2.setColor(Color.WHITE);
            g2.fill(new RoundRectangle2D.Double(titleX, titleY, titleW, titleH, 25, 25));
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(titleText, titleX + (titleW - fm.stringWidth(titleText)) / 2, titleY + ((titleH - fm.getHeight()) / 2) + fm.getAscent());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // RoundedPanel (Copia Exacta)
    private class RoundedPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        private int arc = 30;
        public RoundedPanel() { setOpaque(false); }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // RoundedButtonUI (Copia Exacta)
    private class RoundedButtonUI extends BasicButtonUI {
        @Override
        public void paint(Graphics g, JComponent c) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 25, 25);
            g2.dispose();
            super.paint(g, c);
        }
    }
}
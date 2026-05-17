package ar.edu.unrn.seminario.gui;

import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableModel;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.OrdenEntregaDTO; // <--- DTO DE ENTREGA

public class ListaOrdenesEntrega extends JFrame {

    // --- MISMO ESTILO VISUAL QUE ORDENES DE RETIRO ---
    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");

    private JTable tablaOrdenes;
    private DefaultTableModel modeloTabla;
    private final IApi api;

    public ListaOrdenesEntrega(IApi api) {
        this.api = api;

        setTitle("Lista de Órdenes de Entrega"); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 600);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(mainPanel);

        // --- HEADER (Igual al tuyo) ---
        HeaderPanel header = new HeaderPanel("Lista de Órdenes de Entrega");
        header.setBounds(0, 0, 1100, 100);
        mainPanel.add(header);

        // --- PANEL CONTENEDOR (Igual al tuyo) ---
        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(new BorderLayout(15, 15));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setBounds(50, 80, 1000, 480);
        mainPanel.add(contentPanel);

        try {
            // COLUMNAS ADAPTADAS PARA ENTREGA
            // En Entrega importa el Beneficiario, no el "Pedido/Donante"
            String[] columnas = {
                    "Nro Orden",
                    "Fecha Creación",
                    "Beneficiario",       // <--- Columna Clave
                    "Voluntario",
                    "Estado",
                    "Fecha Realización",
                    "Vehículo"
            };

            modeloTabla = new DefaultTableModel(columnas, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            tablaOrdenes = new JTable(modeloTabla);
            tablaOrdenes.setFillsViewportHeight(true);
            tablaOrdenes.setRowHeight(25);

            cargarTabla(); // <--- LLAMA A LA LÓGICA DE ENTREGA

            JScrollPane scrollPane = new JScrollPane(tablaOrdenes);
            contentPanel.add(scrollPane, BorderLayout.CENTER);

            // --- BOTONES ---
            JButton btnEliminar = new JButton("Eliminar Orden");
            btnEliminar.setUI(new RoundedButtonUI());
            btnEliminar.addActionListener(e -> eliminarOrdenSeleccionada());

            JButton btnVerItems = new JButton("Ver Items"); // Cambio nombre lógico
            btnVerItems.setUI(new RoundedButtonUI());
            btnVerItems.addActionListener(e -> verDetalleOrden());

            JButton btnCerrar = new JButton("Cerrar");
            btnCerrar.setUI(new RoundedButtonUI());
            btnCerrar.addActionListener(e -> dispose());

            JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
            panelBoton.setOpaque(false);

            panelBoton.add(btnEliminar);
            panelBoton.add(btnVerItems);
            panelBoton.add(btnCerrar);

            contentPanel.add(panelBoton, BorderLayout.SOUTH);

            setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al iniciar la lista de entregas:\n" + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            dispose();
        }
    }

    // -------------------------------------------------------------------------
    // --- LÓGICA DE CARGA (ENTREGAS) ---
    // -------------------------------------------------------------------------

    private void cargarTabla() throws Exception {
        modeloTabla.setRowCount(0);

        // 1. Traemos la lista de la base de datos
        List<OrdenEntregaDTO> listaOrdenes = api.obtenerTodasLasOrdenesEntrega();

        // Sensor de consola:
        System.out.println("📊 LISTADO: Recibidas " + (listaOrdenes != null ? listaOrdenes.size() : 0) + " órdenes de la API.");

        if (listaOrdenes == null || listaOrdenes.isEmpty()) {
            return;
        }

        for (OrdenEntregaDTO o : listaOrdenes) {
            // 2. Formateamos la fecha (evitemos que explote si es null)
            String fechaCreacion = (o.getFechaCreacion() != null) 
                                   ? DATE_FORMAT.format(o.getFechaCreacion()) 
                                   : "S/D";
            
            // 3. Estado a Texto (Usando tu switch)
            String estadoStr = estadoToString(o.getEstado());

            // 4. Agregamos la fila con los campos REALES del DTO
            modeloTabla.addRow(new Object[]{
                o.getId(),                    // Nro Orden
                fechaCreacion,                // Fecha Creación
                o.getNombreBeneficiario(),    // Beneficiario (Real)
                o.getNombreVoluntario(),       // Voluntario (Real)
                estadoStr,                    // Estado
                "Pendiente de Visita",        // Fecha Realización (por ahora fijo)
                (o.getPatenteVehiculo() != null) ? o.getPatenteVehiculo() : "Particular"
            });
            
            // Sensor por cada fila:
            System.out.println("✅ Cargando en tabla Orden #" + o.getId() + " - Ben: " + o.getNombreBeneficiario());
        }
    }
    private String estadoToString(int estado) {
        return switch (estado) {
            case 0 -> "PENDIENTE";
            case 1 -> "FINALIZADA"; // O "ENTREGADA"
            case 2 -> "EN CAMINO";
            default -> "DESCONOCIDO (" + estado + ")";
        };
    }

    private void eliminarOrdenSeleccionada() {
        int fila = tablaOrdenes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una orden primero.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idOrden = (int) modeloTabla.getValueAt(fila, 0);
        String estado = (String) modeloTabla.getValueAt(fila, 4);

        if (!estado.equals("PENDIENTE")) {
            JOptionPane.showMessageDialog(this, "Solo se pueden eliminar órdenes en estado PENDIENTE.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Está seguro que desea eliminar la Orden #" + idOrden + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                // api.eliminarOrdenEntrega(idOrden); // <--- DESCOMENTAR CUANDO ESTÉ EN API
                JOptionPane.showMessageDialog(this, "Simulación: Orden eliminada (Falta conectar API).");
                // cargarTabla();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void verDetalleOrden() {
        int fila = tablaOrdenes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una orden para ver sus productos.");
            return;
        }
        
        int idOrden = (int) modeloTabla.getValueAt(fila, 0);

        try {
            // 1. Buscamos los items reales usando la API que creamos hoy
            List<ar.edu.unrn.seminario.dto.ArticuloDTO> items = api.obtenerItemsDeOrden(idOrden);

            if (items.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Esta orden no tiene productos registrados.");
                return;
            }

            // 2. Armamos un mensajito lindo para mostrar
            StringBuilder detalle = new StringBuilder("Productos de la Orden #" + idOrden + ":\n\n");
            for (ar.edu.unrn.seminario.dto.ArticuloDTO item : items) {
                detalle.append("• ").append(item.getNombre())
                       .append(" (Cantidad: ").append(item.getCantidad()).append(")\n");
            }

            JOptionPane.showMessageDialog(this, detalle.toString(), "Detalle de Mercadería", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al recuperar detalles: " + e.getMessage());
        }
    }
    // -------------------------------------------------------------------------
    // --- CLASES INTERNAS DE ESTILO (IDENTICAS A TU CÓDIGO) ---
    // -------------------------------------------------------------------------

    private class HeaderPanel extends JPanel {
        private final String title;
        public HeaderPanel(String title) {
            this.title = title;
            setOpaque(false);
            setLayout(new GridBagLayout());
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            g2.setColor(DARK_BLUE);
            g2.fillRect(0, 0, w, h);
            g2.setColor(MEDIUM_BLUE);
            g2.fillArc(-w / 2, 20, w * 2, h, 180, -180);
            g2.setColor(PANEL_BACKGROUND);
            g2.fillArc(-w / 2, 70, w * 2, h, 180, -180);

            int titleArc = 25; int titleW = 400; int titleH = 40;
            int titleX = (w - titleW) / 2; int titleY = 30;

            g2.setColor(Color.WHITE);
            g2.fill(new RoundRectangle2D.Double(titleX, titleY, titleW, titleH, titleArc, titleArc));
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(title, titleX + (titleW - fm.stringWidth(title)) / 2, titleY + ((titleH - fm.getHeight()) / 2) + fm.getAscent());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private class RoundedPanel extends JPanel {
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

    private class RoundedButtonUI extends BasicButtonUI {
        @Override
        public void paint(Graphics g, JComponent c) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int arc = 25;
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), arc, arc);
            g2.dispose();
            super.paint(g, c);
        }
    }
}
package ar.edu.unrn.seminario.gui;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.text.SimpleDateFormat;

import ar.edu.unrn.seminario.api.IApi;
// import ar.edu.unrn.seminario.dto.VisitaEntregaDTO; // Descomentar cuando tengas el DTO
import ar.edu.unrn.seminario.dto.VisitaEntregaDTO;

public class ListaVisitaEntrega extends JFrame {
    
    private IApi api;
    private static final long serialVersionUID = 1L;
    
    // Colores
    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
    private static final SimpleDateFormat TIME_FORMAT = new SimpleDateFormat("HH:mm:ss");

    private JTable tablaVisitas;
    private DefaultTableModel modeloTabla;
    
    public ListaVisitaEntrega(IApi api) {
        this.api = api;
        
        setTitle("Historial de Visitas de Entrega"); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(950, 550); // Un poco más ancho para que entren las observaciones
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(mainPanel);

        // Header
        HeaderPanel header = new HeaderPanel("Historial de Entregas Realizadas");
        header.setBounds(0, 0, 950, 100); 
        mainPanel.add(header);

        // Panel Central
        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(new BorderLayout(15, 15)); 
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setBounds(50, 80, 850, 420); 
        mainPanel.add(contentPanel);

        // Configuración de la Tabla (Columnas Solicitadas)
        String[] columnas = {
            "Nro Orden", 
            "Dirección de Entrega", 
            "Fecha", 
            "Hora", 
            "Observaciones", 
            "Orden Finalizada"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {
            private static final long serialVersionUID = 1L;
            @Override 
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaVisitas = new JTable(modeloTabla);
        tablaVisitas.setFillsViewportHeight(true);
        tablaVisitas.setRowHeight(30); // Filas más altas para leer mejor
        
        // Ajuste de anchos
        tablaVisitas.getColumnModel().getColumn(0).setPreferredWidth(70);  // Nro
        tablaVisitas.getColumnModel().getColumn(1).setPreferredWidth(200); // Dirección
        tablaVisitas.getColumnModel().getColumn(4).setPreferredWidth(250); // Obs

        JScrollPane scrollPane = new JScrollPane(tablaVisitas);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        // --- BOTONERA SUR ---
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBoton.setOpaque(false);

        // 1. Botón Ver Detalle
        JButton btnVerDetalle = new JButton("Ver Items Entregados");
        btnVerDetalle.setUI(new RoundedButtonUI()); 
        btnVerDetalle.setBackground(Color.WHITE); 

        btnVerDetalle.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                verDetalleSeleccionado();
            }
        });

        // 2. Botón Cerrar
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setUI(new RoundedButtonUI());
        btnCerrar.addActionListener(e -> dispose());
        
        panelBoton.add(btnVerDetalle); 
        panelBoton.add(btnCerrar);
        
        contentPanel.add(panelBoton, BorderLayout.SOUTH);

        // Cargar datos
        cargarTabla();
        
        setVisible(true);
    }
    
    private void cargarTabla() {
        modeloTabla.setRowCount(0); // 1. Limpiamos la tabla
        
        try {
            // 2. LLAMADA REAL A LA API
            List<VisitaEntregaDTO> lista = api.obtenerTodasLasVisitasEntrega();
            
            if (lista == null || lista.isEmpty()) {
                System.out.println("No hay visitas en la base de datos.");
                return;
            }

            // 3. RECORREMOS LOS DATOS REALES
            for (VisitaEntregaDTO v : lista) {
                // Formateamos la fecha y hora desde el objeto Date
                String fecha = DATE_FORMAT.format(v.getFecha());
                String hora = new SimpleDateFormat("HH:mm").format(v.getFecha());
                
                modeloTabla.addRow(new Object[]{
                	    v.getIdOrden(),
                	    "Entrega a: " + v.getNombreBeneficiario(),
                	    fecha,
                	    hora,
                	    v.getObservacion(),
                	    v.isExitosa() ? "SÍ" : "NO" // <-- Coherencia total
                	});
            }

        } catch (Exception e) {
             e.printStackTrace();
             JOptionPane.showMessageDialog(this, "Error al cargar historial: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void verDetalleSeleccionado() {
        int fila = tablaVisitas.getSelectedRow();
        if (fila != -1) {
            String obs = tablaVisitas.getValueAt(fila, 4).toString();
            JOptionPane.showMessageDialog(this, "Detalle de entrega:\n\n" + obs);
            // Si tenés una ventana de detalle específica, llamala acá:
            // new VDetalleVisita(this, obs).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Seleccioná una fila para ver el detalle.");
        }
    }
  
    // --- CLASES DE ESTILO (Copia exacta de tu código) ---
    
    private class HeaderPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        private final String title;
        public HeaderPanel(String title) {
            this.title = title;
            setOpaque(false);
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            g2.setColor(DARK_BLUE); g2.fillRect(0, 0, w, h);
            g2.setColor(MEDIUM_BLUE); g2.fillArc(-w / 2, 20, w * 2, h, 180, -180);
            g2.setColor(PANEL_BACKGROUND); g2.fillArc(-w / 2, 70, w * 2, h, 180, -180);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, 20));
            FontMetrics fm = g2.getFontMetrics();
            int textX = (w - fm.stringWidth(title)) / 2;
            int textY = h / 2 + fm.getAscent() / 2;
            g2.drawString(title, textX, textY);
            g2.dispose();
        }
    }

    private class RoundedPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        public RoundedPanel() { setOpaque(false); }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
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
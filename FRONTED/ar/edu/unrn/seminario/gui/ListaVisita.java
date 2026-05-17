package ar.edu.unrn.seminario.gui;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.api.PersistenceApi;
import ar.edu.unrn.seminario.dto.DonanteDTO;
import ar.edu.unrn.seminario.dto.OrdenDeRetiroDTO;
import ar.edu.unrn.seminario.dto.PedidoDonacionDTO;
import ar.edu.unrn.seminario.dto.VisitaDTO;

public class ListaVisita extends JFrame {
    
    private IApi api = new PersistenceApi();
    private static final long serialVersionUID = 1L;
    
    // Colores
    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);

    private JTable tablaVisitas;
    private DefaultTableModel modeloTabla;
    
    public ListaVisita() {
        
        setTitle("Listado de Visitas"); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(850, 500);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(mainPanel);

        // Header
        HeaderPanel header = new HeaderPanel("Listado de Visitas");
        header.setBounds(0, 0, 850, 100); 
        mainPanel.add(header);

        // Panel Central
        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(new BorderLayout(15, 15)); 
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setBounds(50, 80, 750, 380); 
        mainPanel.add(contentPanel);

        // Configuración de la Tabla
        String[] columnas = {"Nro Orden", "Donante", "Ubicación", "Fecha", "Hora", "Observaciones", "Orden Finalizada"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            private static final long serialVersionUID = 1L;
            @Override 
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaVisitas = new JTable(modeloTabla);
        tablaVisitas.setFillsViewportHeight(true);
        JScrollPane scrollPane = new JScrollPane(tablaVisitas);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        // --- BOTONERA SUR ---
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBoton.setOpaque(false);

        // 1. Botón Ver Detalle (Nuevo)
        JButton btnVerDetalle = new JButton("Ver Detalle / Items");
        btnVerDetalle.setUI(new RoundedButtonUI()); 
        btnVerDetalle.setBackground(Color.WHITE); 

        // Lógica del botón Detalle
        btnVerDetalle.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int filaSeleccionada = tablaVisitas.getSelectedRow();

                if (filaSeleccionada != -1) {
                    // Columna 5 es Observaciones
                    Object valorCelda = tablaVisitas.getValueAt(filaSeleccionada, 5); 
                    
                    String observaciones = "";
                    if (valorCelda != null) {
                        observaciones = valorCelda.toString();
                    }

                    VDetalleVisita ventana = new VDetalleVisita(ListaVisita.this, observaciones);
                    ventana.setVisible(true);

                } else {
                    JOptionPane.showMessageDialog(null, "Por favor, seleccioná una visita de la lista para ver qué se llevaron.");
                }
            }
        });

        // 2. Botón Cerrar
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setUI(new RoundedButtonUI());
        btnCerrar.addActionListener(e -> dispose());
        
        // Agregamos botones
        panelBoton.add(btnVerDetalle); 
        panelBoton.add(btnCerrar);
        
        contentPanel.add(panelBoton, BorderLayout.SOUTH);

        // Cargar datos
        try {
            cargarTabla();
        } catch (Exception e) {
             JOptionPane.showMessageDialog(this, "Error inicial al cargar la tabla: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        
        setVisible(true);
    }
    
    private void cargarTabla() throws Exception {
        modeloTabla.setRowCount(0);
        List<VisitaDTO> listaVisitas = api.obtenerVisitas();
        if (listaVisitas == null || listaVisitas.isEmpty()) {
            return;
        }
        for (VisitaDTO v : listaVisitas) {
            int nroOrden = v.getNroOrden();
            OrdenDeRetiroDTO orden = api.obtenerOrden(nroOrden);
            PedidoDonacionDTO pedido = api.obtenerPedidoDeDonacion(orden.getPedidoId());
            DonanteDTO donante = api.obtenerDonante(pedido.getdniDonante());
            String ubicacion = donante.getDireccion() + " " + donante.getNumDirec();
            modeloTabla.addRow(new Object[]{
                    nroOrden,
                    donante.getNombre() + " " + donante.getApellido(), 
                    ubicacion,                                          
                    v.getFechaDeVisita(),
                    v.getHoraDeVisita(),
                    v.getObservaciones(),
                    v.isOrdenFinalizada() ? "Sí" : "NO"
            });
        }
    }
  
   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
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
            g2.setColor(DARK_BLUE);
            g2.fillRect(0, 0, w, h);
            g2.setColor(MEDIUM_BLUE);
            g2.fillArc(-w / 2, 20, w * 2, h, 180, -180);
            g2.setColor(PANEL_BACKGROUND);
            g2.fillArc(-w / 2, 70, w * 2, h, 180, -180);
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
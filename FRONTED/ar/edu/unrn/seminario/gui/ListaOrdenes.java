package ar.edu.unrn.seminario.gui;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.DonanteDTO;
import ar.edu.unrn.seminario.dto.OrdenDeRetiroDTO;
import ar.edu.unrn.seminario.dto.VoluntarioDTO;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class ListaOrdenes extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);

    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");

    private JTable tablaOrdenes;
    private DefaultTableModel modeloTabla;
    private final IApi api;

    public ListaOrdenes(IApi api) {
        this.api = api;

        setTitle("Lista de Ordenes de Retiro");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 600);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(mainPanel);

        HeaderPanel header = new HeaderPanel("Lista de Ordenes de Retiro");
        header.setBounds(0, 0, 1100, 100);
        mainPanel.add(header);

        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(new BorderLayout(15, 15));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setBounds(50, 80, 1000, 480);
        mainPanel.add(contentPanel);

        try {
            String[] columnas = {
                    "Nro Orden",
                    "Fecha Creacion",
                    "Voluntario",
                    "Pedido",
                    "Estado",
                    "Fecha Realizacion",
                    "Vehiculo"
            };

            modeloTabla = new DefaultTableModel(columnas, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            tablaOrdenes = new JTable(modeloTabla);
            tablaOrdenes.setFillsViewportHeight(true);

            cargarTabla();

            JScrollPane scrollPane = new JScrollPane(tablaOrdenes);
            contentPanel.add(scrollPane, BorderLayout.CENTER);

       
            JButton btnEliminar = new JButton("Eliminar Orden");
            btnEliminar.setUI(new RoundedButtonUI());
            btnEliminar.addActionListener(e -> eliminarOrdenSeleccionada());

            JButton btnVerDonaciones = new JButton("Ver Donaciones");
            btnVerDonaciones.setUI(new RoundedButtonUI());
            btnVerDonaciones.addActionListener(e -> abrirDonacionesDeOrden());

            JButton btnCerrar = new JButton("Cerrar");
            btnCerrar.setUI(new RoundedButtonUI());
            btnCerrar.addActionListener(e -> dispose());

            JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
            panelBoton.setOpaque(false);

            panelBoton.add(btnEliminar);
            panelBoton.add(btnVerDonaciones);
            panelBoton.add(btnCerrar);

            contentPanel.add(panelBoton, BorderLayout.SOUTH);

            setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al obtener la lista de ordenes de retiro:\n" + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            dispose();
        }
    }

   
    private void eliminarOrdenSeleccionada() {
        int fila = tablaOrdenes.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una orden primero.",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int nroOrden = (int) modeloTabla.getValueAt(fila, 0);
        String estado = (String) modeloTabla.getValueAt(fila, 4);

        if (!estado.equals("PENDIENTE")) {
            JOptionPane.showMessageDialog(this,
                    "Solo se pueden eliminar órdenes en estado PENDIENTE.",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Está seguro que desea eliminar la orden N° " + nroOrden + "?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION)
            return;

        try {
            api.eliminaarOrdendDeRetiro(nroOrden);
            cargarTabla();

            JOptionPane.showMessageDialog(this,
                    "Orden eliminada correctamente.",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al eliminar la orden:\n" + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

   
    private void abrirDonacionesDeOrden() {
        try {
            ListaDonacion ventana = new ListaDonacion(api);
            ventana.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al cargar las donaciones del pedido:\n" + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String estadoToString(int estado) {
        return switch (estado) {
            case 0 -> "PENDIENTE";
            case 1 -> "EN EJECUCION";
            case 2 -> "FINALIZADA";
            default -> "DESCONOCIDO";
        };
    }

    private void cargarTabla() throws Exception {
        modeloTabla.setRowCount(0);

        List<OrdenDeRetiroDTO> listaOrdenes = api.obtenerOrdenes();

        if (listaOrdenes == null || listaOrdenes.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay ordenes de retiro registradas.",
                    "Informacion", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        for (OrdenDeRetiroDTO o : listaOrdenes) {

            String fechaEmisionFormateada = DATE_FORMAT.format(o.getFechaEmision());
            Date fechaVisita = api.FechaRealizacionOrden(o.getnOrden());
            String fechaRealizacion = (fechaVisita != null)
                    ? DATE_FORMAT.format(fechaVisita)
                    : "Aun no se realizo";

            VoluntarioDTO vol = api.obtenerVoluntario(o.getDniVoluntario());
            String nombreVol = vol.getNombre() + " " + vol.getApellido();

            DonanteDTO don = api.obtenerDonante(api.obtenerPedidoDeDonacion(o.getPedidoId()).getdniDonante());
            String nombrePedido = o.getPedidoId() + " de: " + don.getNombre() + " " + don.getApellido();

            String patente = (o.getPatente() == null || o.getPatente().isEmpty())
                    ? "No tiene"
                    : o.getPatente();

            modeloTabla.addRow(new Object[]{
                    o.getnOrden(),
                    fechaEmisionFormateada,
                    nombreVol,
                    nombrePedido,
                    estadoToString(o.getEstado()),
                    fechaRealizacion,
                    patente
            });
        }
    }

  
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    private class HeaderPanel extends JPanel {
        private static final long serialVersionUID = 1L;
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

            int titleArc = 25;
            int titleW = 400;
            int titleH = 40;
            int titleX = (w - titleW) / 2;
            int titleY = 30;

            g2.setColor(Color.WHITE);
            g2.fill(new RoundRectangle2D.Double(titleX, titleY, titleW, titleH, titleArc, titleArc));

            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            FontMetrics fm = g2.getFontMetrics();
            int textX = titleX + (titleW - fm.stringWidth(title)) / 2;
            int textY = titleY + ((titleH - fm.getHeight()) / 2) + fm.getAscent();
            g2.drawString(title, textX, textY);

            g2.dispose();
            super.paintComponent(g);
        }
    }

    private class RoundedPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        private int arc = 30;

        public RoundedPanel() {
            setOpaque(false);
        }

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

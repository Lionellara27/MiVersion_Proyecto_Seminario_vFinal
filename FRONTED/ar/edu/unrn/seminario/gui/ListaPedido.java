package ar.edu.unrn.seminario.gui;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.DonanteDTO;
import ar.edu.unrn.seminario.dto.PedidoDonacionDTO;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.List;

//NUEVO
import java.awt.event.MouseAdapter; 
import java.awt.event.MouseEvent;

public class ListaPedido extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);

    private JTable tablaPedidos;
    private DefaultTableModel modeloTabla;
    private final IApi api;
    
    //guardar la lista aca
    private List<PedidoDonacionDTO> listaPedidosActual;

    public ListaPedido(IApi api) {
        this.api = api;

        setTitle("Lista de Pedidos de Donación");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(950, 550);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(mainPanel);

        HeaderPanel header = new HeaderPanel("Lista de Pedidos de Donación");
        header.setBounds(0, 0, 950, 100);
        mainPanel.add(header);

        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(new BorderLayout(15, 15));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setBounds(50, 80, 850, 430);
        mainPanel.add(contentPanel);

        String[] columnas = {"Nro Pedido", "Donante", "Fecha", "Requiere Vehículo", "Orden de Retiro"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaPedidos = new JTable(modeloTabla);
        tablaPedidos.setFillsViewportHeight(true);
        // Hacemos que solo se pueda seleccionar una fila a la vez
        tablaPedidos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(tablaPedidos);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        // --- CAMBIO 2: Panel de botones con el nuevo botón ---
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBoton.setOpaque(false);

        // BOTÓN VER ÍTEMS (NUEVO)
        JButton btnVerItems = new JButton("Ver Ítems");
        btnVerItems.setBackground(MEDIUM_BLUE); // Color azul para diferenciar
        btnVerItems.setForeground(Color.WHITE);
        btnVerItems.setFocusPainted(false);
        // btnVerItems.setUI(new RoundedButtonUI()); // Puedes activar esto si quieres que sea redondo igual a los otros
        btnVerItems.addActionListener(e -> verDetallePedido());
        panelBoton.add(btnVerItems);

        // BOTÓN ELIMINAR
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setUI(new RoundedButtonUI());
        btnEliminar.addActionListener(e -> eliminarPedido());
        panelBoton.add(btnEliminar);

        // BOTÓN CERRAR
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setUI(new RoundedButtonUI());
        btnCerrar.addActionListener(e -> dispose());
        panelBoton.add(btnCerrar);

        contentPanel.add(panelBoton, BorderLayout.SOUTH);

        // --- CAMBIO 3: Doble clic en la tabla para ver detalle ---
        tablaPedidos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && tablaPedidos.getSelectedRow() != -1) {
                    verDetallePedido();
                }
            }
        });

        try {
            cargarTabla();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al obtener la lista de pedidos:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            dispose();
        }

        setVisible(true);
    }

    private void cargarTabla() throws Exception {
        modeloTabla.setRowCount(0);

        // --- CAMBIO 4: Guardamos en la variable de clase 'listaPedidosActual' ---
        listaPedidosActual = api.obtenerPedidosDeDonacion();

        if (listaPedidosActual == null || listaPedidosActual.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay pedidos de donación registrados.", "Información", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        for (PedidoDonacionDTO pedido : listaPedidosActual) {
            Integer estado = api.obtenerEstado(pedido.getNroPedido());

            String estadoTexto;
            switch (estado) {
                case 0: estadoTexto = "Pendiente"; break;
                case 1: estadoTexto = "En ejecución"; break;
                case 2: estadoTexto = "Finalizado"; break;
                default: estadoTexto = "No tiene";
            }

            DonanteDTO a = api.obtenerDonante(pedido.getdniDonante());
            String nombreDonante = (a != null) ? a.getNombre() + " " + a.getApellido() : "Desconocido";

            Object[] fila = new Object[]{
                    pedido.getNroPedido(),
                    nombreDonante,
                    pedido.getFechaEmision(),
                    pedido.isNeedVehiculoDeCarga() ? "Sí" : "No",
                    estadoTexto
            };

            modeloTabla.addRow(fila);
        }
    }

    // --- CAMBIO 5: Método Nuevo para abrir la ventana de detalle ---
    private void verDetallePedido() {
        int row = tablaPedidos.getSelectedRow();
        if (row != -1) {
            // Recuperamos el objeto DTO completo usando el índice de la fila
            PedidoDonacionDTO pedidoSeleccionado = listaPedidosActual.get(row);

            // Abrimos la ventana de detalle (VDetallePedidoDonacion)
            // Asegúrate de tener creada la clase VDetallePedidoDonacion que hicimos antes
            new VDetallePedidoDonacion(
                (Frame) SwingUtilities.getWindowAncestor(this), 
                pedidoSeleccionado.getDonaciones()
            ).setVisible(true);

        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un pedido para ver sus ítems.", "Atención", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void eliminarPedido() {
        int fila = tablaPedidos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un pedido de la tabla.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int nroPedido = (int) modeloTabla.getValueAt(fila, 0);
        String estado = modeloTabla.getValueAt(fila, 4).toString(); // Ajustado índice a 4 (Estado)

        if (estado.equals("En ejecución") || estado.equals("Finalizada")) {
            JOptionPane.showMessageDialog(this,
                    "No se puede eliminar un pedido " + estado,
                    "Acción no permitida",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Está seguro que desea eliminar el pedido " + nroPedido + "?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            api.eliminarPedidoDeDonacion(nroPedido);
            
            // IMPORTANTE: También remover de la lista en memoria para mantener sincronía
            listaPedidosActual.remove(fila); 
            modeloTabla.removeRow(fila);
            
            JOptionPane.showMessageDialog(this, "Pedido eliminado correctamente.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar pedido:\n" + e.getMessage());
        }
    }

    // --- Clases Internas (HeaderPanel, RoundedPanel, UI) quedan igual ---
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
            int titleW = 350;
            int titleH = 40;
            int titleX = (w - titleW) / 2;
            int titleY = 30;

            g2.setColor(Color.WHITE);
            g2.fill(new RoundRectangle2D.Double(titleX, titleY, titleW, titleH, titleArc, titleArc));

            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(title, titleX + (titleW - fm.stringWidth(title)) / 2,
                    titleY + ((titleH - fm.getHeight()) / 2) + fm.getAscent());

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
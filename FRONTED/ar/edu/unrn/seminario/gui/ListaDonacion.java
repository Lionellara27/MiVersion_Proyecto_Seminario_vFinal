package ar.edu.unrn.seminario.gui;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.DonacionDTO;
import ar.edu.unrn.seminario.dto.PedidoDonacionDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.plaf.basic.BasicButtonUI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.geom.RoundRectangle2D;
import java.sql.SQLException;
import java.util.List;

public class ListaDonacion extends JFrame {

    private IApi api;
    private JTable tabla;
    private DefaultTableModel modelo;

    public ListaDonacion(IApi api) {
        this.api = api;

        setTitle("Donaciones");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        HeaderPanel header = new HeaderPanel();
        add(header, BorderLayout.NORTH);

        modelo = new DefaultTableModel(new Object[]{"ID", "Tipo", "Cantidad", "Puntuación", "Pedido"}, 0);
        tabla = new JTable(modelo);
        tabla.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(tabla);

        add(scrollPane, BorderLayout.CENTER);

        cargarDonaciones();
    }

    private void cargarDonaciones() {
        modelo.setRowCount(0);

        List<PedidoDonacionDTO> pedidos = null;
		pedidos = api.obtenerPedidosDeDonacion();

        for (PedidoDonacionDTO p : pedidos) {
            for (DonacionDTO d : p.getDonaciones()) {
                modelo.addRow(new Object[]{
                        d.getId(),
                        d.getTipo(),
                        d.getCantidad(),
                        d.getPuntuacion(),
                        p.getNroPedido()
                });
            }
        }
    }

    // -------------------------------------------------------------------------
    //                           PANEL DE CABECERA
    // -------------------------------------------------------------------------
    private class HeaderPanel extends JPanel {

        public HeaderPanel() {
            setPreferredSize(new Dimension(850, 70));
            setBackground(new Color(245, 245, 245));
            setLayout(new BorderLayout());

            JLabel titulo = new JLabel("Listado de Donaciones");
            titulo.setFont(new Font("Arial", Font.BOLD, 26));
            titulo.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 0));

            JButton btnCerrar = new JButton("Salir");
            btnCerrar.setUI(new RoundedButtonUI());
            btnCerrar.addActionListener((ActionEvent e) -> dispose());

            RoundedPanel panelBoton = new RoundedPanel();
            panelBoton.setLayout(new FlowLayout(FlowLayout.RIGHT));
            panelBoton.setOpaque(false);
            panelBoton.add(btnCerrar);

            add(titulo, BorderLayout.WEST);
            add(panelBoton, BorderLayout.EAST);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(getBackground());
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 40, 40));
            g2.dispose();
        }
    } // ← ESTA LLAVE CIERRA HeaderPanel CORRECTAMENTE

    // -------------------------------------------------------------------------
    //                           PANEL REDONDEADO
    // -------------------------------------------------------------------------
    private class RoundedPanel extends JPanel {

        public RoundedPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

            super.paintComponent(g);
        }
    }

    // -------------------------------------------------------------------------
    //                     BOTÓN CON UI REDONDEADO
    // -------------------------------------------------------------------------
    private class RoundedButtonUI extends BasicButtonUI {

        @Override
        public void paint(Graphics g, JComponent c) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(new Color(255, 255, 255));
            g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 20, 20);

            super.paint(g, c);
        }
    }
}

package ar.edu.unrn.seminario.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;

import java.sql.SQLException;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.BorderFactory;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.UsuarioDTO;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.StateChangeException;

public class ListadoUsuario extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);


    private JTable table;
    private DefaultTableModel modelo;
    private IApi api;

    private JButton activarButton;
    private JButton desactivarButton;
    private JButton eliminarUsuario;
    private JButton Modi;

    public ListadoUsuario(IApi api) {
        this.api = api;

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setTitle("Listado de Usuarios");
        setSize(650, 500);
        setLocationRelativeTo(null);

        activarButton = new JButton("Activar");
        desactivarButton = new JButton("Desactivar");
        eliminarUsuario = new JButton("Eliminar");
        Modi = new JButton("Modificar");

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(mainPanel);

        HeaderPanel header = new HeaderPanel("Listado de Usuarios");
        header.setBounds(0, 0, 650, 120);
        mainPanel.add(header);

        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(new BorderLayout(5, 5));
        contentPanel.setBounds(30, 90, 590, 370);
        mainPanel.add(contentPanel);

        String[] titulos = {"USUARIO", "NOMBRE", "EMAIL", "ESTADO", "ROL"};
        modelo = new DefaultTableModel(new Object[][]{}, titulos) {
            private static final long serialVersionUID = 1L;
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        table = new JTable(modelo);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setBackground(Color.DARK_GRAY);
        tableHeader.setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBorder(null);

        JPanel pnlTableContainer = new JPanel(new BorderLayout());
        pnlTableContainer.setBackground(PANEL_BACKGROUND);
        pnlTableContainer.setBorder(BorderFactory.createEmptyBorder(45, 10, 10, 10));
        pnlTableContainer.add(scrollPane, BorderLayout.CENTER);

        contentPanel.add(pnlTableContainer, BorderLayout.CENTER);

        JPanel pnlBotonesOperaciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        pnlBotonesOperaciones.setBackground(PANEL_BACKGROUND);
        contentPanel.add(pnlBotonesOperaciones, BorderLayout.SOUTH);


        // MODIFICAR
        Modi.setUI(new RoundedButtonUI());
        Modi.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(null, "Debe seleccionar un usuario.");
                return;
            }

            int reply = JOptionPane.showConfirmDialog(
                    null,
                    "¿Seguro que desea modificar el usuario?",
                    "Confirmar",
                    JOptionPane.YES_NO_OPTION
            );

            if (reply == JOptionPane.YES_OPTION) {

                String username = (String) table.getValueAt(row, 0);

                try {
                    UsuarioDTO usuario = api.obtenerUsuario(username);
                    ModificarUsuario ventana = new ModificarUsuario(api, usuario);
                    ventana.setVisible(true);
                    ventana.addWindowListener(new java.awt.event.WindowAdapter() {
                        @Override
                        public void windowClosed(java.awt.event.WindowEvent e) {
                            reloadGrid();
                        }
                    });

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });


        // ELIMINAR
        eliminarUsuario.setUI(new RoundedButtonUI());
        eliminarUsuario.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(null, "Debe seleccionar un usuario.");
                return;
            }
            int reply = JOptionPane.showConfirmDialog(null,
                    "¿Seguro que desea eliminar el usuario?",
                    "Confirmar", JOptionPane.YES_NO_OPTION);

            if (reply == JOptionPane.YES_OPTION) {
                String username = (String) table.getValueAt(row, 0);
                try {
                    api.eliminarUsuario(username);
                } catch (StateChangeException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
                reloadGrid();
            }
        });

        // DESACTIVAR
        desactivarButton.setUI(new RoundedButtonUI());
        desactivarButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(null, "Debe seleccionar un usuario.");
                return;
            }

            int reply = JOptionPane.showConfirmDialog(null,
                    "¿Cambiar estado del usuario?",
                    "Confirmar", JOptionPane.YES_NO_OPTION);

            if (reply == JOptionPane.YES_OPTION) {
                try {
                    String username = (String) table.getValueAt(row, 0);
                    api.desactivarUsuario(username);
                    reloadGrid();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });

        // ACTIVAR
        activarButton.setUI(new RoundedButtonUI());
        activarButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(null, "Debe seleccionar un usuario.");
                return;
            }

            int reply = JOptionPane.showConfirmDialog(null,
                    "¿Cambiar estado del usuario?",
                    "Confirmar", JOptionPane.YES_NO_OPTION);

            if (reply == JOptionPane.YES_OPTION) {
                try {
                    String username = (String) table.getValueAt(row, 0);
                    api.activarUsuario(username);
                    reloadGrid();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });

        // CERRAR
        JButton cerrarButton = new JButton("Cerrar");
        cerrarButton.setUI(new RoundedButtonUI());
        cerrarButton.addActionListener(e -> dispose());

        pnlBotonesOperaciones.add(Modi);
        pnlBotonesOperaciones.add(eliminarUsuario);
        pnlBotonesOperaciones.add(desactivarButton);
        pnlBotonesOperaciones.add(activarButton);
        pnlBotonesOperaciones.add(cerrarButton);

        reloadGrid();
    }

    private void reloadGrid() {
        modelo.setRowCount(0);

        try {
            List<UsuarioDTO> lista = api.obtenerUsuarios();
            for (UsuarioDTO u : lista) {
                modelo.addRow(new Object[]{
                        u.getUsername(),
                        u.getNombre(),
                        u.getEmail(),
                        u.obtenerEstado(),
                        u.getRol()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar usuarios: " + e.getMessage());
        }

        table.revalidate();
        table.repaint();
        table.clearSelection();
    }


    
    
    
    
    
    
    
    
    
    
    
    
    
    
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
            super.paintComponent(g); 
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();
            g2.setColor(DARK_BLUE);
            g2.fillRect(0, 0, w, h);
            g2.setColor(MEDIUM_BLUE);
            g2.fillArc(-w / 2, 30, w * 2, h, 180, -180);
            g2.setColor(PANEL_BACKGROUND);
            g2.fillArc(-w / 2, 85, w * 2, h, 180, -180);
            int titleW = 250;
            int titleH = 40;
            int titleX = (w - titleW) / 2;
            int titleY = 30;
            g2.setColor(Color.WHITE);
            g2.fill(new RoundRectangle2D.Double(titleX, titleY, titleW, titleH, 25, 25));
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            FontMetrics fm = g2.getFontMetrics();
            int textX = titleX + (titleW - fm.stringWidth(titleText)) / 2;
            int textY = titleY + ((titleH - fm.getHeight()) / 2) + fm.getAscent();
            g2.drawString(titleText, textX, textY);
            g2.dispose();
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
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
            g2.dispose();
        }
    }
    private class RoundedButtonUI extends BasicButtonUI {
        @Override
        public void paint(Graphics g, JComponent c) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 25, 25);
            g2.dispose();
           super.paint(g, c);
        }
    }
}

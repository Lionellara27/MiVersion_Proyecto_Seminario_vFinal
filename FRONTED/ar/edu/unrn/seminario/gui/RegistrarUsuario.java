package ar.edu.unrn.seminario.gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;
import java.util.List;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.RolDTO;

public class RegistrarUsuario extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);

    private JPanel mainPanel;
    private JTextField usuarioTextField;
    private JPasswordField contrasenaField;
    private JTextField nombreTextField;
    private JTextField emailTextField;
    private JComboBox<String> rolComboBox;
    private List<RolDTO> roles;

    private IApi api;

    public RegistrarUsuario(IApi api) {
        this.api = api;

        setTitle("Alta Usuario");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(550, 500);
        setLocationRelativeTo(null);

        mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(mainPanel);

        HeaderPanel header = new HeaderPanel("Alta Usuario");
        header.setBounds(0, 0, 550, 120);
        mainPanel.add(header);

        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(null);
        contentPanel.setBounds(50, 140, 450, 330);
        mainPanel.add(contentPanel);

        int y_start = 40;
        int y_gap = 40;

        JLabel usuarioLabel = new JLabel("Usuario:");
        usuarioLabel.setBounds(43, y_start, 93, 16);
        usuarioLabel.setForeground(Color.WHITE);
        contentPanel.add(usuarioLabel);

        usuarioTextField = new JTextField();
        usuarioTextField.setBounds(148, y_start - 3, 260, 25);
        contentPanel.add(usuarioTextField);
        usuarioTextField.setColumns(10);

        y_start += y_gap;

        JLabel contrasenaLabel = new JLabel("Contraseña:");
        contrasenaLabel.setBounds(43, y_start, 93, 16);
        contrasenaLabel.setForeground(Color.WHITE);
        contentPanel.add(contrasenaLabel);

        contrasenaField = new JPasswordField();
        contrasenaField.setBounds(148, y_start - 3, 260, 25);
        contentPanel.add(contrasenaField);
        contrasenaField.setColumns(10);

        y_start += y_gap;

        JLabel nombreLabel = new JLabel("Nombre:");
        nombreLabel.setBounds(43, y_start, 56, 16);
        nombreLabel.setForeground(Color.WHITE);
        contentPanel.add(nombreLabel);

        nombreTextField = new JTextField();
        nombreTextField.setBounds(148, y_start - 3, 260, 25);
        contentPanel.add(nombreTextField);
        nombreTextField.setColumns(10);

        y_start += y_gap;

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(43, y_start, 56, 16);
        emailLabel.setForeground(Color.WHITE);
        contentPanel.add(emailLabel);

        emailTextField = new JTextField();
        emailTextField.setBounds(148, y_start - 3, 260, 25);
        contentPanel.add(emailTextField);
        emailTextField.setColumns(10);

        y_start += y_gap;

        JLabel rolLabel = new JLabel("Rol:");
        rolLabel.setBounds(43, y_start, 56, 16);
        rolLabel.setForeground(Color.WHITE);
        contentPanel.add(rolLabel);

        rolComboBox = new JComboBox<>();
        rolComboBox.setBounds(148, y_start - 3, 260, 25);
        contentPanel.add(rolComboBox);

        y_start += y_gap + 20;

        // Cargar roles desde la base de datos vía API
        cargarRolesDesdeBase();

        JButton aceptarButton = new JButton("Aceptar");
        aceptarButton.setUI(new RoundedButtonUI());
        aceptarButton.setForeground(Color.BLACK);

        aceptarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                try {
                    String usuario = usuarioTextField.getText().trim();
                    String contrasena = new String(contrasenaField.getPassword()).trim();
                    String nombre = nombreTextField.getText().trim();
                    String email = emailTextField.getText().trim();

                    if (usuario.isEmpty() || contrasena.isEmpty() || nombre.isEmpty() || rolComboBox.getSelectedIndex() == -1) {
                        JOptionPane.showMessageDialog(null, "Por favor complete todos los campos obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    RolDTO rol = roles.get(rolComboBox.getSelectedIndex());

                    api.registrarUsuario(usuario, contrasena, email, nombre, rol.getCodigo(), true);
                    JOptionPane.showMessageDialog(null, "Usuario registrado con éxito!", "Info", JOptionPane.INFORMATION_MESSAGE);
                    setVisible(false);
                    dispose();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error al registrar el usuario: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        aceptarButton.setBounds(230, y_start, 97, 30);
        contentPanel.add(aceptarButton);

        JButton cancelarButton = new JButton("Cancelar");
        cancelarButton.setUI(new RoundedButtonUI());
        cancelarButton.setForeground(Color.BLACK);

        cancelarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                dispose();
            }
        });
        cancelarButton.setBounds(335, y_start, 97, 30);
        contentPanel.add(cancelarButton);
    }

    private void cargarRolesDesdeBase() {
        try {
            roles = api.obtenerRoles();
            rolComboBox.removeAllItems();
            for (RolDTO rol : roles) {
                rolComboBox.addItem(rol.getNombre());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar los roles desde la base: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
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

            int titleArc = 25;
            int titleW = 200;
            int titleH = 40;
            int titleX = (w - titleW) / 2;
            int titleY = 30;

            g2.setColor(Color.WHITE);
            g2.fill(new RoundRectangle2D.Double(titleX, titleY, titleW, titleH, titleArc, titleArc));

            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            FontMetrics fm = g2.getFontMetrics();
            int textX = titleX + (titleW - fm.stringWidth(titleText)) / 2;
            int textY = titleY + ((titleH - fm.getHeight()) / 2) + fm.getAscent();
            g2.drawString(titleText, textX, textY);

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

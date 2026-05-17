package ar.edu.unrn.seminario.gui;

import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.sql.SQLException;
import java.util.Objects;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.DonanteDTO;
import ar.edu.unrn.seminario.exception.DataEmptyException;

public class VRegistrarDonante extends JDialog {

    private static final long serialVersionUID = 1L;

    
    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    private static final Font LABEL_FONT = new Font("Arial", Font.BOLD, 12);

    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtDni;
    private JTextField txtEmail;
    private JTextField txtTelefono;

    private JTextField txtCalle;
    private JTextField txtNumero;

    private IApi api;

    public VRegistrarDonante(IApi api) {

        this.api = Objects.requireNonNull(api);

        setTitle("Registrar Donante");
        setSize(700, 550);
        setLocationRelativeTo(null);
        setModal(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        getContentPane().add(mainPanel);

        HeaderPanel header = new HeaderPanel("Registrar Donante");
        header.setBounds(0, 0, 700, 120);
        mainPanel.add(header);

        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(null);
        contentPanel.setBounds(30, 130, 640, 360);
        mainPanel.add(contentPanel);

        int y = 25;
        int spacing = 35;
        int col1 = 40;
        int col2 = 230;
        int width = 350;

        JLabel lblNombre = createLabel("Nombre:");
        lblNombre.setBounds(col1, y, 150, 23);
        contentPanel.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(col2, y, width, 23);
        contentPanel.add(txtNombre);

        y += spacing;

        JLabel lblApellido = createLabel("Apellido:");
        lblApellido.setBounds(col1, y, 150, 23);
        contentPanel.add(lblApellido);

        txtApellido = new JTextField();
        txtApellido.setBounds(col2, y, width, 23);
        contentPanel.add(txtApellido);

        y += spacing;

        JLabel lblDni = createLabel("DNI:");
        lblDni.setBounds(col1, y, 150, 23);
        contentPanel.add(lblDni);

        txtDni = new JTextField();
        txtDni.setBounds(col2, y, width, 23);
        contentPanel.add(txtDni);

        y += spacing;

        JLabel lblEmail = createLabel("Email:");
        lblEmail.setBounds(col1, y, 150, 23);
        contentPanel.add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(col2, y, width, 23);
        contentPanel.add(txtEmail);

        y += spacing;

        JLabel lblTelefono = createLabel("Telefono:");
        lblTelefono.setBounds(col1, y, 150, 23);
        contentPanel.add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(col2, y, width, 23);
        contentPanel.add(txtTelefono);

        y += spacing;

        JLabel lblCalle = createLabel("Calle:");
        lblCalle.setBounds(col1, y, 150, 23);
        contentPanel.add(lblCalle);

        txtCalle = new JTextField();
        txtCalle.setBounds(col2, y, width, 23);
        contentPanel.add(txtCalle);

        y += spacing;

        JLabel lblNumero = createLabel("Numero:");
        lblNumero.setBounds(col1, y, 150, 23);
        contentPanel.add(lblNumero);

        txtNumero = new JTextField();
        txtNumero.setBounds(col2, y, width, 23);
        contentPanel.add(txtNumero);

        y += spacing + 15;
        JButton btnAceptar = new JButton("Aceptar");
        btnAceptar.setUI(new RoundedButtonUI());
        btnAceptar.setForeground(Color.BLACK);
        btnAceptar.setBounds(410, y, 120, 32);

        btnAceptar.addActionListener(e -> registrarDonante());
        contentPanel.add(btnAceptar);
        
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setUI(new RoundedButtonUI());
        btnCerrar.setForeground(Color.BLACK);
        btnCerrar.setBounds(280, y, 120, 32);

        btnCerrar.addActionListener(e -> dispose());
        contentPanel.add(btnCerrar);

        getRootPane().setDefaultButton(btnAceptar);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(LABEL_FONT);
        return label;
    }

    private void registrarDonante() {
        try {
            if (txtNombre.getText().isEmpty() ||
                txtApellido.getText().isEmpty() ||
                txtDni.getText().isEmpty() ||
                txtEmail.getText().isEmpty() ||
                txtTelefono.getText().isEmpty() ||
                txtCalle.getText().isEmpty() ||
                txtNumero.getText().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                return;
            }

            DonanteDTO dto = new DonanteDTO(
                txtNombre.getText(),
                txtApellido.getText(),
                Integer.parseInt(txtDni.getText()),
                txtEmail.getText(),
                Long.parseLong(txtTelefono.getText()),
                txtCalle.getText(),
                Integer.parseInt(txtNumero.getText())
            );

            api.registrarDonante(dto);

            JOptionPane.showMessageDialog(this, "Donante registrado correctamente.");
            dispose();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "DNI, Teléfono y Número deben ser numéricos.");
        } catch (DataEmptyException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error de base de datos: " + ex.getMessage());
        } catch (RuntimeException ex) {
            // Este atrapa todas las excepciones personalizadas como modeloInvalidoException o mapperException(las personalizadas) 
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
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

            int w = getWidth();
            int h = getHeight();

            g2.setColor(DARK_BLUE);
            g2.fillRect(0, 0, w, h);

            g2.setColor(MEDIUM_BLUE);
            g2.fillArc(-w / 2, 20, w * 2, h, 180, -180);

            g2.setColor(PANEL_BACKGROUND);
            g2.fillArc(-w / 2, 70, w * 2, h, 180, -180);

            int arc = 25;
            int width = 260;
            int height = 40;
            int x = (w - width) / 2;
            int y = 35;

            g2.setColor(Color.WHITE);
            g2.fill(new RoundRectangle2D.Double(x, y, width, height, arc, arc));

            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            FontMetrics fm = g2.getFontMetrics();
            int tx = x + (width - fm.stringWidth(title)) / 2;
            int ty = y + ((height - fm.getHeight()) / 2) + fm.getAscent();
            g2.drawString(title, tx, ty);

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

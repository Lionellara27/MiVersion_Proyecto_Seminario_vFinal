package ar.edu.unrn.seminario.gui;

import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.Objects;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.BeneficiarioDTO;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.ValorInvalidoException;
import ar.edu.unrn.seminario.exception.ErrorInsertException;

public class VRegistrarBeneficiario extends JDialog {

    private static final long serialVersionUID = 1L;

    // --- COLORES ---
    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    private static final Font LABEL_FONT = new Font("Arial", Font.BOLD, 12);
    private static final Font LEGEND_FONT = new Font("Arial", Font.ITALIC, 11);

    // --- COMPONENTES ---
    private JComboBox<String> comboTipo;
    private JTextField txtNombre;
    private JTextField txtDniCuit;
    private JTextField txtTelefono;
    private JTextField txtEmail;
    private JTextField txtCalle;
    private JTextField txtNumero;
    private JTextField txtObservaciones;

    private IApi api;

    public VRegistrarBeneficiario(IApi api) {
        this.api = Objects.requireNonNull(api);

        setTitle("Registrar Beneficiario");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setModal(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        getContentPane().add(mainPanel);

        // Header
        HeaderPanel header = new HeaderPanel("Registrar Beneficiario");
        header.setBounds(0, 0, 700, 120);
        mainPanel.add(header);

        // Panel Contenedor
        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(null);
        contentPanel.setBounds(30, 130, 640, 410);
        mainPanel.add(contentPanel);

        // --- DISTRIBUCIÓN DE CAMPOS ---
        int y = 20;
        int spacing = 35;
        int col1 = 40;  
        int col2 = 120; 
        int col3 = 330; 
        int col4 = 400; 
        int widthShort = 180;
        int widthLong = 480; 

        // 1. TIPO (Obligatorio por defecto en el combo)
        JLabel lblTipo = createLabel("Tipo: *"); // <-- ASTERISCO
        lblTipo.setBounds(col1, y, 80, 23);
        contentPanel.add(lblTipo);

        comboTipo = new JComboBox<>(new String[]{"PARTICULAR", "INSTITUCION"});
        comboTipo.setBounds(col2, y, widthShort, 23);
        contentPanel.add(comboTipo);

        // 2. DNI / CUIT
        JLabel lblDni = createLabel("DNI/CUIT:");
        lblDni.setBounds(col3, y, 80, 23);
        contentPanel.add(lblDni);

        txtDniCuit = new JTextField();
        txtDniCuit.setBounds(col4, y, widthShort + 30, 23);
        contentPanel.add(txtDniCuit);

        y += spacing;

        // 3. NOMBRE (Obligatorio)
        JLabel lblNombre = createLabel("Nombre: *"); // <-- ASTERISCO
        lblNombre.setBounds(col1, y, 80, 23);
        contentPanel.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(col2, y, widthLong, 23);
        contentPanel.add(txtNombre);

        y += spacing;

        // 4. TELEFONO (Obligatorio) y EMAIL
        JLabel lblTel = createLabel("Teléfono: *"); // <-- ASTERISCO
        lblTel.setBounds(col1, y, 80, 23);
        contentPanel.add(lblTel);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(col2, y, widthShort, 23);
        contentPanel.add(txtTelefono);

        JLabel lblEmail = createLabel("Email:");
        lblEmail.setBounds(col3, y, 80, 23);
        contentPanel.add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(col4, y, widthShort + 30, 23);
        contentPanel.add(txtEmail);

        y += spacing;

        // 5. CALLE (Obligatorio)
        JLabel lblCalle = createLabel("Calle: *"); // <-- ASTERISCO
        lblCalle.setBounds(col1, y, 80, 23);
        contentPanel.add(lblCalle);

        txtCalle = new JTextField();
        txtCalle.setBounds(col2, y, widthLong, 23);
        contentPanel.add(txtCalle);

        y += spacing;

        // 6. NUMERO (Obligatorio) y OBS
        JLabel lblNum = createLabel("Número: *"); // <-- ASTERISCO
        lblNum.setBounds(col1, y, 80, 23);
        contentPanel.add(lblNum);

        txtNumero = new JTextField();
        txtNumero.setBounds(col2, y, 80, 23);
        contentPanel.add(txtNumero);

        JLabel lblObs = createLabel("Necesita:");
        lblObs.setBounds(220, y, 80, 23);
        contentPanel.add(lblObs);

        txtObservaciones = new JTextField();
        txtObservaciones.setBounds(300, y, 300, 23);
        contentPanel.add(txtObservaciones);

        // --- LEYENDA Y BOTONES ---
        y += spacing + 10;

        // LEYENDA INFORMATIVA
        JLabel lblLeyenda = new JLabel("(*) Los campos marcados son obligatorios.");
        lblLeyenda.setForeground(new Color(200, 200, 200)); // Gris clarito
        lblLeyenda.setFont(LEGEND_FONT);
        lblLeyenda.setBounds(col1, y, 300, 20);
        contentPanel.add(lblLeyenda);

        y += 20; // Bajamos un poquito los botones
        
        JButton btnAceptar = new JButton("Registrar");
        btnAceptar.setUI(new RoundedButtonUI());
        btnAceptar.setForeground(Color.BLACK);
        btnAceptar.setBounds(450, y, 130, 35);
        btnAceptar.addActionListener(e -> registrarBeneficiario());
        contentPanel.add(btnAceptar);
        
        JButton btnCerrar = new JButton("Cancelar");
        btnCerrar.setUI(new RoundedButtonUI());
        btnCerrar.setForeground(Color.BLACK);
        btnCerrar.setBounds(300, y, 130, 35);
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

    private void registrarBeneficiario() {
        try {
            // --- VALIDACIÓN VISUAL PRIMERO ---
            // Chequeamos solo los campos que marcamos con (*)
            if (txtNombre.getText().trim().isEmpty() || 
                txtCalle.getText().trim().isEmpty() || 
                txtNumero.getText().trim().isEmpty() || 
                txtTelefono.getText().trim().isEmpty()) {
                
                // EL MENSAJE QUE PEDISTE
                JOptionPane.showMessageDialog(this, 
                        "ERROR completar los campos con el (*)", 
                        "Campos Incompletos", 
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Si pasa la validación visual, armamos el DTO
            BeneficiarioDTO dto = new BeneficiarioDTO();
            dto.setNombre(txtNombre.getText().trim());
            dto.setTipo((String) comboTipo.getSelectedItem());
            dto.setCalle(txtCalle.getText().trim());
            dto.setTelefono(txtTelefono.getText().trim());
            dto.setObservaciones(txtObservaciones.getText().trim());
            dto.setDniCuit(txtDniCuit.getText().trim());
            dto.setEmail(txtEmail.getText().trim());
            dto.setActivo(true); 

            try {
                dto.setNumero(Integer.parseInt(txtNumero.getText().trim()));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "El campo 'Número' debe ser un valor numérico válido.", "Formato Incorrecto", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Llamada a la API (Acá saltarán las excepciones del Modelo si se nos pasó algo)
            api.registrarBeneficiario(dto);

            JOptionPane.showMessageDialog(this, "Beneficiario registrado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose();

        } catch (DataEmptyException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Datos Faltantes", JOptionPane.WARNING_MESSAGE);
            
        } catch (ValorInvalidoException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Dato Inválido", JOptionPane.WARNING_MESSAGE);
            
        } catch (ErrorInsertException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al Guardar", JOptionPane.ERROR_MESSAGE);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ocurrió un error inesperado: " + ex.getMessage(), "Error Crítico", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    // --- CLASES INTERNAS VISUALES ---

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
            int width = 300; 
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
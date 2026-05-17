package ar.edu.unrn.seminario.gui;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.LicenciaConducirDTO;
import ar.edu.unrn.seminario.exception.LicenciaInvalidaException;

public class VRegistrarLicencia extends JDialog {

    private static final long serialVersionUID = 1L;

    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);  
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    private static final Font LABEL_FONT = new Font("Arial", Font.BOLD, 12);

    private JComboBox<String> comboCategoria;
    private JTextField txtVencimiento;
    private LicenciaConducirDTO licencia;
    private final IApi api;

    private final int dniVoluntario;

    public VRegistrarLicencia(JDialog parent, IApi api, int dniVoluntario) { // Cambié JFrame por JDialog o Window si prefieres, para que sea modal sobre el modal
        super(parent, "Registro de Licencia", true);
        this.api = api;
        this.dniVoluntario = dniVoluntario;
        inicializarComponentes();
    }
    
 // Constructor alternativo si lo llamas desde un JFrame
    public VRegistrarLicencia(JFrame parent, IApi api, int dniVoluntario) {
        super(parent, "Registro de Licencia", true);
        this.api = api;
        this.dniVoluntario = dniVoluntario;
        inicializarComponentes();
    }	

    private void inicializarComponentes() {
        setSize(450, 350);
        setLocationRelativeTo(getParent());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(mainPanel);

        // Cabecera
        HeaderPanel header = new HeaderPanel("Registrar Licencia");
        header.setBounds(0, 0, 450, 80);
        mainPanel.add(header);

        // Panel principal
        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(null);
        contentPanel.setBounds(20, 60, 410, 260);
        mainPanel.add(contentPanel);

        int startY = 30;
        int spacing = 50;

        JLabel lblCategoria = createStyledLabel("Categoría:");
        lblCategoria.setBounds(40, startY, 100, 25);
        String[] categorias = {
            "Automóvil – Clase B",
            "Camioneta/SUV – Clase B",
            "Camión – Clase C",
            "Motocicleta – Clase A",
            "Microbus/Minibus/Van – Clase D",
            "Ómnibus/Bus grande – Clase D",
            "Vehículo especial (grúa, ambulancia, etc.)"
        };
        comboCategoria = new JComboBox<>(categorias);
        comboCategoria.setBounds(250, startY, 150, 25);
        contentPanel.add(lblCategoria);
        contentPanel.add(comboCategoria);

        startY += spacing;

        JLabel lblVencimiento = createStyledLabel("Vencimiento (dd/MM/yyyy):");
        lblVencimiento.setBounds(40, startY, 200, 25);
        txtVencimiento = new JTextField();
        txtVencimiento.setBounds(250, startY, 120, 25);
        contentPanel.add(lblVencimiento);
        contentPanel.add(txtVencimiento);

        startY += spacing + 20;

        JButton btnAceptar = new JButton("Aceptar");
        btnAceptar.setUI(new RoundedButtonUI());
        btnAceptar.setForeground(Color.BLACK);
        btnAceptar.setBounds(100, startY, 100, 30);
        contentPanel.add(btnAceptar);
        btnAceptar.addActionListener(e -> {
            try {
                crearLicenciaDTO();
                dispose();
            } catch (LicenciaInvalidaException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setUI(new RoundedButtonUI());
        btnCancelar.setForeground(Color.BLACK);
        btnCancelar.setBounds(220, startY, 100, 30);
        contentPanel.add(btnCancelar);
        btnCancelar.addActionListener(e -> {
            licencia = null;
            dispose();
        });
    }

    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(LABEL_FONT);
        return label;
    }

    private void crearLicenciaDTO() throws LicenciaInvalidaException {
        String categoria = (String) comboCategoria.getSelectedItem();
        String fechaStr = txtVencimiento.getText().trim();

        if (categoria == null || categoria.isEmpty() || fechaStr.isEmpty()) {
            throw new LicenciaInvalidaException("Todos los campos son obligatorios");
        }

        try {
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            formato.setLenient(false);
            Date fechaVencimiento = formato.parse(fechaStr);

            Date hoy = new Date();
            if (fechaVencimiento.before(hoy)) {
                throw new LicenciaInvalidaException("La fecha de vencimiento no puede ser anterior a hoy");
            }

            licencia = new LicenciaConducirDTO(
                    null,
                    true,
                    fechaVencimiento,
                    categoria,
                    dniVoluntario
            );

            JOptionPane.showMessageDialog(this,
                    "Licencia registrada correctamente",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (ParseException ex) {
            throw new LicenciaInvalidaException("Formato de fecha incorrecto. Use dd/MM/yyyy");
        } catch (Exception ex) {
            throw new LicenciaInvalidaException("Error al crear la licencia: " + ex.getMessage());
        }
    }

    public LicenciaConducirDTO getLicencia() {
        return licencia;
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
            g2.fillArc(-w / 2, 10, w * 2, h, 180, -180);
            g2.setColor(PANEL_BACKGROUND);
            g2.fillArc(-w / 2, 40, w * 2, h, 180, -180);

            int titleArc = 25;
            int titleW = 200;
            int titleH = 40;
            int titleX = (w - titleW) / 2;
            int titleY = 15;

            g2.setColor(Color.WHITE);
            g2.fill(new RoundRectangle2D.Double(titleX, titleY, titleW, titleH, titleArc, titleArc));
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
        private final int arc = 30;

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
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int arc = 25;
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), arc, arc);
            g2.dispose();
            c.setForeground(Color.BLACK);
            super.paint(g, c);
        }
    }
}

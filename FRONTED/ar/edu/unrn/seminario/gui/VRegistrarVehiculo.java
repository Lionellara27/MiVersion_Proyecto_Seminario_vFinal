package ar.edu.unrn.seminario.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.VehiculoDTO;

import java.awt.geom.RoundRectangle2D;
import java.util.Objects;


public class VRegistrarVehiculo extends JDialog {

    private static final long serialVersionUID = 1L;
    
  
    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    private static final Font LABEL_FONT = new Font("Arial", Font.BOLD, 12);

    private JTextField textPatente;
    private JTextField textModelo;
    private JTextField textCapacidad;
    private JTextField textMantenimiento; 
    private JRadioButton rdbtnActivo;
    private JRadioButton rdbtnInactivo;
    private ButtonGroup estadoGroup;
    private JComboBox<String> comboTipoVehiculo;
    private JComboBox<String> comboVoluntario;
    private IApi api;

    public VRegistrarVehiculo(IApi api) {
        this.api = Objects.requireNonNull(api);

        setTitle("Registrar Vehiculo");
        setSize(700, 550); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        getContentPane().add(mainPanel);
        
      
        HeaderPanel header = new HeaderPanel("Registrar Vehiculo");
        header.setBounds(0, 0, 700, 100); 
        mainPanel.add(header);

        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(null);
        contentPanel.setBounds(30, 80, 640, 420); 
        mainPanel.add(contentPanel);
  
        int startY = 30;
        int spacing = 35;
        int col1X = 50;
        int col2X = 250;
        int fieldWidth = 350;

     
        JLabel lblPatente = createStyledLabel("Patente:");
        lblPatente.setBounds(col1X, startY, 150, 23);
        contentPanel.add(lblPatente);
        textPatente = new JTextField();
        textPatente.setBounds(col2X, startY, fieldWidth, 23);
        contentPanel.add(textPatente);

        startY += spacing;
        
        JLabel lblTipoVehiculo = createStyledLabel("Tipo de vehiculo:");
        lblTipoVehiculo.setBounds(col1X, startY, 150, 23);
        contentPanel.add(lblTipoVehiculo);
        comboTipoVehiculo = new JComboBox<>();
        comboTipoVehiculo.setBounds(col2X, startY, fieldWidth, 23);
        comboTipoVehiculo.addItem("Automovil - Clase B");
        comboTipoVehiculo.addItem("Camioneta/SUV - Clase B");
        comboTipoVehiculo.addItem("Camion - Clase C");
        comboTipoVehiculo.addItem("Motocicleta - Clase A");
        comboTipoVehiculo.addItem("Microbus/Minibus/Van - Clase D");
        comboTipoVehiculo.addItem("Omnibus/Bus grande - Clase D");
                contentPanel.add(comboTipoVehiculo);

        startY += spacing;

        
        JLabel lblModelo = createStyledLabel("Modelo:");
        lblModelo.setBounds(col1X, startY, 150, 23);
        contentPanel.add(lblModelo);
        textModelo = new JTextField();
        textModelo.setBounds(col2X, startY, fieldWidth, 23);
        contentPanel.add(textModelo);

        startY += spacing;
        
        JLabel lblCapacidad = createStyledLabel("Capacidad max(Kg):");
        lblCapacidad.setBounds(col1X, startY, 150, 23);
        contentPanel.add(lblCapacidad);
        textCapacidad = new JTextField();
        textCapacidad.setBounds(col2X, startY, fieldWidth, 23);
        contentPanel.add(textCapacidad);

        startY += spacing;
             
        JLabel lblEstado = createStyledLabel("Estado:");
        lblEstado.setBounds(col1X, startY, 150, 23);
        contentPanel.add(lblEstado);

        rdbtnActivo = new JRadioButton("Activo");
        rdbtnActivo.setOpaque(false);
        rdbtnActivo.setForeground(Color.WHITE);
        rdbtnActivo.setBounds(col2X, startY, 75, 21);
        contentPanel.add(rdbtnActivo);

        rdbtnInactivo = new JRadioButton("Inactivo");
        rdbtnInactivo.setOpaque(false);
        rdbtnInactivo.setForeground(Color.WHITE);
        rdbtnInactivo.setBounds(col2X + 80, startY, 102, 21);
        contentPanel.add(rdbtnInactivo);

        estadoGroup = new ButtonGroup();
        estadoGroup.add(rdbtnActivo);
        estadoGroup.add(rdbtnInactivo);
        
        startY += spacing;
        JLabel lblMantenimientos = createStyledLabel("Proximo Mantenimiento (dias):");
        lblMantenimientos.setBounds(col1X, startY, 200, 23);
        contentPanel.add(lblMantenimientos);
        textMantenimiento = new JTextField();
        textMantenimiento.setBounds(col2X, startY, fieldWidth, 23);
        contentPanel.add(textMantenimiento);
        
        startY += spacing;
        JButton okButton = new JButton("Aceptar");
        okButton.setUI(new RoundedButtonUI());
        okButton.setForeground(Color.BLACK);
        okButton.setBounds(400, startY, 100, 30);
        okButton.addActionListener(e -> registrarVehiculo());
        contentPanel.add(okButton);
        getRootPane().setDefaultButton(okButton);

        JButton cancelButton = new JButton("Cancelar");
        cancelButton.setUI(new RoundedButtonUI());
        cancelButton.setForeground(Color.BLACK);
        cancelButton.setBounds(510, startY, 100, 30);
        cancelButton.addActionListener(e -> dispose());
        contentPanel.add(cancelButton);
    }
    
    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(LABEL_FONT);
        return label;
    }
    public void registrarVehiculo() {
        try {
            if (textPatente.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe ingresar una patente.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            } 
            if (comboTipoVehiculo.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un tipo de vehiculo.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            int capacidad = Integer.parseInt(textCapacidad.getText());
            if (textCapacidad.getText().isEmpty() || capacidad <= 0) {
                 JOptionPane.showMessageDialog(this, "Debe ingresar una capacidad valida (numero positivo).", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String mantenimientoStr = textMantenimiento.getText().trim();
            if (mantenimientoStr.isEmpty() || Integer.parseInt(mantenimientoStr) < 0) {
                 JOptionPane.showMessageDialog(this, "Debe ingresar el tiempo para el prÃ³ximo mantenimiento (en dias).", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            if (!rdbtnActivo.isSelected() && !rdbtnInactivo.isSelected()) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar el estado del vehiculo.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }


            int reply = JOptionPane.showConfirmDialog(
                    this,
                    "¿Estas seguro de que queres registrar este vehiculo?",
                    "Confirmar registro",
                    JOptionPane.YES_NO_OPTION
            );

            if (reply == JOptionPane.YES_OPTION) {
             
                boolean requiereMantenimiento = !textMantenimiento.getText().trim().isEmpty();
                
                VehiculoDTO vehiculo = new VehiculoDTO(
                        textPatente.getText(),            
                        rdbtnActivo.isSelected(),         
                        (String) comboTipoVehiculo.getSelectedItem(), 
                        requiereMantenimiento 
                );

                api.registrarVehiculo(vehiculo);

                JOptionPane.showMessageDialog(this, "Vehiculo registrado correctamente.");
                dispose();
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La capacidad y el tiempo de mantenimiento deben ser nÃºmeros enteros.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error al registrar el vehiculo: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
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
            g2.fillArc(-w/2, 10, w*2, h, 180, -180); 
            g2.setColor(PANEL_BACKGROUND);
            g2.fillArc(-w/2, 60, w*2, h, 180, -180); 
            int titleArc = 25;
            int titleW = 300;
            int titleH = 40;
            int titleX = (w - titleW) / 2;
            int titleY = 30; 
            g2.setColor(Color.WHITE);
            g2.fill(new RoundRectangle2D.Double(titleX, titleY, titleW, titleH, titleArc, titleArc));
            String titleText = this.titleText;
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
        public RoundedPanel() { setOpaque(false); }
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

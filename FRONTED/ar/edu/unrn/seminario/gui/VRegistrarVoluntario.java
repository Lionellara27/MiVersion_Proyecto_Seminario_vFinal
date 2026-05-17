package ar.edu.unrn.seminario.gui;

import java.awt.*;
import java.awt.font.ImageGraphicAttribute;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;

import java.awt.geom.RoundRectangle2D;
import java.util.Objects;

import ar.edu.unrn.seminario.dto.LicenciaConducirDTO;
import ar.edu.unrn.seminario.dto.VoluntarioDTO;
import ar.edu.unrn.seminario.api.PersistenceApi;
import ar.edu.unrn.seminario.exception.ErrorInsertException;
import ar.edu.unrn.seminario.exception.VoluntarioInvalidoException;
import ar.edu.unrn.seminario.api.IApi;
public class VRegistrarVoluntario extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    private static final Font LABEL_FONT = new Font("Arial", Font.BOLD, 12);

    private JTextField txtNombre, txtApellido, txtDNI;
    private JRadioButton rbSi, rbNo;
    private IApi api;
    private ButtonGroup group; 
    public VRegistrarVoluntario(IApi api) {
        this.api = api;
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setTitle("Registrar Voluntario");
        setSize(450, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(mainPanel);

        HeaderPanel header = new HeaderPanel("Registrar Voluntario");
        header.setBounds(0, 0, 450, 100);
        mainPanel.add(header);

    
        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(null);
        contentPanel.setBounds(20, 80, 410, 310);
        mainPanel.add(contentPanel);

    
        int startY = 30;
        int spacing = 45;

  
        JLabel lblNombre = createStyledLabel("Nombre:");
        lblNombre.setBounds(40, startY, 100, 25);
        contentPanel.add(lblNombre);
        txtNombre = new JTextField();
        txtNombre.setBounds(150, startY, 180, 25);
        contentPanel.add(txtNombre);

        startY += spacing;

        // Apellido
        JLabel lblApellido = createStyledLabel("Apellido:");
        lblApellido.setBounds(40, startY, 100, 25);
        contentPanel.add(lblApellido);
        txtApellido = new JTextField();
        txtApellido.setBounds(150, startY, 180, 25);
        contentPanel.add(txtApellido);

        startY += spacing;

        JLabel lblDNI = createStyledLabel("DNI:");
        lblDNI.setBounds(40, startY, 100, 25);
        contentPanel.add(lblDNI);
        txtDNI = new JTextField();
        txtDNI.setBounds(150, startY, 180, 25);
        contentPanel.add(txtDNI);

        startY += spacing;

   
        JLabel lblLicencia = createStyledLabel("¿Contiene licencia de conducir?");
        lblLicencia.setBounds(40, startY, 200, 25);
        contentPanel.add(lblLicencia);

        JPanel panelRadio = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelRadio.setOpaque(false);
        rbSi = new JRadioButton("Sí");
        rbNo = new JRadioButton("No");
        rbSi.setForeground(Color.WHITE);
        rbNo.setForeground(Color.WHITE);
        rbSi.setOpaque(false);
        rbNo.setOpaque(false);

        group = new ButtonGroup();
        group.add(rbSi);
        group.add(rbNo);
        panelRadio.add(rbSi);
        panelRadio.add(rbNo);
        panelRadio.setBounds(230, startY, 150, 25);
        contentPanel.add(panelRadio);

        startY += spacing + 10;

        // Boton aceptar
        JButton btnAceptar = new JButton("Aceptar");
        btnAceptar.setUI(new RoundedButtonUI());
        btnAceptar.setForeground(Color.BLACK);
        btnAceptar.setBounds(100, startY, 100, 30);
        contentPanel.add(btnAceptar);
        btnAceptar.addActionListener(e -> registrarVoluntario());

        // Boton Cancelar
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setUI(new RoundedButtonUI());
        btnCancelar.setForeground(Color.BLACK);
        btnCancelar.setBounds(220, startY, 100, 30);
        contentPanel.add(btnCancelar);
        btnCancelar.addActionListener(e -> dispose());
    }

    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(LABEL_FONT);
        return label;
    }

    //metodo con licencia sin logica(pero funciona)
   /* private void registrarVoluntario() {
        try {
            String nombre = txtNombre.getText().trim();
            String apellido = txtApellido.getText().trim();
            String dniStr = txtDNI.getText().trim();

            if (nombre.isEmpty() || apellido.isEmpty() || dniStr.isEmpty()) {
                throw new VoluntarioInvalidoException("Todos los campos son obligatorios.");
            }

            if (!rbSi.isSelected() && !rbNo.isSelected()) {
                throw new VoluntarioInvalidoException("Debe indicar si contiene licencia de conducir.");
            }

            int dni = Integer.parseInt(dniStr);
       
            VoluntarioDTO voluntario = new VoluntarioDTO(dni, nombre, apellido);
            api.registrarVoluntario(voluntario);

            if (rbSi.isSelected()) {

                VRegistrarLicencia ventanaLicencia = new VRegistrarLicencia(this, api, dni);
                ventanaLicencia.setVisible(true); 

                LicenciaConducirDTO licencia = ventanaLicencia.getLicencia();

                if (licencia != null) {
                    api.registrarLicencia(licencia);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Se registró el voluntario, pero NO la licencia.",
                            "Licencia no registrada",
                            JOptionPane.WARNING_MESSAGE);
                }
            }
            if (rbSi.isSelected()) {
                JOptionPane.showMessageDialog(this,
                        "Voluntario y licencia registrados correctamente.");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Voluntario registrado correctamente.");
            }
            dispose();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "DNI debe ser un número entero.",
                    "Error de Formato",
                    JOptionPane.ERROR_MESSAGE);

        } catch (VoluntarioInvalidoException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Datos inválidos",
                    JOptionPane.ERROR_MESSAGE);
        } catch (ErrorInsertException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(), // Esto mostrará: "No se pudo guardar..."
                    "Error al Guardar",
                    JOptionPane.ERROR_MESSAGE);

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error inesperado: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }*/
    
    //nuevo metodo con logica en licencia
    private void registrarVoluntario() {
        try {
            // 1. Validar campos básicos
            String nombre = txtNombre.getText().trim();
            String apellido = txtApellido.getText().trim();
            String dniStr = txtDNI.getText().trim();

            if (nombre.isEmpty() || apellido.isEmpty() || dniStr.isEmpty()) {
                throw new VoluntarioInvalidoException("Todos los campos son obligatorios.");
            }

            if (!rbSi.isSelected() && !rbNo.isSelected()) {
                throw new VoluntarioInvalidoException("Debe indicar si tiene licencia.");
            }

            int dni = Integer.parseInt(dniStr);
            boolean diceTenerLicencia = rbSi.isSelected();

            // 2. Preparamos el DTO del voluntario (PERO NO LO GUARDAMOS TODAVÍA) 🛑
            VoluntarioDTO voluntarioDTO = new VoluntarioDTO(dni, nombre, apellido, diceTenerLicencia);
            
            // Variable para guardar la licencia temporalmente
            LicenciaConducirDTO licenciaDTO = null;

            // 3. Si dice tener licencia, abrimos la ventana PRIMERO
            if (diceTenerLicencia) {
                // Abrimos la ventana de licencia
                // Nota: Asegúrate que tu ventana VRegistrarLicencia NO guarde en BD, solo devuelva el DTO
                VRegistrarLicencia ventanaLicencia = new VRegistrarLicencia(this, api, dni);
                ventanaLicencia.setVisible(true); 

                licenciaDTO = ventanaLicencia.getLicencia();

                // 🚨 EL MOMENTO DE LA VERDAD
                // Si cerró la ventana o canceló (licencia es null), CANCELAMOS TODO.
                if (licenciaDTO == null) {
                    JOptionPane.showMessageDialog(this, 
                        "Operación cancelada.\nComo indicó que tiene licencia, debe cargarla obligatoriamente.\nNo se ha registrado nada.", 
                        "Registro Cancelado", 
                        JOptionPane.WARNING_MESSAGE);
                    return; // <--- ¡AQUÍ ESTÁ LA MAGIA! Salimos sin guardar nada.
                }
            }

            // =================================================================
            // 4. TRANSACCIÓN: SI LLEGAMOS ACÁ, TENEMOS TODOS LOS DATOS LISTOS ✅
            // =================================================================
            
            // A. Guardamos al Voluntario
            api.registrarVoluntario(voluntarioDTO);

            // B. Si tenía licencia (y ya validamos que no es null), la guardamos
            if (diceTenerLicencia && licenciaDTO != null) {
                api.registrarLicencia(licenciaDTO);
                JOptionPane.showMessageDialog(this, "Voluntario y licencia registrados correctamente. 🚗");
            } else {
                JOptionPane.showMessageDialog(this, "Voluntario registrado correctamente. 🚶");
            }
            
            // C. Cerramos la ventana
            dispose();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "DNI debe ser un número.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
            g2.fillArc(-w / 2, 60, w * 2, h, 180, -180);
            int titleArc = 25;
            int titleW = 250;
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
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int arc = 25;
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), arc, arc);
            g2.dispose();
            super.paint(g, c);
        }
    }
}

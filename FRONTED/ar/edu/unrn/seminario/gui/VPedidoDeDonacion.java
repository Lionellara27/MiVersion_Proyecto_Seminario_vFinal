package ar.edu.unrn.seminario.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.DonacionDTO;
import ar.edu.unrn.seminario.dto.DonanteDTO;
import ar.edu.unrn.seminario.dto.PedidoDonacionDTO;

public class VPedidoDeDonacion extends JFrame {

    private static final long serialVersionUID = 1L;
    private final IApi api;

    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    private static final Font LABEL_FONT = new Font("Arial", Font.BOLD, 12);

    private JPanel mainPanel;
    private JCheckBox chkVehiculo;
    private JComboBox<DonanteDTO> cmbDonante;
    private JComboBox<String> cmbTipo;
    private JTextField txtCantidad;
    private JTextField txtPuntuacion;

    private JTable tablaDonaciones;
    private DefaultTableModel modeloTabla;
    private List<DonacionDTO> donacionesCargadas = new ArrayList<>();

    public VPedidoDeDonacion(IApi api) {
        this.api = api;
        setTitle("Pedido de Donación");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(700, 650);
        setLocationRelativeTo(null);

        mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(mainPanel);

        HeaderPanel header = new HeaderPanel("Registrar Pedido de Donación");
        header.setBounds(0, 0, 700, 100);
        mainPanel.add(header);

        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(null);
        contentPanel.setBounds(30, 80, 640, 520);
        mainPanel.add(contentPanel);

        int startY = 30;
        int spacing = 40;

        JLabel lblDonante = createStyledLabel("Donante:");
        lblDonante.setBounds(30, startY, 100, 25);
        contentPanel.add(lblDonante);

        cmbDonante = new JComboBox<>();
        cargarDonantes();
        cmbDonante.setBounds(100, startY, 200, 25);
        contentPanel.add(cmbDonante);

        startY += spacing;

        chkVehiculo = new JCheckBox("Requiere vehículo de carga");
        chkVehiculo.setBounds(30, startY, 250, 25);
        chkVehiculo.setOpaque(false);
        chkVehiculo.setForeground(Color.WHITE);
        contentPanel.add(chkVehiculo);

        startY += spacing - 10;

        JLabel lblSeccion = createStyledLabel("Agregar Donación");
        lblSeccion.setFont(new Font("Arial", Font.BOLD, 14));
        lblSeccion.setBounds(30, startY, 200, 25);
        contentPanel.add(lblSeccion);

        startY += spacing;

        JLabel lblTipo = createStyledLabel("Tipo:");
        lblTipo.setBounds(30, startY, 60, 25);
        contentPanel.add(lblTipo);

        String[] tiposDonacion = {
            "Ropa",
            "Muebles",
            "Alimentos",
            "Juguetes",
            "Electrodomésticos",
            "Medicamentos",
            "Libros",
            "Útiles escolares",
            "Artículos de higiene",
            "Artículos para bebés",
            "Elementos de limpieza",
            "Otro"
        };
        cmbTipo = new JComboBox<>(tiposDonacion);
        cmbTipo.setBounds(100, startY, 120, 25);
        contentPanel.add(cmbTipo);

        JLabel lblCantidad = createStyledLabel("Cantidad:");
        lblCantidad.setBounds(230, startY, 70, 25);
        contentPanel.add(lblCantidad);

        txtCantidad = new JTextField();
        txtCantidad.setBounds(300, startY, 80, 25);
        contentPanel.add(txtCantidad);

        JLabel lblPuntuacion = createStyledLabel("Puntuación:");
        lblPuntuacion.setToolTipText("puntuacion general del estado del bien a donar");
        lblPuntuacion.setBounds(390, startY, 80, 25);
        contentPanel.add(lblPuntuacion);

        txtPuntuacion = new JTextField();
        txtPuntuacion.setBounds(470, startY, 60, 25);
        contentPanel.add(txtPuntuacion);

        JButton btnAgregarDonacion = new JButton("Agregar");
        btnAgregarDonacion.setUI(new RoundedButtonUI());
        btnAgregarDonacion.setForeground(Color.BLACK);
        btnAgregarDonacion.setBounds(540, startY, 80, 25);
        btnAgregarDonacion.addActionListener(this::btnAgregarDonacionActionPerformed);
        contentPanel.add(btnAgregarDonacion);

        startY += spacing;

        modeloTabla = new DefaultTableModel(new Object[]{"Tipo", "Cantidad", "Puntuación"}, 0);
        tablaDonaciones = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tablaDonaciones);
        scroll.setBounds(30, startY, 590, 180);
        contentPanel.add(scroll);

        startY += 200;

        JButton btnRegistrar = new JButton("Registrar Pedido");
        btnRegistrar.setUI(new RoundedButtonUI());
        btnRegistrar.setForeground(Color.BLACK);
        btnRegistrar.setBounds(380, startY, 150, 30);
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);
        contentPanel.add(btnRegistrar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setUI(new RoundedButtonUI());
        btnCancelar.setForeground(Color.BLACK);
        btnCancelar.setBounds(540, startY, 90, 30);
        btnCancelar.addActionListener(e -> dispose());
        contentPanel.add(btnCancelar);
        
        //botones new
     // --- BOTÓN EDITAR (MODIFICAR) ---
        JButton btnEditar = new JButton("Modificar");
        btnEditar.setUI(new RoundedButtonUI());
        btnEditar.setForeground(Color.BLACK);
        btnEditar.setBounds(30, startY, 100, 30); // Rectángulo Rojo 1
        
        btnEditar.addActionListener(e -> {
            int row = tablaDonaciones.getSelectedRow();
            if (row != -1) {
                // 1. Obtenemos el objeto real
                DonacionDTO dtoSeleccionado = donacionesCargadas.get(row);

                // 2. Abrimos la ventanita POP-UP enviándole el objeto
                VModificarItemDonacion dialog = new VModificarItemDonacion(this, dtoSeleccionado);
                dialog.setVisible(true);

                // 3. Si guardó cambios, refrescamos SOLO esa fila de la tabla visual
                if (dialog.seGuardaronCambios()) {
                    modeloTabla.setValueAt(cmbTipo.getItemAt(dtoSeleccionado.getTipo() - 1), row, 0); // Actualiza nombre tipo
                    modeloTabla.setValueAt(dtoSeleccionado.getCantidad(), row, 1);
                    modeloTabla.setValueAt(dtoSeleccionado.getPuntuacion(), row, 2);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona una fila para modificar.");
            }
        });
        contentPanel.add(btnEditar);

        // --- BOTÓN ELIMINAR ---
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setUI(new RoundedButtonUI());
        btnEliminar.setForeground(Color.BLACK); // O Color.WHITE si le pones fondo rojo
        btnEliminar.setBounds(140, startY, 100, 30); // <--- En el segundo rectángulo rojo
        btnEliminar.addActionListener(e -> {
            int row = tablaDonaciones.getSelectedRow();
            if (row != -1) {
                donacionesCargadas.remove(row);
                modeloTabla.removeRow(row);
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona una fila para eliminar.");
            }
        });
        contentPanel.add(btnEliminar);
    }

    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(LABEL_FONT);
        return label;
    }

    private void cargarDonantes() {
        try {
            List<DonanteDTO> donantes = api.obtenerDonantes();
            for (DonanteDTO d : donantes) {
                cmbDonante.addItem(d);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar donantes: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnAgregarDonacionActionPerformed(ActionEvent evt) {
        try {
            // 1. Validar selección de combo
            if (cmbTipo.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un tipo de donación.", "Atención", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 2. Validar campos vacíos (Evita el NumberFormatException feo)
            if (txtCantidad.getText().trim().isEmpty() || txtPuntuacion.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, completa Cantidad y Puntuación.", "Faltan Datos", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int tipo = cmbTipo.getSelectedIndex() + 1; 
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());
            double puntuacion = Double.parseDouble(txtPuntuacion.getText().trim());

            // 3. Validar CANTIDAD
            if (cantidad < 1 || cantidad > 100000) {
                JOptionPane.showMessageDialog(this, 
                    "La cantidad debe ser mayor a 0 y máximo 100.000.", 
                    "Error de Cantidad", 
                    JOptionPane.WARNING_MESSAGE);
                return; // Cortamos la ejecución para que no intente guardar
            }

            // 4. Validar PUNTUACIÓN (Aquí arreglamos el problema del 200)
            if (puntuacion < 1 || puntuacion > 10) {
                JOptionPane.showMessageDialog(this, "La puntuación debe estar entre 1 y 10.", "Error de Puntuación", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 5. Crear DTO (Ponemos 1 en los últimos campos para evitar error de validación 'menor a cero' en Back)
         //-> para que sea parcial. CÓDIGO NUEVO (El arreglo)
            
            DonacionDTO donacion = new DonacionDTO(
                tipo, 
                cantidad, 
                cantidad, // <--- AGREGAR ESTO (El restante nace igual al total)
                puntuacion, 
                0, // nroPedido (asumo que es 0 si es nuevo)
                0  // id (asumo que es 0 si es nuevo)
            );
            
            // 6. Agregar a la lista lógica y a la tabla visual
            donacionesCargadas.add(donacion);
            
            modeloTabla.addRow(new Object[]{
                    cmbTipo.getSelectedItem(),
                    cantidad,
                    puntuacion
            });

            // 7. UX: Limpiar y enfocar para seguir cargando rápido
            cmbTipo.setSelectedIndex(0);
            txtCantidad.setText("");
            txtPuntuacion.setText("");
            cmbTipo.requestFocus(); // Devuelve el foco al combo para la siguiente

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Los campos Cantidad y Puntuación deben ser números válidos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void btnRegistrarActionPerformed(ActionEvent evt) {
        try {
            if (cmbDonante.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un donante.", "Atención", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (donacionesCargadas.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe agregar al menos una donación.", "Atención", JOptionPane.WARNING_MESSAGE);
                return;
            }

            DonanteDTO donante = (DonanteDTO) cmbDonante.getSelectedItem();
            boolean requiereVehiculo = chkVehiculo.isSelected();

            PedidoDonacionDTO dto = new PedidoDonacionDTO(
                donante.getDni(),
                new Date(),
                requiereVehiculo,
                donacionesCargadas
            );

            api.registrarPedidoDeDonacion(dto);

            JOptionPane.showMessageDialog(this, "Pedido registrado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al registrar el pedido: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //boton para eliminar
    
    private void limpiarCampos() {
        cmbTipo.setSelectedIndex(0);
        txtCantidad.setText("");
        txtPuntuacion.setText("");
        chkVehiculo.setSelected(false);
        cmbDonante.setSelectedIndex(-1);
        donacionesCargadas.clear();
        modeloTabla.setRowCount(0);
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
            int w = getWidth(), h = getHeight();
            g2.setColor(DARK_BLUE);
            g2.fillRect(0, 0, w, h);
            g2.setColor(MEDIUM_BLUE);
            g2.fillArc(-w / 2, 10, w * 2, h, 180, -180);
            g2.setColor(PANEL_BACKGROUND);
            g2.fillArc(-w / 2, 60, w * 2, h, 180, -180);
            int titleW = 350, titleH = 40, titleX = (w - titleW) / 2, titleY = 30;
            g2.setColor(Color.WHITE);
            g2.fill(new RoundRectangle2D.Double(titleX, titleY, titleW, titleH, 25, 25));
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(titleText, titleX + (titleW - fm.stringWidth(titleText)) / 2, titleY + ((titleH - fm.getHeight()) / 2) + fm.getAscent());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private class RoundedPanel extends JPanel {
        private static final long serialVersionUID = 1L;

        public RoundedPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private class RoundedButtonUI extends BasicButtonUI {
        @Override
        public void paint(Graphics g, JComponent c) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 25, 25);
            g2.dispose();
            super.paint(g, c);
        }
    }
}

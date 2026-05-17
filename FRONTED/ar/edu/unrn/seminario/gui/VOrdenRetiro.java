package ar.edu.unrn.seminario.gui;

import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.Date;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.util.Objects;
import java.util.List;
import java.util.ArrayList;

import ar.edu.unrn.seminario.dto.*;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.api.*;

public class VOrdenRetiro extends JFrame {

    private static final long serialVersionUID = 1L;
    public static final Color DARK_BLUE = new Color(15, 23, 42);
    public static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    public static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    public static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    public static final Color TEXT_COLOR = Color.WHITE;
    public static final Color FIELD_BACKGROUND = new Color(50, 50, 50);
    public static final Color ACCENT_BLUE = new Color(25, 156, 233);
    public static final Font LABEL_FONT = new Font("Arial", Font.BOLD, 12);

    private JComboBox<String> comboPedidos;
    private JComboBox<VoluntarioDTO> comboVoluntarios;
    private JComboBox<VehiculoDTO> comboVehiculos;
    private List<PedidoDonacionDTO> listaPedidosReal = new ArrayList<>();

    public VOrdenRetiro(IApi api) {
        Objects.requireNonNull(api);
        setTitle("Registrar Orden de Retiro");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        getContentPane().add(mainPanel);

        HeaderPanel header = new HeaderPanel("Registrar Orden de Retiro");
        header.setBounds(0, 0, 700, 100);
        mainPanel.add(header);

        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(null);
        contentPanel.setBounds(30, 80, 640, 370);
        mainPanel.add(contentPanel);

        int startY = 30;
        int spacing = 50;
        int col1X = 50;
        int col2X = 250;
        int fieldWidth = 350;
        int fieldHeight = 30;
        JLabel lPedido = createStyledLabel("Pedido de donación *");
        lPedido.setBounds(col1X, startY, 180, 23);
        contentPanel.add(lPedido);

        comboPedidos = new JComboBox<>();
        comboPedidos.setRenderer(new CustomListRenderer());
        comboPedidos.setBackground(FIELD_BACKGROUND);
        comboPedidos.setForeground(TEXT_COLOR);
        comboPedidos.setBounds(col2X, startY, fieldWidth, fieldHeight);
        contentPanel.add(comboPedidos);

        startY += spacing;

        JLabel lVoluntario = createStyledLabel("Voluntario *");
        lVoluntario.setBounds(col1X, startY, 180, 23);
        contentPanel.add(lVoluntario);

        comboVoluntarios = new JComboBox<>();
        comboVoluntarios.setRenderer(new CustomVoluntarioRenderer());
        comboVoluntarios.setBackground(FIELD_BACKGROUND);
        comboVoluntarios.setForeground(TEXT_COLOR);
        comboVoluntarios.setBounds(col2X, startY, fieldWidth, fieldHeight);
        contentPanel.add(comboVoluntarios);

        startY += spacing;
        JLabel lVehiculo = createStyledLabel("Vehículo");
        lVehiculo.setBounds(col1X, startY, 180, 23);
        contentPanel.add(lVehiculo);

        comboVehiculos = new JComboBox<>();
        comboVehiculos.setRenderer(new CustomVehiculoRenderer());
        comboVehiculos.setBackground(FIELD_BACKGROUND);
        comboVehiculos.setForeground(TEXT_COLOR);
        comboVehiculos.setBounds(col2X, startY, fieldWidth, fieldHeight);
        contentPanel.add(comboVehiculos);

        startY += spacing;
        startY = 320;

        int btnWidth = 120;
        int btnSpacing = 20;

        JButton aceptar = new JButton("Aceptar");
        aceptar.setUI(new RoundedButtonUI());
        aceptar.setForeground(Color.BLACK);
        aceptar.setBounds(col2X, startY, btnWidth, fieldHeight);
        aceptar.addActionListener(e -> registrarOrdenRetiro(api));
        contentPanel.add(aceptar);

        JButton cancelar = new JButton("Cancelar");
        cancelar.setUI(new RoundedButtonUI());
        cancelar.setForeground(Color.BLACK);
        cancelar.setBounds(col2X + btnWidth + btnSpacing, startY, btnWidth, fieldHeight);
        cancelar.addActionListener(e -> dispose());
        contentPanel.add(cancelar);

        cargarDatos(api);
    }
    private void cargarDatos(IApi api) {
        try {
            List<PedidoDonacionDTO> pedidos = api.obtenerPedidosDeDonacionNoAsignados();

            for (PedidoDonacionDTO pedido : pedidos) {
                DonanteDTO d = api.obtenerDonante(pedido.getdniDonante());
                listaPedidosReal.add(pedido);

                comboPedidos.addItem(
                    "Pedido Nº " + pedido.getNroPedido() +
                    " - Donante: " + d.getNombre() + " " + d.getApellido()
                );
            }
            List<VoluntarioDTO> voluntarios = api.obtenerVoluntarios(); //con S para que sea el metodo sin atributos
            for (VoluntarioDTO v : voluntarios) {
                comboVoluntarios.addItem(v);
            }
            comboVehiculos.addItem(null); 
            List<VehiculoDTO> vehiculos = api.obtenerVehiculos();
            for (VehiculoDTO vh : vehiculos) {
                comboVehiculos.addItem(vh);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage());
        }
    }

    private void registrarOrdenRetiro(IApi api) {

        int index = comboPedidos.getSelectedIndex();
        if (index < 0) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un pedido.");
            return;
        }
        //1- recupero datos del combobox
        PedidoDonacionDTO pedido = listaPedidosReal.get(index);
        VoluntarioDTO voluntario = (VoluntarioDTO) comboVoluntarios.getSelectedItem();

        Object seleccionado = comboVehiculos.getSelectedItem();
        VehiculoDTO vehiculo = (seleccionado instanceof VehiculoDTO) ? (VehiculoDTO) seleccionado : null;
        //validacion voluntario valido /*
        if (voluntario == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un voluntario.");
            return;
        }
        //-> NUEVA VALIDACIÓN: Si el vehículo no está activo, no puede salir a la calle
        if (vehiculo != null && !vehiculo.isEstado()) {
            JOptionPane.showMessageDialog(this, 
                "El vehículo con patente " + vehiculo.getPatente() + " está INACTIVO y no puede ser asignado, seleccione otro de la lista.", 
                "Vehículo No Disponible", 
                JOptionPane.WARNING_MESSAGE);
            return; // Cortamos el registro acá
        }
        //nueva validacion para probar que el voluntario tenga vehiculo
        if (pedido.isNeedVehiculoDeCarga() && vehiculo == null) {
            JOptionPane.showMessageDialog(this, 
                "El pedido requiere un vehículo de carga obligatorio.", 
                "Falta Vehículo", 
                JOptionPane.WARNING_MESSAGE);
            return; 
        }
        //nueva validacion para que si no tiene licencia no pueda tener una entrega que necesite vehicu
        if (vehiculo != null && !voluntario.isTieneLicencia()) { // <--- AJUSTA EL NOMBRE DEL MÉTODO
            JOptionPane.showMessageDialog(this, 
                "ERROR GRAVE:\nEl voluntario seleccionado NO TIENE LICENCIA de conducir.\nNo puede asignarle un vehículo.", 
                "Conductor Ilegal", 
                JOptionPane.ERROR_MESSAGE);
            return; // ¡Frena esto inmediatamente!
       }
        
        try {
            Date fechaActual = new Date();
            int ESTADO_PENDIENTE = 0;

            OrdenDeRetiroDTO dto = new OrdenDeRetiroDTO(
                0,
                fechaActual,
                ESTADO_PENDIENTE,
                voluntario.getDNI(),
                pedido.getNroPedido(),
                (vehiculo != null ? vehiculo.getPatente() : null) // <<< SI NO HAY VEHÍCULO, VA NULL
            );

            api.crearOrdenRetiro(dto);

            JOptionPane.showMessageDialog(this,
                "Orden registrada correctamente.\nPedido Nº " + pedido.getNroPedido());

            dispose();

        } catch (DataEmptyException e) {
            JOptionPane.showMessageDialog(this,
                    "El Voluntario y el Pedido de Donacion son requeridos");
            }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error al registrar la orden: " + ex.getMessage());
        }
    }

    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(TEXT_COLOR);
        label.setFont(LABEL_FONT);
        return label;
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
   
    private class RoundedPanel extends JPanel {
        public RoundedPanel() { setOpaque(false); }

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

    private class HeaderPanel extends JPanel {
        private final String titleText;

        public HeaderPanel(String title) {
            this.titleText = title;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setColor(DARK_BLUE);
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setColor(TEXT_COLOR);
            g2.setFont(new Font("Arial", Font.BOLD, 20));
            g2.drawString(titleText, 30, getHeight() / 2 + 5);
            g2.dispose();
        }
    }

    
    private static class RoundedButtonUI extends BasicButtonUI {

        @Override
        public void paint(Graphics g, JComponent c) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            boolean rollover = false;
            if (c instanceof AbstractButton) {
                AbstractButton ab = (AbstractButton) c;
                rollover = ab.isEnabled() && ab.getModel().isRollover();
            }

            if (rollover) {
                g2.setColor(ACCENT_BLUE.brighter());
            } else {
                g2.setColor(Color.WHITE);
            }

            g2.fill(new RoundRectangle2D.Double(0, 0, c.getWidth(), c.getHeight(), 20, 20));
            g2.dispose();

            super.paint(g, c);
        }
    }


    static class CustomListRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                     boolean isSelected, boolean cellHasFocus) {

            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            setBackground(isSelected ? ACCENT_BLUE : FIELD_BACKGROUND);
            setForeground(Color.WHITE);
            return this;
        }
    }

    static class CustomVoluntarioRenderer extends CustomListRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                     boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

            if (value instanceof VoluntarioDTO v) {
                setText(v.getNombre() + " " + v.getApellido());
            }
            return this;
        }
    }

    static class CustomVehiculoRenderer extends CustomListRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                     boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

            if (value == null) {
                setText("Sin vehículo"); // <<< NUEVO TEXTO
            } else if (value instanceof VehiculoDTO v) {
                setText(v.getPatente() + " (" + v.getTipo() + ")");
            }

            return this;
        }
    }

}

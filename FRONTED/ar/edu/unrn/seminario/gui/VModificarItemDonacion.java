package ar.edu.unrn.seminario.gui;

import javax.swing.*;
import java.awt.*;
import ar.edu.unrn.seminario.dto.DonacionDTO;

public class VModificarItemDonacion extends JDialog {

    private boolean guardado = false;
    private DonacionDTO dto;
    private JComboBox<String> cmbTipoEdit;
    private JTextField txtCantidadEdit;
    private JTextField txtPuntuacionEdit;

    // Colores del tema
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    private static final Color TEXT_COLOR = Color.WHITE;

    public VModificarItemDonacion(Frame parent, DonacionDTO dto) {
        super(parent, "Modificar Donación", true); // 'true' = Modal (bloquea la ventana de atrás)
        this.dto = dto;

        setSize(400, 350);
        setLocationRelativeTo(parent);
        setResizable(false);

        JPanel panel = new JPanel(null);
        panel.setBackground(PANEL_BACKGROUND);
        setContentPane(panel);

        // --- TIPO ---
        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setForeground(TEXT_COLOR);
        lblTipo.setBounds(50, 30, 100, 25);
        panel.add(lblTipo);

        String[] tipos = { "Ropa", "Muebles", "Alimentos", "Juguetes", "Electrodomésticos", "Medicamentos",
                "Libros", "Útiles", "Higiene", "Bebés", "Limpieza", "Otro" };
        cmbTipoEdit = new JComboBox<>(tipos);
        // Pre-seleccionamos el item actual (restamos 1 porque el índice arranca en 0)
        if(dto.getTipo() >= 1 && dto.getTipo() <= tipos.length) {
            cmbTipoEdit.setSelectedIndex(dto.getTipo() - 1);
        }
        cmbTipoEdit.setBounds(150, 30, 180, 25);
        panel.add(cmbTipoEdit);

        // --- CANTIDAD ---
        JLabel lblCant = new JLabel("Cantidad:");
        lblCant.setForeground(TEXT_COLOR);
        lblCant.setBounds(50, 80, 100, 25);
        panel.add(lblCant);

        txtCantidadEdit = new JTextField(String.valueOf(dto.getCantidad()));
        txtCantidadEdit.setBounds(150, 80, 180, 25);
        panel.add(txtCantidadEdit);

        // --- PUNTUACIÓN ---
        JLabel lblPunt = new JLabel("Puntuación:");
        lblPunt.setForeground(TEXT_COLOR);
        lblPunt.setBounds(50, 130, 100, 25);
        panel.add(lblPunt);

        txtPuntuacionEdit = new JTextField(String.valueOf(dto.getPuntuacion()));
        txtPuntuacionEdit.setBounds(150, 130, 180, 25);
        panel.add(txtPuntuacionEdit);

        // --- BOTÓN GUARDAR ---
        JButton btnGuardar = new JButton("Guardar Cambios");
        btnGuardar.setBounds(50, 220, 140, 30);
        btnGuardar.setBackground(Color.WHITE);
        btnGuardar.setForeground(Color.BLACK);
        btnGuardar.setFocusPainted(false);
        btnGuardar.addActionListener(e -> guardar());
        panel.add(btnGuardar);

        // --- BOTÓN CANCELAR ---
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(200, 220, 130, 30);
        btnCancelar.setBackground(new Color(220, 53, 69)); // Rojo
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.addActionListener(e -> dispose());
        panel.add(btnCancelar);
    }

    private void guardar() {
        try {
            int cantidad = Integer.parseInt(txtCantidadEdit.getText().trim());
            double puntuacion = Double.parseDouble(txtPuntuacionEdit.getText().trim());

            // Validaciones
            if (cantidad < 1 || cantidad > 100000) {
                JOptionPane.showMessageDialog(this, 
                    "La cantidad debe ser mayor a 0 y máximo 100.000.", 
                    "Error de Cantidad", 
                    JOptionPane.WARNING_MESSAGE);
                return; // Cortamos acá
            }            
            
            if (puntuacion < 1 || puntuacion > 10) {
                JOptionPane.showMessageDialog(this, 
                    "La puntuación debe estar entre 1 y 10.", 
                    "Error de Puntuación", 
                    JOptionPane.ERROR_MESSAGE);
                return; // Cortamos acá
            }

            // Actualizamos el DTO original
            dto.setTipo(cmbTipoEdit.getSelectedIndex() + 1);
            dto.setCantidad(cantidad);
            dto.setPuntuacion(puntuacion);

            guardado = true; // Marcamos bandera de éxito
            dispose(); // Cerramos ventana

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese números válidos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean seGuardaronCambios() {
        return guardado;
    }
}

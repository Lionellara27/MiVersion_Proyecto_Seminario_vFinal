package ar.edu.unrn.seminario.gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.VehiculoDTO;

public class ListaVehiculo extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tabla = new JTable();
    private IApi api;
    private JPanel panelSurBoton;
    private JButton btnSalir;
    private JButton btnActualizarEliminar;
    private JButton btnActualizarActivo;

    private final Object[] titulos = { "Patente", "Tipo", "Estado", "Mantenimiento" };

    private DefaultTableModel modelo = new DefaultTableModel(titulos, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public ListaVehiculo(IApi api) {
        this.api = api;

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setTitle("Lista de Vehículos");
        setSize(813, 538);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(0, 0));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);

        tabla.setFont(new Font("Tahoma", Font.PLAIN, 12));
        tabla.setModel(modelo);
        tabla.getTableHeader().setReorderingAllowed(false);
        JScrollPane scrollPane = new JScrollPane(tabla);
        contentPane.add(scrollPane, BorderLayout.CENTER);

        panelSurBoton = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        contentPane.add(panelSurBoton, BorderLayout.SOUTH);

        btnActualizarActivo = new JButton("Cambiar estado");
        btnActualizarActivo.setForeground(Color.BLACK);
        btnActualizarActivo.setBackground(new Color(128, 255, 128));
        btnActualizarActivo.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnActualizarActivo.addActionListener(e -> actualizarActividad());
        panelSurBoton.add(btnActualizarActivo);

        btnActualizarEliminar = new JButton("Eliminar");
        btnActualizarEliminar.setForeground(Color.BLACK);
        btnActualizarEliminar.setBackground(new Color(0, 128, 255));
        btnActualizarEliminar.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnActualizarEliminar.addActionListener(e -> eliminarVehiculo());
        panelSurBoton.add(btnActualizarEliminar);

        btnSalir = new JButton("Salir");
        btnSalir.setForeground(Color.BLACK);
        btnSalir.setBackground(new Color(255, 0, 0));
        btnSalir.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnSalir.addActionListener(e -> dispose());
        panelSurBoton.add(btnSalir);

        btnActualizarActivo.setEnabled(false);
        btnActualizarEliminar.setEnabled(false);

        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = tabla.getSelectedRow();
                boolean seleccionValida = fila != -1;
                btnActualizarActivo.setEnabled(seleccionValida);
                btnActualizarEliminar.setEnabled(seleccionValida);
            }
        });

        try {
            reloadGrid();
            setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al cargar los vehículos: " + ex.getMessage(),
                    "Error crítico",
                    JOptionPane.ERROR_MESSAGE);
            dispose();
        }
    }

    private void actualizarActividad() {
        try {
            int row = tabla.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                        "Selecciona un vehículo.",
                        "Aviso",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            String patente = (String) tabla.getModel().getValueAt(row, 0);

            int reply = JOptionPane.showConfirmDialog(this,
                    "¿Cambiar estado del vehículo?",
                    "Confirmación",
                    JOptionPane.YES_NO_OPTION);

            if (reply == JOptionPane.YES_OPTION) {
                api.cambiarEstado(patente);
                reloadGrid();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error al actualizar estado: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarVehiculo() {
        try {
            int row = tabla.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                        "Selecciona un vehículo.",
                        "Aviso",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            String patente = (String) tabla.getModel().getValueAt(row, 0);

            boolean enOrden = api.tieneOrdenesActivas(patente);

            String msg = enOrden ?
                    "El vehículo tiene órdenes activas ¿Eliminar igual?" :
                    "¿Eliminar vehículo " + patente + "?";

            int reply = JOptionPane.showConfirmDialog(this, msg, "Confirmación", JOptionPane.YES_NO_OPTION);

            if (reply == JOptionPane.YES_OPTION) {
                api.eliminarVehiculo(patente);
                reloadGrid();
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo eliminar: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void reloadGrid() throws Exception {
        modelo.setRowCount(0);
        btnActualizarActivo.setEnabled(false);
        btnActualizarEliminar.setEnabled(false);

        for (VehiculoDTO v : api.obtenerVehiculos()) {
            modelo.addRow(new Object[]{
                    v.getPatente(),
                    v.getTipo(),
                    v.isEstado() ? "Activo" : "Inactivo",
                    v.isMantenimiento() ? "Si" : "No"
            });
        }
    }
}

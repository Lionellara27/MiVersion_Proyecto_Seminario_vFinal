package ar.edu.unrn.seminario.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.DonanteDTO;

public class ListaDonante extends JFrame {
    private static final long serialVersionUID = 1L;
    private JTable tablaDonantes;
    private DefaultTableModel modeloTabla;
    private JButton btnEliminar, btnCancelar;
    private List<DonanteDTO> listaDonantes;
    private IApi api;

    public ListaDonante(IApi api) {
        super("Lista de Donantes");
        this.api = api;

        try {
            this.listaDonantes = api.obtenerDonantes();

            if (listaDonantes == null || listaDonantes.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No hay donantes registrados.", "Atención", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            setLayout(new BorderLayout());

            String[] columnas = {"Nombre", "Apellido", "DNI", "Email", "Teléfono", "Dirección"};
            modeloTabla = new DefaultTableModel(columnas, 0) {
                private static final long serialVersionUID = 1L;
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            tablaDonantes = new JTable(modeloTabla);
            cargarTabla();

            add(new JScrollPane(tablaDonantes), BorderLayout.CENTER);

            JPanel panelBotones = new JPanel();
            btnEliminar = new JButton("Eliminar");
            btnCancelar = new JButton("Cancelar");

            panelBotones.add(btnEliminar);
            panelBotones.add(btnCancelar);
            add(panelBotones, BorderLayout.SOUTH);

            btnEliminar.addActionListener(e -> eliminarDonanteSeleccionado());
            btnCancelar.addActionListener(e -> dispose());

            setSize(800, 400);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al obtener los donantes:\n" + ex.getMessage(),
                    "Error de conexión", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (DonanteDTO d : listaDonantes) {
            String direccion = d.getDireccion() + " " + d.getNumDirec();
            modeloTabla.addRow(new Object[]{
                    d.getNombre(),
                    d.getApellido(),
                    d.getDni(),
                    d.getEmail(),
                    d.getTelefono(),
                    direccion
            });
        }
    }

    private void eliminarDonanteSeleccionado() {
        int fila = tablaDonantes.getSelectedRow();
        if (fila >= 0) {
            int dni = Integer.parseInt(modeloTabla.getValueAt(fila, 2).toString());
            int confirm = JOptionPane.showConfirmDialog(this,
                    "¿Eliminar donante con DNI " + dni + "?",
                    "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
            	try {
	                api.eliminarDonante(dni);
	                DonanteDTO don = api.obtenerDonante(dni);
	                if(don==null) {
	                	JOptionPane.showMessageDialog(this, "Donante eliminado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
	                }
	                listaDonantes = api.obtenerDonantes();
	                cargarTabla();
            	}catch(SQLException e) {
            		JOptionPane.showMessageDialog(this,
            				"Error al eliminar donante: " + e.getMessage(),
            				"Error", JOptionPane.ERROR_MESSAGE);
            	}
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un donante para eliminar.", "Atención", JOptionPane.WARNING_MESSAGE);
        }
    }
}

package ar.edu.unrn.seminario.gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.BeneficiarioDTO;
// Si tenés excepciones específicas importalas, sino usamos Exception genérica como en Vehiculo
import ar.edu.unrn.seminario.exception.EntidadNoEncontradaException;

public class ListaBeneficiario extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tabla = new JTable();
    private IApi api;
    private JPanel panelSurBoton;
    
    // Botones
    private JButton btnSalir;
    private JButton btnEliminar;
    private JButton btnCambiarEstado;

    // Columnas adaptadas a Beneficiario
    private final Object[] titulos = { "ID", "Nombre", "Tipo", "DNI/CUIT", "Teléfono", "Estado" };

    private DefaultTableModel modelo = new DefaultTableModel(titulos, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public ListaBeneficiario(IApi api) {
        this.api = api;

        setDefaultCloseOperation(DISPOSE_ON_CLOSE); // Cierra solo esta ventana
        setTitle("Listado de Beneficiarios");
        setSize(900, 600); // Un poco más ancha para que entren bien las columnas
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(0, 0));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);

        // --- TABLA ---
        tabla.setFont(new Font("Tahoma", Font.PLAIN, 12));
        tabla.setModel(modelo);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.setRowHeight(25); // Altura de filas cómoda
        
        JScrollPane scrollPane = new JScrollPane(tabla);
        contentPane.add(scrollPane, BorderLayout.CENTER);

        // --- PANEL DE BOTONES (SUR) ---
        panelSurBoton = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        contentPane.add(panelSurBoton, BorderLayout.SOUTH);

        // 1. Botón Cambiar Estado (Verde)
        btnCambiarEstado = new JButton("Cambiar estado");
        btnCambiarEstado.setForeground(Color.BLACK);
        btnCambiarEstado.setBackground(new Color(128, 255, 128)); // Verde clarito
        btnCambiarEstado.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnCambiarEstado.addActionListener(e -> actualizarEstado());
        panelSurBoton.add(btnCambiarEstado);

        // 2. Botón Eliminar (Azul)
        btnEliminar = new JButton("Eliminar");
        btnEliminar.setForeground(Color.BLACK);
        btnEliminar.setBackground(new Color(0, 128, 255)); // Azul
        btnEliminar.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnEliminar.addActionListener(e -> eliminarBeneficiario());
        panelSurBoton.add(btnEliminar);

        // 3. Botón Salir (Rojo)
        btnSalir = new JButton("Salir");
        btnSalir.setForeground(Color.BLACK);
        btnSalir.setBackground(new Color(255, 0, 0)); // Rojo
        btnSalir.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnSalir.addActionListener(e -> dispose());
        panelSurBoton.add(btnSalir);

        // Estado inicial de botones: Deshabilitados hasta que seleccionen algo
        btnCambiarEstado.setEnabled(false);
        btnEliminar.setEnabled(false);

        // Listener para habilitar botones al hacer click en la tabla
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = tabla.getSelectedRow();
                boolean seleccionValida = fila != -1;
                btnCambiarEstado.setEnabled(seleccionValida);
                btnEliminar.setEnabled(seleccionValida);
            }
        });

        // Cargar datos iniciales
        try {
            reloadGrid();
            setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al cargar los beneficiarios: " + ex.getMessage(),
                    "Error crítico",
                    JOptionPane.ERROR_MESSAGE);
            dispose();
        }
    }

    // --- MÉTODOS DE ACCIÓN ---

    private void actualizarEstado() {
        try {
            int row = tabla.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona un beneficiario.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Obtenemos ID y Nombre de la tabla
            int id = Integer.parseInt(modelo.getValueAt(row, 0).toString());
            String nombre = modelo.getValueAt(row, 1).toString();
            String estadoActual = modelo.getValueAt(row, 5).toString(); // Columna 5 es "Estado"
            
            boolean esActivo = estadoActual.equals("Activo");
            String accion = esActivo ? "DESACTIVAR" : "ACTIVAR";

            int reply = JOptionPane.showConfirmDialog(this,
                    "¿Desea " + accion + " al beneficiario '" + nombre + "'?",
                    "Confirmación",
                    JOptionPane.YES_NO_OPTION);

            if (reply == JOptionPane.YES_OPTION) {
                if (esActivo) {
                    api.desactivarBeneficiario(id);
                } else {
                    api.activarBeneficiario(id);
                }
                reloadGrid();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar estado: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarBeneficiario() {
        try {
            int row = tabla.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona un beneficiario.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int id = Integer.parseInt(modelo.getValueAt(row, 0).toString());
            String nombre = modelo.getValueAt(row, 1).toString();

            // Mensaje de confirmación simple (igual que en tu ejemplo de Vehículo)
            int reply = JOptionPane.showConfirmDialog(this, 
                    "¿Eliminar beneficiario '" + nombre + "'?\nEsta acción no se puede deshacer.", 
                    "Confirmación", JOptionPane.YES_NO_OPTION);

            if (reply == JOptionPane.YES_OPTION) {
                api.eliminarBeneficiario(id);
                reloadGrid();
                JOptionPane.showMessageDialog(this, "Beneficiario eliminado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (EntidadNoEncontradaException ex) {
            JOptionPane.showMessageDialog(this, "El beneficiario ya no existe.", "Aviso", JOptionPane.WARNING_MESSAGE);
            try { reloadGrid(); } catch (Exception e) {} // Recargamos por si acaso
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "No se pudo eliminar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // --- RECARGAR TABLA ---
    private void reloadGrid() throws Exception {
        modelo.setRowCount(0); // Limpiar tabla
        
        // Deshabilitar botones hasta nueva selección
        btnCambiarEstado.setEnabled(false);
        btnEliminar.setEnabled(false);

        // Llenar con datos frescos
        for (BeneficiarioDTO b : api.obtenerTodosLosBeneficiarios()) {
            modelo.addRow(new Object[]{
                    b.getId(),
                    b.getNombre(),
                    b.getTipo(),
                    b.getDniCuit(),
                    b.getTelefono(),
                    b.isActivo() ? "Activo" : "Inactivo"
            });
        }
    }
}
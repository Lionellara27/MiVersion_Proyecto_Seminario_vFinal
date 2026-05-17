package ar.edu.unrn.seminario.gui;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

import ar.edu.unrn.seminario.api.PersistenceApi;
import ar.edu.unrn.seminario.dto.VoluntarioDTO;
import ar.edu.unrn.seminario.exception.EntidadNoEncontradaException;
import ar.edu.unrn.seminario.exception.ErrorDeConexionException;
import ar.edu.unrn.seminario.api.IApi;
public class ListaVoluntarios extends JFrame {

    private static final long serialVersionUID = 1L;

    private IApi api;
    private JTable tablaVoluntarios;
    private DefaultTableModel modeloTabla;
    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);

    public ListaVoluntarios(IApi api) {
        this.api = api;

        setTitle("Lista de Voluntarios");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(null);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(mainPanel);

        HeaderPanel header = new HeaderPanel("Lista de Voluntarios");
        header.setBounds(0, 0, 800, 100);
        mainPanel.add(header);

        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(null);
        contentPanel.setBounds(30, 80, 740, 470);
        mainPanel.add(contentPanel);

    
        modeloTabla = new DefaultTableModel(new Object[]{"DNI", "Nombre", "Apellido", "Licencia Vigente"}, 0);
        tablaVoluntarios = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tablaVoluntarios);
        scroll.setBounds(40, 100, 660, 300);
        contentPanel.add(scroll);

       
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setUI(new RoundedButtonUI());
        btnEliminar.setBounds(440, 420, 120, 35);
        btnEliminar.addActionListener(this::eliminarVoluntarioActionPerformed);
        contentPanel.add(btnEliminar);

        JButton btnSalir = new JButton("Cerrar");
        btnSalir.setUI(new RoundedButtonUI());
        btnSalir.setBounds(580, 420, 120, 35);
        btnSalir.addActionListener(e -> dispose());
        contentPanel.add(btnSalir);

        cargarVoluntarios();
        setVisible(true);
    }
    
    //update acaa
    private void eliminarVoluntarioActionPerformed(ActionEvent evt) {
        int fila = tablaVoluntarios.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un voluntario para eliminar.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int dni = Integer.parseInt(modeloTabla.getValueAt(fila, 0).toString());
        int confirm = JOptionPane.showConfirmDialog(this, 
                "¿Está seguro que desea eliminar al voluntario?", 
                "Confirmación", 
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                api.eliminarVoluntario(dni); // <-- AHORA este ya debe borrar primero la licencia
                JOptionPane.showMessageDialog(this, "Voluntario eliminado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarVoluntarios();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cargarVoluntarios() {
        try {
            modeloTabla.setRowCount(0);
            // Si esto falla, salta directamente al catch correspondiente
            List<VoluntarioDTO> listaTotal = api.obtenerVoluntarios();     
            List<VoluntarioDTO> listaConLicencia = api.VoluntariosConLicencias();

            for (VoluntarioDTO v : listaTotal) {
                boolean tieneLicencia = listaConLicencia.stream()
                        .anyMatch(lic -> lic.getDNI() == v.getDNI());
                String valorLicencia = tieneLicencia ? "Sí" : "No";
                modeloTabla.addRow(new Object[]{v.getDNI(), v.getNombre(), v.getApellido(), valorLicencia});
            }

        } catch (EntidadNoEncontradaException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Aviso", JOptionPane.INFORMATION_MESSAGE);   // Este es un aviso x eso el color
        } catch (ErrorDeConexionException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error de Conexión", JOptionPane.ERROR_MESSAGE); // Este es un error x eso rojo

        } catch (Exception e) {
            e.printStackTrace(); //por las deudas de otro error 
            JOptionPane.showMessageDialog(this, "Error inesperado: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    
    private class HeaderPanel extends JPanel {
        private final String title;

        public HeaderPanel(String title) {
            this.title = title;
            setOpaque(false);
        }
//
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            g2.setColor(DARK_BLUE);
            g2.fillRect(0, 0, w, h);
            g2.setColor(MEDIUM_BLUE);
            g2.fillArc(-w / 2, 20, w * 2, h, 180, -180);
            g2.setColor(PANEL_BACKGROUND);
            g2.fillArc(-w / 2, 70, w * 2, h, 180, -180);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, 20));
            FontMetrics fm = g2.getFontMetrics();
            int textX = (w - fm.stringWidth(title)) / 2;
            int textY = h / 2 + fm.getAscent() / 2;
            g2.drawString(title, textX, textY);
            g2.dispose();
        }
    }
    //
    private class RoundedPanel extends JPanel {
        public RoundedPanel() {
            setOpaque(false);
        }
//
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            g2.dispose();
        }
    }
//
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

package ar.edu.unrn.seminario.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VDetalleVisita extends JDialog {

    public VDetalleVisita(Frame parent, String observaciones) {
        super(parent, "Detalle de lo Retirado", true); // Modal
        setSize(400, 350); // Un poco más chica porque tiene menos datos
        setLocationRelativeTo(parent);
        
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(10, 14, 25)); // Tu color oscuro
        setContentPane(panel);

        // --- TÍTULO ---
        JLabel lblTitulo = new JLabel("Ítems Retirados en esta Visita", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        panel.add(lblTitulo, BorderLayout.NORTH);

        // --- TABLA (Solo Lectura) ---
        // En el detalle de visita solo guardamos Cantidad y Tipo, no puntuación.
        String[] columnas = {"Cantidad", "Tipo de Ítem"};
        
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // --- LA MAGIA DEL PARSER (EL TRADUCTOR) ---
        // El texto viene así: "Comentario del usuario [Retiró: 50 Ropa, 10 Muebles]"
        
        cargarDatosEnTabla(observaciones, modelo);

        JTable tabla = new JTable(modelo);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);

        // --- VISUALIZAR EL COMENTARIO ORIGINAL (Opcional pero útil) ---
        // Mostramos la parte del texto que NO es el detalle (ej: "Vino con camión")
        String comentarioPuro = obtenerComentarioLimpio(observaciones);
        if (!comentarioPuro.isEmpty()) {
            JLabel lblObs = new JLabel("Nota: " + comentarioPuro);
            lblObs.setForeground(Color.LIGHT_GRAY);
            lblObs.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            panel.add(lblObs, BorderLayout.SOUTH); // Lo ponemos abajo
        }
        
        // --- BOTÓN CERRAR (Lo agrego al panel sur junto con el label si querés, o separado) ---
        // Para simplificar, uso un panel sur compuesto
        JPanel panelSur = new JPanel(new BorderLayout());
        panelSur.setOpaque(false);
        if (!comentarioPuro.isEmpty()) {
             JLabel lblNota = new JLabel(" Nota: " + comentarioPuro);
             lblNota.setForeground(Color.GRAY);
             panelSur.add(lblNota, BorderLayout.NORTH);
        }
        
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBackground(Color.WHITE);
        btnCerrar.setForeground(Color.BLACK);
        btnCerrar.addActionListener(e -> dispose());
        
        JPanel btnPanel = new JPanel(); // Panel wrapper para centrar el botón
        btnPanel.setOpaque(false);
        btnPanel.add(btnCerrar);
        
        panelSur.add(btnPanel, BorderLayout.SOUTH);
        panel.add(panelSur, BorderLayout.SOUTH);
    }

    // --- MÉTODOS PRIVADOS DE LÓGICA ---

    private void cargarDatosEnTabla(String texto, DefaultTableModel modelo) {
        String marcadorInicio = "[Retiró:";
        String marcadorFin = "]";

        if (texto != null && texto.contains(marcadorInicio)) {
            try {
                // 1. Cortamos lo que está adentro de los corchetes
                int inicio = texto.indexOf(marcadorInicio) + marcadorInicio.length();
                int fin = texto.lastIndexOf(marcadorFin);
                
                if (fin > inicio) {
                    String contenido = texto.substring(inicio, fin).trim(); 
                    // contenido ahora es: "50 Ropa, 10 Muebles"

                    // 2. Separamos por comas (cada ítem)
                    String[] items = contenido.split(",");

                    for (String item : items) {
                        item = item.trim(); // "50 Ropa"
                        
                        // 3. Separamos el número del nombre (por el primer espacio)
                        // split(" ", 2) significa: partime en 2 pedazos usando el primer espacio que encuentres
                        String[] partes = item.split(" ", 2);
                        
                        if (partes.length == 2) {
                            String cantidad = partes[0];
                            String nombre = partes[1];
                            modelo.addRow(new Object[]{cantidad, nombre});
                        }
                    }
                }
            } catch (Exception e) {
                System.err.println("Error al parsear el detalle de visita: " + e.getMessage());
                // Si falla, no explota, simplemente muestra la tabla vacía.
            }
        } else {
            // Caso: Es una visita vieja o sin detalle automático
            modelo.addRow(new Object[]{"-", "Sin detalle registrado"});
        }
    }

    private String obtenerComentarioLimpio(String texto) {
        if (texto == null) return "";
        if (texto.contains("[Retiró:")) {
            return texto.substring(0, texto.indexOf("[Retiró:")).trim();
        }
        return texto;
    }
}
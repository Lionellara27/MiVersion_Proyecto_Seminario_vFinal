package ar.edu.unrn.seminario.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import ar.edu.unrn.seminario.dto.DonacionDTO;

public class VDetallePedidoDonacion extends JDialog {

    public VDetallePedidoDonacion(Frame parent, List<DonacionDTO> items) {
        super(parent, "Detalle del Pedido", true); // Modal
        setSize(500, 400);
        setLocationRelativeTo(parent);
        
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(10, 14, 25)); // Tu color de fondo oscuro
        setContentPane(panel);

        // --- TÍTULO ---
        JLabel lblTitulo = new JLabel("Ítems del Pedido", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        panel.add(lblTitulo, BorderLayout.NORTH);

        // --- TABLA DE ÍTEMS (Solo Lectura) ---
        String[] columnas = {"Tipo", "Cantidad", "Puntuación"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Bloqueamos la edición
            }
        };

        // Arrays para traducir el número de tipo a texto
        String[] nombresTipos = { "Ropa", "Muebles", "Alimentos", "Juguetes", "Electrodomésticos", "Medicamentos", 
                                  "Libros", "Útiles", "Higiene", "Bebés", "Limpieza", "Otro" };
        
        // Llenamos la tabla con los datos que recibimos
        if (items != null) {
            for (DonacionDTO d : items) {
                // Traducimos el int 'tipo' a String. Si está fuera de rango, mostramos "Otro"
                String nombreTipo = (d.getTipo() >= 1 && d.getTipo() <= nombresTipos.length) 
                                    ? nombresTipos[d.getTipo()-1] 
                                    : "Otro";
                
                modelo.addRow(new Object[]{ nombreTipo, d.getCantidad(), d.getPuntuacion() });
            }
        }

        JTable tabla = new JTable(modelo);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);

        // --- BOTÓN CERRAR ---
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBackground(Color.WHITE);
        btnCerrar.setForeground(Color.BLACK);
        btnCerrar.setFocusPainted(false);
        btnCerrar.addActionListener(e -> dispose());
        
        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        btnPanel.add(btnCerrar);
        panel.add(btnPanel, BorderLayout.SOUTH);
    }
}
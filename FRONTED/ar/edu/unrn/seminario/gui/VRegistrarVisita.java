package ar.edu.unrn.seminario.gui;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.awt.geom.RoundRectangle2D;
import java.sql.SQLException;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableModel;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.DonacionDTO;
import ar.edu.unrn.seminario.dto.DonanteDTO;
import ar.edu.unrn.seminario.dto.OrdenDeRetiroDTO;
import ar.edu.unrn.seminario.dto.PedidoDonacionDTO;
import ar.edu.unrn.seminario.dto.VisitaDTO;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.exception.EntidadNoEncontradaException;

public class VRegistrarVisita extends JFrame {

    private Consumer<VisitaDTO> callback;
    private static final long serialVersionUID = 1L;

    // Colores (Mantenemos tu estilo)
    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);

    private JComboBox<OrdenItem> cmbNroOrden; // Usamos un objeto wrapper para guardar el ID real
    private JCheckBox chkTerminada;
    private JTextField txtObservaciones;
    private JTable tablaItems; // <--- LA NUEVA TABLA
    private DefaultTableModel modeloTabla;
    
    // Lista temporal para saber qué estamos editando
    private List<DonacionDTO> donacionesActuales = new ArrayList<>();

    private IApi api;

    public VRegistrarVisita(IApi api, Consumer<VisitaDTO> callback) {
        this.api = api;
        this.callback = callback;

        //
        tablaItems = new JTable(modeloTabla);
        tablaItems.putClientProperty("terminateEditOnFocusLost", Boolean.TRUE);
        tablaItems.setRowHeight(25);
        
        //
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setTitle("Registrar Visita y Retiro");
        setSize(600, 600); // Agrandamos un poco para que entre la tabla
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(mainPanel);

        HeaderPanel header = new HeaderPanel("Registrar Visita");
        header.setBounds(0, 0, 600, 100);
        mainPanel.add(header);

        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(null);
        contentPanel.setBounds(30, 90, 540, 450);
        mainPanel.add(contentPanel);

        int y_start = 30;
        int y_gap = 40;
        int label_x = 20;
        int field_x = 140;
        int width = 350;
        int height = 30;

        // 1. Selector de Orden
        JLabel labelNroOrden = new JLabel("Seleccionar Orden:");
        labelNroOrden.setBounds(label_x, y_start, 120, height);
        labelNroOrden.setForeground(Color.WHITE);
        contentPanel.add(labelNroOrden);

        cmbNroOrden = new JComboBox<>();
        cmbNroOrden.setBounds(field_x, y_start, width, height);
        // Al seleccionar una orden, cargamos la tabla
        cmbNroOrden.addActionListener(e -> cargarItemsDeLaOrden()); 
        contentPanel.add(cmbNroOrden);
        
        y_start += y_gap;

     // 2. Observaciones
        JLabel labelObs = new JLabel("Observaciones:");
        labelObs.setBounds(label_x, y_start, 120, height);
        labelObs.setForeground(Color.WHITE);
        contentPanel.add(labelObs);

        txtObservaciones = new JTextField();
        txtObservaciones.setBounds(field_x, y_start, width, height);
        
        // 👇 FILTRO DE SEGURIDAD: No permite escribir más de 150 caracteres
        txtObservaciones.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                if (txtObservaciones.getText().length() >= 150) {
                    evt.consume(); // Anula la tecla presionada
                    java.awt.Toolkit.getDefaultToolkit().beep(); // Avisa con un sonido
                }
            }
        });
        
        contentPanel.add(txtObservaciones);
        
        y_start += y_gap;

        // 3. LA TABLA DE ÍTEMS 
        JLabel labelTabla = new JLabel("Indique cuánto retira de cada ítem:");
        labelTabla.setBounds(label_x, y_start, 300, 20);
        labelTabla.setForeground(Color.CYAN);
        contentPanel.add(labelTabla);
        
        y_start += 25;

        // Modelo de tabla: Las primeras columnas son solo lectura, la última es editable
        modeloTabla = new DefaultTableModel(new Object[]{"ID", "Tipo", "Total Orig.", "Disponible", "A RETIRAR"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4; // Solo la columna "A RETIRAR" es editable
            }
        };

        tablaItems = new JTable(modeloTabla);
        tablaItems.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(tablaItems);
        scrollPane.setBounds(label_x, y_start, 500, 150);
        contentPanel.add(scrollPane);

        y_start += 170;

        // 4. Checkbox de Finalizada
        chkTerminada = new JCheckBox("Marcar Orden como COMPLETADA");
        chkTerminada.setBounds(label_x, y_start, 300, 25);
        chkTerminada.setForeground(Color.WHITE);
        chkTerminada.setOpaque(false);
        // Tip: Podríamos deshabilitar esto y que se marque solo si retira todo, 
        // pero dejémoslo manual por ahora para dar flexibilidad.
        contentPanel.add(chkTerminada);
        
        y_start += 50;

        // Botones
        JButton btnAgregar = new JButton("Confirmar Retiro");
        btnAgregar.setUI(new RoundedButtonUI());
        btnAgregar.setForeground(Color.BLACK);
        btnAgregar.setBounds(100, y_start, 160, 35);
        contentPanel.add(btnAgregar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setUI(new RoundedButtonUI());
        btnCancelar.setForeground(Color.BLACK);
        btnCancelar.setBounds(280, y_start, 160, 35);
        contentPanel.add(btnCancelar);
        btnCancelar.addActionListener(e -> dispose());

        // Cargar datos iniciales
        cargarOrdenesNoFinalizadas();

        // ACCIÓN DEL BOTÓN REGISTRAR
        btnAgregar.addActionListener(e -> procesarRegistro());
    }

    // --- MÉTODOS DE LÓGICA ---

    private void cargarOrdenesNoFinalizadas() {
        cmbNroOrden.removeAllItems();
        try {
            List<OrdenDeRetiroDTO> ordenes = api.obtenerOrdenesNoFinalizadas();
            for (OrdenDeRetiroDTO orden : ordenes) {
                PedidoDonacionDTO pedido = api.obtenerPedidoDeDonacion(orden.getPedidoId());
                DonanteDTO donante = api.obtenerDonante(pedido.getdniDonante());
                
                // Usamos una clase interna para guardar el objeto completo en el combo
                cmbNroOrden.addItem(new OrdenItem(orden, donante));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void cargarItemsDeLaOrden() {
        // Limpiamos la tabla
        modeloTabla.setRowCount(0);
        donacionesActuales.clear();

        OrdenItem itemSeleccionado = (OrdenItem) cmbNroOrden.getSelectedItem();
        if (itemSeleccionado == null) return;

        try {
            // Buscamos las donaciones de ese pedido
            // NOTA: Acá necesitarás un método en tu API que traiga donaciones por ID de Pedido
            // Si no lo tenés, decime y lo hacemos. Asumo que es algo como 'obtenerDonacionesDelPedido'
            List<DonacionDTO> donaciones = api.obtenerDonacionesPorPedido(itemSeleccionado.orden.getPedidoId());
            
            this.donacionesActuales = donaciones;

            for (DonacionDTO d : donaciones) {
                // Solo mostramos si queda algo por retirar
                if (d.getCantidadRestante() > 0) {
                    modeloTabla.addRow(new Object[]{
                        d.getId(),
                        obtenerNombreTipo(d.getTipo()), // Método helper para texto
                        d.getCantidad(),
                        d.getCantidadRestante(), // <--- ESTO ES LO IMPORTANTE
                        0 // Por defecto retira 0
                    });
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar ítems: " + e.getMessage());
        }
    }

    private void procesarRegistro() {
        if (cmbNroOrden.getSelectedItem() == null) return;
        
        OrdenItem item = (OrdenItem) cmbNroOrden.getSelectedItem();
        int nroOrden = item.orden.getnOrden();
        String obs = txtObservaciones.getText();
        //verificacion para no romper
        txtObservaciones.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                // Límite de 150 caracteres (para dejar 100 libres al sistema)
                if (txtObservaciones.getText().length() >= 150) {
                    evt.consume(); // Esto "se come" la tecla para que no se escriba
                    java.awt.Toolkit.getDefaultToolkit().beep(); // Ruidito de aviso
                }
            }
        });
        
        boolean terminada = chkTerminada.isSelected();

        // 1. BLINDAJE: Detenemos la edición para asegurar que tome el último número
        if (tablaItems.isEditing()) {
            tablaItems.getCellEditor().stopCellEditing();
        }

        StringBuilder detalleRetiro = new StringBuilder();
        boolean seLlevoAlgo = false;

        try {
            // --- FASE 1: RESTAR STOCK ---
            for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                
                // Leemos la cantidad
                Object valorRaw = modeloTabla.getValueAt(i, 4); 
                int cantidad = 0;

                if (valorRaw != null) {
                    try {
                        String texto = valorRaw.toString().trim();
                        if (!texto.isEmpty()) {
                            cantidad = Integer.parseInt(texto);
                        }
                    } catch (NumberFormatException e) {
                        cantidad = 0; 
                    }
                }

                if (cantidad > 0) {
                    // ID real de la donación
                    Object valorId = modeloTabla.getValueAt(i, 0);
                    Long idDonacion = Long.parseLong(valorId.toString());

                    // LLAMADA A LA API (Resta en Base de Datos)
                    api.registrarRetiroParcial(idDonacion, cantidad);

                    // Armado del texto
                    String tipo = modeloTabla.getValueAt(i, 1).toString();
                    if (!seLlevoAlgo) {
                        detalleRetiro.append(" [Retiró: ");
                    } else {
                        detalleRetiro.append(", ");
                    }
                    detalleRetiro.append(cantidad).append(" ").append(tipo);
                    seLlevoAlgo = true;
                }
            }

            // --- FASE 2: GUARDAR LA VISITA ---
            if (seLlevoAlgo) {
                detalleRetiro.append("]");
            }

            String obsFinal = obs;
            if (seLlevoAlgo) {
                obsFinal += detalleRetiro.toString();
            }

            // 👇👇👇 EL SALVAVIDAS: CORTAMOS EL TEXTO SI ES MUY LARGO 👇👇👇
            // Esto evita que la base de datos rechace la visita por "texto muy largo"
            if (obsFinal.length() > 250) {
                obsFinal = obsFinal.substring(0, 245) + "..."; 
            }
            // 👆👆👆 FIN DEL ARREGLO 👆👆👆

            VisitaDTO visita = new VisitaDTO(nroOrden, obsFinal, terminada);
            
            // Ahora sí, guardamos la visita sin miedo
            api.registrarVisita(visita);
            
            if (terminada) {
                api.marcarOrdenComoFinalizada(nroOrden);
            }

            JOptionPane.showMessageDialog(this, "¡Retiro registrado con éxito!");
            if (callback != null) callback.accept(visita);
            dispose();

        } catch (Exception ex) {
            // Si algo falla (ej: stock insuficiente), mostramos alerta y recargamos
            ex.printStackTrace(); // Para que lo veas en consola por las dudas
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Atención", JOptionPane.WARNING_MESSAGE);
            cargarItemsDeLaOrden(); 
        }
    }
    
    // Helper para mostrar nombres lindos en vez de números
    private String obtenerNombreTipo(int tipo) {
        switch(tipo) {
            case 1: return "Ropa";
            case 2: return "Muebles";
            case 3: return "Alimentos";
            case 4: return "Juguetes";
            case 5: return "Electrodomésticos";
            case 6: return "Medicamentos";
            case 7: return "Libros";
            case 8: return "Útiles";
            case 9: return "Higiene";
            case 10: return "Bebés";
            case 11: return "Limpieza";
            case 12: return "Otro";
            default: return "Otro";
        }
    }
    // Clase wrapper para el ComboBox (para que se vea lindo el texto)
    private class OrdenItem {
        OrdenDeRetiroDTO orden;
        DonanteDTO donante;
        
        public OrdenItem(OrdenDeRetiroDTO o, DonanteDTO d) {
            this.orden = o;
            this.donante = d;
        }
        
        @Override
        public String toString() {
            return "Orden #" + orden.getnOrden() + " - " + donante.getNombre() + " " + donante.getApellido();
        }
    }

    // --- TUS CLASES DE ESTILO (HeaderPanel, RoundedPanel, etc.) SE MANTIENEN IGUAL ABAJO ---
    // (Copia y pega tus clases internas HeaderPanel, RoundedPanel, RoundedButtonUI aquí)
    private class HeaderPanel extends JPanel {
    	// ... TU CODIGO ...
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
            int w = getWidth();
            int h = getHeight();
            g2.setColor(DARK_BLUE);
            g2.fillRect(0, 0, w, h);
            g2.setColor(MEDIUM_BLUE);
            g2.fillArc(-w / 2, 30, w * 2, h, 180, -180);
            g2.setColor(PANEL_BACKGROUND);
            g2.fillArc(-w / 2, 85, w * 2, h, 180, -180);

            int titleArc = 25;
            int titleW = 200;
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
            super.paintComponent(g);
        }
    }

    private class RoundedPanel extends JPanel {
    	// ... TU CODIGO ...
        private static final long serialVersionUID = 1L;
        private int arc = 30;
        public RoundedPanel() { setOpaque(false); }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private class RoundedButtonUI extends BasicButtonUI {
    	// ... TU CODIGO ...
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

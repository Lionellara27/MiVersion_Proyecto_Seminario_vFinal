package ar.edu.unrn.seminario.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Objects;


import ar.edu.unrn.seminario.dto.OrdenEntregaDTO;
import ar.edu.unrn.seminario.api.IApi; 
import ar.edu.unrn.seminario.dto.ArticuloDTO;
import ar.edu.unrn.seminario.dto.BeneficiarioDTO;
import ar.edu.unrn.seminario.dto.VehiculoDTO;
import ar.edu.unrn.seminario.dto.VoluntarioDTO;

public class VCrearOrdenEntrega extends JFrame {

    private static final long serialVersionUID = 1L;
    private IApi api;
    private DefaultTableModel modeloTabla;
    private JTable tablaItems;
    
    //CAMBIAMOS A TIPOS DTO 
    private JComboBox<BeneficiarioDTO> comboBeneficiario; 
    private JTextField txtDireccion;
    private JTextField txtTelefono;
    
    private JComboBox<VoluntarioDTO> comboVoluntario;
    private JCheckBox chkRequiereVehiculo;
    private JComboBox<VehiculoDTO> comboVehiculo;
    
    //private JComboBox<String> comboArticulos;
    
    private JComboBox<ArticuloDTO> comboArticulos;
    
    private JSpinner spinnerCantidad;
    private JTextArea txtObservaciones;

    public VCrearOrdenEntrega(IApi api) {
        this.api = api;
        setTitle("Nueva Orden de Entrega");
        setSize(950, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(Color.decode("#0d1117"));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(mainPanel);

     //DATOS DE LOGÍSTICA ---
        JPanel panelLogistica = new JPanel(new GridBagLayout());
        panelLogistica.setBackground(Color.decode("#161b22")); 
        panelLogistica.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.WHITE), " Datos de la Entrega ", 0, 0, 
                new Font("Segoe UI", Font.BOLD, 14), Color.WHITE));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        //Beneficiario (Ocupa todo el ancho) ---
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.0; // Label fijo
        panelLogistica.add(crearLabel("Beneficiario:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0; // Ocupa todo el resto
        gbc.gridwidth = 3; // Se expande hasta el final
        comboBeneficiario = new JComboBox<>();
        comboBeneficiario.addActionListener(e -> autocompletarDatosBeneficiario()); 
        panelLogistica.add(comboBeneficiario, gbc);

        //FILA 1: Dirección (Achicado) y Teléfono (Agrandado) ---
        gbc.gridwidth = 1; // Reseteamos ancho para volver a columnas individuales
        
        //Label Dirección
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.0;
        panelLogistica.add(crearLabel("Dirección:"), gbc);
        
        //Campo Dirección (AHORA MÁS CHICO: 0.3)
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.3; 
        txtDireccion = new JTextField();
        txtDireccion.setEditable(false);
        panelLogistica.add(txtDireccion, gbc);

        //Label Teléfono
        gbc.gridx = 2; gbc.gridy = 1; gbc.weightx = 0.0;
        panelLogistica.add(crearLabel("Teléfono:"), gbc);
        
        //Campo Teléfono 
        gbc.gridx = 3; gbc.gridy = 1; gbc.weightx = 0.7;
        txtTelefono = new JTextField();
        txtTelefono.setEditable(false);
        panelLogistica.add(txtTelefono, gbc);

        //FILA 2:
        
        //Label Voluntario
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.0;
        panelLogistica.add(crearLabel("Voluntario:"), gbc);
        
        //Combo Voluntario
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 0.3;
        comboVoluntario = new JComboBox<>();
        panelLogistica.add(comboVoluntario, gbc);

        //Checkbox Vehículo
        gbc.gridx = 2; gbc.gridy = 2; gbc.weightx = 0.0;
        chkRequiereVehiculo = new JCheckBox("¿Usa Vehículo?");
        chkRequiereVehiculo.setForeground(Color.WHITE);
        chkRequiereVehiculo.setOpaque(false);
        chkRequiereVehiculo.setFocusPainted(false);
        chkRequiereVehiculo.addActionListener(e -> toggleVehiculo());
        panelLogistica.add(chkRequiereVehiculo, gbc);

        //Combo Vehículo 
        gbc.gridx = 3; gbc.gridy = 2; gbc.weightx = 0.7;
        comboVehiculo = new JComboBox<>();
        comboVehiculo.setEnabled(false);
        
        comboVehiculo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof VehiculoDTO) {
                    VehiculoDTO v = (VehiculoDTO) value;
                    setText(v.getPatente() + " (" + v.getTipo() + ")");
                } else if (value == null) {
                    setText("- Seleccionar Vehículo -");
                }
                if (isSelected) {
                    setBackground(Color.decode("#259ce9"));
                    setForeground(Color.WHITE);
                } else {
                    setBackground(Color.decode("#161b22"));
                    setForeground(Color.WHITE);
                }
                return this;
            }
        });
        
        panelLogistica.add(comboVehiculo, gbc);
        
        mainPanel.add(panelLogistica, BorderLayout.NORTH);

        //SECCIÓN CENTRAL: ARMADO DE PEDIDO 
        JPanel panelCentral = new JPanel(new BorderLayout(10, 10));
        panelCentral.setOpaque(false);

        JPanel panelAgregar = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panelAgregar.setBackground(Color.decode("#21262d"));
        panelAgregar.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        
        panelAgregar.add(crearLabel("Artículo:"));

        comboArticulos = new JComboBox<>();
        comboArticulos.setPreferredSize(new Dimension(300, 30)); // Un poco más ancho
        
        //Muestra "Nombre (Stock: X)" y pinta rojo si hay poco
        comboArticulos.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                
                if (value instanceof ArticuloDTO) {
                    ArticuloDTO art = (ArticuloDTO) value;
                    setText(art.getNombre() + " (Stock: " + art.getCantidad() + ")");
                    
                    // Detalle visual PRO: Si hay stock 0, ponerlo en rojo
                    if (art.getCantidad() <= 0 && !isSelected) {
                        setForeground(Color.RED);
                    } else if (!isSelected) {
                        setForeground(Color.BLACK); // O White si usas tema oscuro en este panel
                    }
                }
                return this;
            }
        });
        
        panelAgregar.add(comboArticulos);
        panelAgregar.add(comboArticulos);
        
        panelAgregar.add(crearLabel("Cantidad:"));
        spinnerCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));
        panelAgregar.add(spinnerCantidad);
        
        JButton btnAgregar = new JButton("Agregar (+)");
        btnAgregar.setBackground(Color.decode("#238636"));
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.addActionListener(e -> agregarItemATabla());
        panelAgregar.add(btnAgregar);

        panelCentral.add(panelAgregar, BorderLayout.NORTH);

        String[] columnas = {"Artículo", "Cantidad", "Acción"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        tablaItems = new JTable(modeloTabla);
        tablaItems.setRowHeight(25);
        JScrollPane scrollTabla = new JScrollPane(tablaItems);
        panelCentral.add(scrollTabla, BorderLayout.CENTER);
        
        JButton btnQuitar = new JButton("Quitar Item Seleccionado");
        btnQuitar.setBackground(Color.decode("#d9534f"));
        btnQuitar.setForeground(Color.WHITE);
        btnQuitar.addActionListener(e -> quitarItemDeTabla());
        panelCentral.add(btnQuitar, BorderLayout.SOUTH);

        mainPanel.add(panelCentral, BorderLayout.CENTER);

        //SECCIÓN INFERIOR ---
        JPanel panelInferior = new JPanel(new BorderLayout(10, 10));
        panelInferior.setOpaque(false);
        
        JPanel panelObs = new JPanel(new BorderLayout());
        panelObs.setOpaque(false);
        panelObs.add(crearLabel("Observaciones / Notas:"), BorderLayout.NORTH);
        
        txtObservaciones = new JTextArea(3, 20);
        panelObs.add(new JScrollPane(txtObservaciones), BorderLayout.CENTER);
        
        panelInferior.add(panelObs, BorderLayout.CENTER);
        
        JButton btnGuardar = new JButton("CONFIRMAR ORDEN DE ENTREGA");
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnGuardar.setBackground(Color.WHITE);
        btnGuardar.setForeground(Color.BLACK);
        btnGuardar.setPreferredSize(new Dimension(200, 50));
        btnGuardar.addActionListener(e -> guardarOrden());
        
        panelInferior.add(btnGuardar, BorderLayout.SOUTH);

        mainPanel.add(panelInferior, BorderLayout.SOUTH);
        
        //LLAMADA A CARGAR DATOS REALES ---
        cargarListasDesdeBD();
    }

    //MÉTODOS DE LÓGICA DE NEGOCIO ---

    private void cargarListasDesdeBD() {
        try {
            //Cargar Beneficiarios
            comboBeneficiario.removeAllItems();
            List<BeneficiarioDTO> beneficiarios = api.obtenerBeneficiariosActivos(); // O obtenerTodos
            for (BeneficiarioDTO b : beneficiarios) {
                comboBeneficiario.addItem(b);
            }
            comboBeneficiario.setSelectedIndex(-1); // Que arranque vacío

            //Cargar Voluntarios
            comboVoluntario.removeAllItems();
            List<VoluntarioDTO> voluntarios = api.obtenerVoluntarios();
            for (VoluntarioDTO v : voluntarios) {
                comboVoluntario.addItem(v);
            }
            comboVoluntario.setSelectedIndex(-1);

            //Cargar Vehículos (Solo activos)
            comboVehiculo.removeAllItems();
            List<VehiculoDTO> vehiculos = api.obtenerVehiculos();
            for (VehiculoDTO v : vehiculos) {
            	if (v.isEstado() && v.isMantenimiento()) { // <-- Sin el "!"
            	    comboVehiculo.addItem(v);
            	}
            }
          //CARGAR ARTÍCULOS / STOCK
            comboArticulos.removeAllItems();
            List<ArticuloDTO> stock = api.obtenerInventario();// O obtenerStock()
            
            for (ArticuloDTO art : stock) {
                // Opcional: Solo mostrar los que tienen stock > 0
                // if (art.getCantidad() > 0) {
                    comboArticulos.addItem(art);
                // }
            }
            comboArticulos.setSelectedIndex(-1);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar listas: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void toggleVehiculo() {
        boolean usa = chkRequiereVehiculo.isSelected();
        comboVehiculo.setEnabled(usa);
        if (!usa) {
            comboVehiculo.setSelectedIndex(-1); 
        }
    }

    private void autocompletarDatosBeneficiario() {
        // Recuperamos el OBJETO real
        BeneficiarioDTO seleccionado = (BeneficiarioDTO) comboBeneficiario.getSelectedItem();
        
        if (seleccionado != null) {
            // Llenamos los campos solos
            txtDireccion.setText(seleccionado.getCalle() + " " + seleccionado.getNumero());
            txtTelefono.setText(seleccionado.getTelefono());
        } else {
            txtDireccion.setText("");
            txtTelefono.setText("");
        }
    }

    private void agregarItemATabla() {
        //obtener el OBJETO del combo
        ArticuloDTO articulo = (ArticuloDTO) comboArticulos.getSelectedItem();
        
        // Obtener la CANTIDAD del spinner 
        int cantidad = (int) spinnerCantidad.getValue(); 

        if (articulo == null) {
            JOptionPane.showMessageDialog(this, "Seleccioná un artículo primero.");
            return;
        }

        //VALIDACIÓN DE STOCK ---
        if (cantidad > articulo.getCantidad()) {
            JOptionPane.showMessageDialog(this, 
                "¡No hay suficiente stock!\n" +
                "Artículo: " + articulo.getNombre() + "\n" +
                "Disponible: " + articulo.getCantidad() + "\n" +
                "Solicitado: " + cantidad,
                "Stock Insuficiente", JOptionPane.WARNING_MESSAGE);
            return; 
        }

        //VALIDAR DUPLICADOS ---
        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            //Como guardamos OBJETOS, comparamos objetos o nombres
            Object celda = modeloTabla.getValueAt(i, 0);
            if (celda instanceof ArticuloDTO) {
                ArticuloDTO enTabla = (ArticuloDTO) celda;
                if (enTabla.getId() == articulo.getId()) { //comparar por ID
                    JOptionPane.showMessageDialog(this, "Ya agregaste este artículo. Quitalo y volvé a cargarlo.");
                    return;
                }
            }
        }

        //AGREGAR A LA TABLA 
        modeloTabla.addRow(new Object[]{articulo, cantidad, "Quitar"});
    }
    
    private void quitarItemDeTabla() {
        int fila = tablaItems.getSelectedRow();
        if (fila >= 0) modeloTabla.removeRow(fila);
        else JOptionPane.showMessageDialog(this, "Seleccioná un item para quitar.");
    }

    private void guardarOrden() {
        //VALIDACIONES PREVIAS ---
        if (modeloTabla.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "¡La orden está vacía! Agregá productos antes de confirmar.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        BeneficiarioDTO beneficiario = (BeneficiarioDTO) comboBeneficiario.getSelectedItem();
        VoluntarioDTO voluntario = (VoluntarioDTO) comboVoluntario.getSelectedItem();
        VehiculoDTO vehiculo = chkRequiereVehiculo.isSelected() ? (VehiculoDTO) comboVehiculo.getSelectedItem() : null;

        if (beneficiario == null || voluntario == null) {
            JOptionPane.showMessageDialog(this, "Faltan datos (Beneficiario o Voluntario).", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (chkRequiereVehiculo.isSelected()) {
             if (vehiculo == null) {
                JOptionPane.showMessageDialog(this, "Seleccioná un vehículo.", "Error", JOptionPane.WARNING_MESSAGE); return;
             }
             if (!voluntario.isTieneLicencia()) {
                 JOptionPane.showMessageDialog(this, "ERROR GRAVE: El voluntario no tiene licencia.", "Error", JOptionPane.ERROR_MESSAGE); return;
             }
        }

        //CONFIRMACIÓN FINAL ---
        int confirm = JOptionPane.showConfirmDialog(this, 
                "¿Confirmar salida de stock para " + beneficiario.getNombre() + "?\n" +
                "Esta acción descontará los artículos del inventario.",
                "Confirmar Entrega", JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            // 1. NUEVO: Creamos la lista (la mochila) para ir guardando los items
            java.util.List<ArticuloDTO> itemsParaLaOrden = new java.util.ArrayList<>();

            //PROCESO DE EGRESO (Descuenta Stock) ---
            for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                Object celda0 = modeloTabla.getValueAt(i, 0);
                ArticuloDTO articulo;
                
                if (celda0 instanceof ArticuloDTO) {
                    articulo = (ArticuloDTO) celda0;
                } else {
                    throw new Exception("Error al leer el artículo de la tabla en la fila " + i);
                }

                int cantidad = (int) modeloTabla.getValueAt(i, 1);
                String destino = "Entrega a Beneficiario: " + beneficiario.getNombre();

                // Descontamos stock (Lógica original)
                api.registrarSalidaStock(articulo.getId(), cantidad, destino);

                // 2. NUEVO: Preparamos el artículo y lo subimos a la mochila
                articulo.setCantidad(cantidad); // Importante: Seteamos la cantidad que se entrega
                itemsParaLaOrden.add(articulo);
            }

            // - GUARDAR LA ORDEN EN LA BD --- 
            
            // Creamos el DTO
            OrdenEntregaDTO nuevaOrden = new OrdenEntregaDTO();
            nuevaOrden.setFechaCreacion(new java.util.Date());
     
            nuevaOrden.setIdBeneficiario(beneficiario.getId());
            nuevaOrden.setDniVoluntario(voluntario.getDNI()); 
            
            // Vehículo
            if (vehiculo != null) {
                nuevaOrden.setPatenteVehiculo(vehiculo.getPatente());
            } else {
                nuevaOrden.setPatenteVehiculo(null);
            }
            
            nuevaOrden.setEstado(0); // 0 = Creada

            // 3. NUEVO: Metemos la lista llena dentro de la orden
            nuevaOrden.setItems(itemsParaLaOrden);

            // LLAMAMOS A LA API
            api.crearOrdenEntrega(nuevaOrden);

            JOptionPane.showMessageDialog(this, "¡Orden guardada y procesada con éxito!\nStock actualizado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose(); 

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Hubo un error al procesar la salida: " + e.getMessage(), "Error Crítico", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JLabel crearLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        return label;
    }
}
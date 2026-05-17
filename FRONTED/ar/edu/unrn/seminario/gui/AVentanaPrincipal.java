package ar.edu.unrn.seminario.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import ar.edu.unrn.seminario.api.PersistenceApi;

public class AVentanaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    // Colores
    private static final Color DARK_BLUE = new Color(15, 23, 42);
    private static final Color MEDIUM_BLUE = new Color(30, 41, 59);  
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color PANEL_BACKGROUND = new Color(10, 14, 25);
    private static final Color TEXT_COLOR_WHITE = Color.WHITE;

    private PersistenceApi api;

    public AVentanaPrincipal() {
        api = new PersistenceApi();
        setTitle("Sistema de Gestión de Donaciones - Ventana Principal - Seminario UNRN");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Aumenté el tamaño a 800 para que entren cómodos los botones nuevos
        setSize(1200, 800); 
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(mainPanel);

        // Header
        HeaderPanel header = new HeaderPanel();
        header.setBounds(0, 0, 1200, 130);
        mainPanel.add(header);

        // Panel Central Redondeado
        RoundedPanel contentPanel = new RoundedPanel();
        contentPanel.setBackground(PANEL_BACKGROUND);
        contentPanel.setLayout(new GridBagLayout());
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        // Ajusté las coordenadas para centrarlo
        contentPanel.setBounds(50, 110, 1100, 620); 
        mainPanel.add(contentPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.weightx = 1.0;
        gbc.weighty = 0;

        // Espacios
        Insets standardGap = new Insets(5, 10, 5, 10);
        Insets sectionGap  = new Insets(25, 10, 5, 10);
        Insets labelGap    = new Insets(5, 10, 10, 10);

        // =================================================================================
        // COLUMNA 1: IZQUIERDA (Registros / Maestros) | gridx = 0
        // =================================================================================
        gbc.gridx = 0;
        int yLeft = 0;

        // Título Columna
        gbc.insets = labelGap;
        gbc.gridy = yLeft++;
        contentPanel.add(createLabel("Registros Básicos:"), gbc);

        // Botones Menú Desplegable
        gbc.insets = standardGap;
        
        gbc.gridy = yLeft++;
        JPopupMenu menuVehiculo = createSubMenu("Vehiculo");
        contentPanel.add(createMenuTriggerButton("Vehiculo →", menuVehiculo), gbc);

        gbc.gridy = yLeft++;
        JPopupMenu menuVoluntario = createSubMenu("Voluntario");
        contentPanel.add(createMenuTriggerButton("Voluntario →", menuVoluntario), gbc);

        gbc.gridy = yLeft++;
        JPopupMenu menuUsuario = createSubMenu("Usuario");
        contentPanel.add(createMenuTriggerButton("Usuario →", menuUsuario), gbc);

        gbc.gridy = yLeft++;
        JPopupMenu menuDonante = createSubMenu("Donante");
        contentPanel.add(createMenuTriggerButton("Donante →", menuDonante), gbc);
        
        gbc.gridy = yLeft++;
        JPopupMenu menuBeneficiario = createSubMenu("Beneficiario");
        contentPanel.add(createMenuTriggerButton("Beneficiario →", menuBeneficiario), gbc);


        // =================================================================================
        // COLUMNA 2: CENTRO (Corazón: Pedidos, Artículos, Inventario) | gridx = 1
        // =================================================================================
        gbc.gridx = 1;
        int yCenter = 0;

        // --- SECCIÓN: PEDIDOS ---
        gbc.insets = labelGap;
        gbc.gridy = yCenter++;
        contentPanel.add(createLabel("Pedidos de Donación:"), gbc);

        gbc.insets = standardGap;
        JButton btnPedidoDonacion = createWhiteBackgroundButton("Crear Pedido");
        btnPedidoDonacion.addActionListener(e -> new VPedidoDeDonacion(api).setVisible(true));
        gbc.gridy = yCenter++;
        contentPanel.add(btnPedidoDonacion, gbc);

        JButton btnListaPedidos = createWhiteBackgroundButton("Listar Pedidos");
        btnListaPedidos.addActionListener(e -> new ListaPedido(api).setVisible(true));
        gbc.gridy = yCenter++;
        contentPanel.add(btnListaPedidos, gbc);

        // --- SECCIÓN: ARTÍCULOS ---
        gbc.insets = sectionGap;
        gbc.gridy = yCenter++;
        contentPanel.add(createLabel("Administrar Artículos:"), gbc);

        gbc.insets = standardGap;
        JButton btnGestionarArticulos = createWhiteBackgroundButton("Gestionar Artículos");
        btnGestionarArticulos.addActionListener(e -> {
            try {
                new VGestionarMercaderia(api).setVisible(true);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al abrir clasificación: " + ex.getMessage());
            }
        });
        gbc.gridy = yCenter++;
        contentPanel.add(btnGestionarArticulos, gbc);

        // --- SECCIÓN: INVENTARIO (¡NUEVOS BOTONES!) ---
        gbc.insets = sectionGap;
        gbc.gridy = yCenter++;
        contentPanel.add(createLabel("Gestión de Inventario:"), gbc);

        gbc.insets = standardGap;
        
        // 1. BOTÓN VER INVENTARIO
        JButton btnVerInventario = createWhiteBackgroundButton("Ver Inventario");
        btnVerInventario.addActionListener(e -> new VInventario(api).setVisible(true));
        gbc.gridy = yCenter++;
        contentPanel.add(btnVerInventario, gbc);

        // 2. BOTÓN BUSCAR PRODUCTO
        // Abre la misma ventana, pero hacemos el truco de enfocar el buscador
        JButton btnBuscarProd = createWhiteBackgroundButton("Buscar producto");
        btnBuscarProd.addActionListener(e -> {
            VInventario v = new VInventario(api);
            v.setVisible(true);
            v.enfocarBuscador(); // <--- El cursor va directo a la barrita de búsqueda
        });
        gbc.gridy = yCenter++;
        contentPanel.add(btnBuscarProd, gbc);

        // 3. BOTÓN MOVIMIENTOS
        // Este lo dejamos pendiente hasta que hagamos el historial
        JButton btnMovimientos = createWhiteBackgroundButton("Movimientos de inventario");
     // --- CONEXIÓN REALIZADA ---
        btnMovimientos.addActionListener(e -> new VMovimientosStock(api).setVisible(true));
        
        gbc.gridy = yCenter++;
        contentPanel.add(btnMovimientos, gbc);
        
        
        /*
        JButton btnActualizarStock = createWhiteBackgroundButton("Actualizar stock");
        btnActualizarStock.addActionListener(e -> mostrarMensajeProximamente("Módulo Ajuste Manual"));
        gbc.gridy = yCenter++;
        contentPanel.add(btnActualizarStock, gbc);
		*/
        //saco el boton y meto espacio fantasma para que el boton salir quede bien!
        gbc.gridy = yCenter++; 
        contentPanel.add(Box.createVerticalStrut(35), gbc);
		
		
        // --- BOTÓN SALIR (Al final de la columna central) ---
        gbc.insets = new Insets(30, 10, 5, 10); 
        gbc.gridy = yCenter++;
        JButton btnSalir = createRedExitButton("Salir"); 
        btnSalir.addActionListener(e -> System.exit(0));
        contentPanel.add(btnSalir, gbc);


        // =================================================================================
        // COLUMNA 3: DERECHA (Logística: Entradas y Salidas) | gridx = 2
        // =================================================================================
        gbc.gridx = 2;
        int yRight = 0;

        // --- BLOQUE 1: ORDEN DE RETIRO (ENTRADA) ---
        gbc.insets = labelGap;
        gbc.gridy = yRight++;
        contentPanel.add(createLabel("Orden de Retiro (Entrada):"), gbc);

        gbc.insets = standardGap;
        JButton btnOrdenRetiro = createWhiteBackgroundButton("Crear Orden de Retiro");
        btnOrdenRetiro.addActionListener(e -> {
            try {
                if (api.obtenerPedidosDeDonacion().isEmpty()) {
                      JOptionPane.showMessageDialog(this, "No hay Pedidos para retirar.", "Atención", JOptionPane.WARNING_MESSAGE);
                      return;
                }
                new VOrdenRetiro(api).setVisible(true);
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
        });
        gbc.gridy = yRight++;
        contentPanel.add(btnOrdenRetiro, gbc);

        JButton btnListaOrdenes = createWhiteBackgroundButton("Listar Órdenes de Retiro");
        btnListaOrdenes.addActionListener(e -> new ListaOrdenes(api).setVisible(true));
        gbc.gridy = yRight++;
        contentPanel.add(btnListaOrdenes, gbc);

        JButton btnAgregarVisitas = createWhiteBackgroundButton("Agregar Visita a Orden de Retiro");
        btnAgregarVisitas.addActionListener(e -> {
            try {
                api.obtenerOrdenesNoFinalizadas(); 
                abrirRegistrarVisita();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "No hay Órdenes pendientes de visita.", "Atención", JOptionPane.WARNING_MESSAGE);
            }
        });
        gbc.gridy = yRight++;
        contentPanel.add(btnAgregarVisitas, gbc);

        JButton btnListaVisitas = createWhiteBackgroundButton("Listar Visitas a Orden de Retiro");
        btnListaVisitas.addActionListener(e -> new ListaVisita().setVisible(true));
        gbc.gridy = yRight++;
        contentPanel.add(btnListaVisitas, gbc);

        // --- BLOQUE 2: ORDEN DE ENTREGA (SALIDA - ¡NUEVOS BOTONES!) ---
        gbc.insets = sectionGap; 
        gbc.gridy = yRight++;
        contentPanel.add(createLabel("Orden de Entrega (Salida):"), gbc);

        //CREAR
        gbc.insets = standardGap;
        JButton btnCrearEntrega = createWhiteBackgroundButton("Crear Orden de Entrega");
        btnCrearEntrega.addActionListener(e -> new VCrearOrdenEntrega(api).setVisible(true));
        gbc.gridy = yRight++;
        contentPanel.add(btnCrearEntrega, gbc);

        //LISTAR ORDENES (Conectado a la nueva clase plural)
        JButton btnListarEntrega = createWhiteBackgroundButton("Listar Ordenes de Entrega");
        btnListarEntrega.addActionListener(e -> {
            System.out.println("🟢 [FRONT] Click en botón Listar Ordenes"); // <--- CHIVATO 1111111111111111111111111111111111111
            new ListaOrdenesEntrega(api).setVisible(true);
        });
        gbc.gridy = yRight++;
        contentPanel.add(btnListarEntrega, gbc);
        
        //AGREGAR VISITA 
        JButton btnAggVisitaEntrega = createWhiteBackgroundButton("Agregar visita a Orden de Entrega");
        btnAggVisitaEntrega.addActionListener(e -> {
            try {
                new VRegistrarVisitaEntrega(api).setVisible(true);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al abrir ventana: " + ex.getMessage());
            }
        });        
        gbc.gridy = yRight++;
        contentPanel.add(btnAggVisitaEntrega, gbc);

        //LISTAR VISITAS
        JButton btnListarVisitaEntrega = createWhiteBackgroundButton("Listar visitas a Orden de Entrega.");
        btnListarVisitaEntrega.addActionListener(e -> new ListaVisitaEntrega(api).setVisible(true));
        gbc.gridy = yRight++;
        contentPanel.add(btnListarVisitaEntrega, gbc); 

        
        setVisible(true);
    }

    // MÉTODOS AUX

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.CYAN);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        return label;
    }

    private void mostrarMensajeProximamente(String modulo) {
        JOptionPane.showMessageDialog(this, 
            "El módulo '" + modulo + "' está en construcción.\n¡Pronto estará disponible!", 
            "En Desarrollo", JOptionPane.INFORMATION_MESSAGE);
    }

    private JPopupMenu createSubMenu(String baseName) {
        JPopupMenu menu = new JPopupMenu();
        menu.setBackground(Color.WHITE);

        JMenuItem itemAlta = new JMenuItem("Alta " + baseName);
        itemAlta.setBackground(Color.WHITE);
        itemAlta.addActionListener(e -> {
            switch (baseName) {
                case "Vehiculo": new VRegistrarVehiculo(api).setVisible(true); break;
                case "Voluntario": new VRegistrarVoluntario(api).setVisible(true); break;
                case "Usuario": new RegistrarUsuario(api).setVisible(true); break;
                case "Donante": new VRegistrarDonante(api).setVisible(true); break;
                case "Beneficiario":new VRegistrarBeneficiario(api).setVisible(true); break;
            }
        });
        menu.add(itemAlta);

        JMenuItem itemListar = new JMenuItem("Listar " + baseName + "s");
        itemListar.setBackground(Color.WHITE);
        itemListar.addActionListener(e -> {
            switch (baseName) {
                case "Vehiculo": new ListaVehiculo(api).setVisible(true); break;
                case "Voluntario": new ListaVoluntarios(api).setVisible(true); break;
                case "Usuario": 
                    try {
                        if (api.obtenerUsuarios().isEmpty()) JOptionPane.showMessageDialog(this, "No hay usuarios.", "Atención", JOptionPane.WARNING_MESSAGE);
                        else new ListadoUsuario(api).setVisible(true);
                    } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error listar usuarios"); }
                    break;
                case "Donante": new ListaDonante(api).setVisible(true); break;
                case "Beneficiario":new ListaBeneficiario(api).setVisible(true); break;
            }
        });
        menu.add(itemListar);
        return menu;
    }

    private void abrirRegistrarVisita() {
        try {
            new VRegistrarVisita(api, dto -> {}).setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private JButton createWhiteBackgroundButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 14)); 
        button.setPreferredSize(new Dimension(180, 35));
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(true);
        button.setForeground(Color.BLACK);
        button.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        button.setUI(new RoundedButtonUI());
        return button;
    }

    private JButton createMenuTriggerButton(String text, JPopupMenu menu) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setPreferredSize(new Dimension(180, 35));
        button.setFocusPainted(false);
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        button.setForeground(Color.WHITE);
        button.setUI(new RoundedDarkButtonUI());
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) { menu.show(evt.getComponent(), 0, evt.getComponent().getHeight()); }
            public void mouseEntered(java.awt.event.MouseEvent evt) { button.setForeground(Color.LIGHT_GRAY); }
            public void mouseExited(java.awt.event.MouseEvent evt) { button.setForeground(Color.WHITE); }
        });
        return button;
    }

    private JButton createRedExitButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(180, 35));
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(true);
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        button.setUI(new RoundedRedButtonUI());
        return button;
    }

    // CLASES INTERNAS DE UI
    private class RoundedPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            g2.dispose();
        }
    }
    private class HeaderPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(); int h = getHeight();
            g2.setColor(DARK_BLUE); g2.fillRect(0, 0, w, h);
            g2.setColor(MEDIUM_BLUE); g2.fillArc(-w / 2, 50, w * 2, h, 180, -180);
            g2.setColor(PANEL_BACKGROUND); g2.fillArc(-w / 2, 110, w * 2, h, 180, -180);
            g2.setColor(Color.WHITE); g2.fill(new RoundRectangle2D.Double((w - 200) / 2, 40, 200, 50, 25, 25));
            g2.setColor(Color.BLACK); g2.setFont(new Font("Arial", Font.BOLD, 20));
            String text = "M E N Ú";
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(text, (w - fm.stringWidth(text)) / 2, 40 + (50 + fm.getAscent()) / 2 - 5);
            g2.dispose();
        }
    }
    private class RoundedButtonUI extends javax.swing.plaf.basic.BasicButtonUI {
        @Override public void paint(Graphics g, JComponent c) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.WHITE); g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 25, 25);
            g2.dispose(); super.paint(g, c);
        }
    }
    private class RoundedDarkButtonUI extends javax.swing.plaf.basic.BasicButtonUI {
        @Override public void paint(Graphics g, JComponent c) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(30, 41, 59)); g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 25, 25);
            g2.dispose(); super.paint(g, c);
        }
    }
    private class RoundedRedButtonUI extends javax.swing.plaf.basic.BasicButtonUI {
        @Override public void paint(Graphics g, JComponent c) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(220, 53, 69)); g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 25, 25);
            g2.dispose(); super.paint(g, c);
        }
    }
    /* por si no encuentro la el main
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    // Como tu constructor ya crea la API adentro (api = new PersistenceApi();),
                    // solo hace falta hacer new de la ventana:
                    new AVentanaPrincipal().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
    */
}
package ar.edu.unrn.seminario.gui;

import java.awt.Color; // <--- Importante para los colores
import java.awt.Font;  // <--- Importante para la fuente (opcional)
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.*;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.dto.RolDTO;
import ar.edu.unrn.seminario.dto.UsuarioDTO;
import ar.edu.unrn.seminario.exception.DataEmptyException;
import ar.edu.unrn.seminario.modelo.Rol;
import ar.edu.unrn.seminario.modelo.Usuario;

public class ModificarUsuario extends JFrame {

    private static final long serialVersionUID = 1L;
    private IApi api;
    private UsuarioDTO usuarioSeleccionado;
    private List<RolDTO> roles;
    private JPanel contentPane;
    private JTextField nombreTextField;
    private JTextField emailTextField;
    private JComboBox<String> rolComboBox;
    private JCheckBox activoCheckBox;

    public ModificarUsuario(IApi api, UsuarioDTO usuario) throws DataEmptyException {
        this.api = api;
        this.usuarioSeleccionado = usuario;
        this.roles = api.obtenerRoles();

        setTitle("Modificar Usuario");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setBounds(100, 100, 400, 320); // Le di un poquito más de altura
        
        contentPane = new JPanel();
        // 1. CAMBIO DE COLOR DE FONDO (Azul oscuro profundo)
        contentPane.setBackground(Color.decode("#0d1b2a")); 
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // --- NOMBRE ---
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setForeground(Color.WHITE); // Texto blanco
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 12)); // Fuente más bonita
        lblNombre.setBounds(40, 30, 100, 20);
        contentPane.add(lblNombre);

        nombreTextField = new JTextField(usuario.getNombre());
        nombreTextField.setBounds(150, 30, 200, 25);
        contentPane.add(nombreTextField);

        // --- EMAIL ---
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setForeground(Color.WHITE); // Texto blanco
        lblEmail.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblEmail.setBounds(40, 70, 100, 20);
        contentPane.add(lblEmail);

        emailTextField = new JTextField(usuario.getEmail());
        emailTextField.setBounds(150, 70, 200, 25);
        contentPane.add(emailTextField);

        // --- ROL ---
        JLabel lblRol = new JLabel("Rol:");
        lblRol.setForeground(Color.WHITE); // Texto blanco
        lblRol.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblRol.setBounds(40, 110, 100, 20);
        contentPane.add(lblRol);

        rolComboBox = new JComboBox<>();
        for (RolDTO rol : roles) {
            rolComboBox.addItem(rol.getNombre());
        }
        rolComboBox.setSelectedItem(usuario.getRol());
        rolComboBox.setBounds(150, 110, 200, 25);
        contentPane.add(rolComboBox);

        // --- ACTIVO ---
        JLabel lblActivo = new JLabel("Activo:");
        lblActivo.setForeground(Color.WHITE); // Texto blanco
        lblActivo.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblActivo.setBounds(40, 150, 100, 20);
        contentPane.add(lblActivo);

        activoCheckBox = new JCheckBox();
        activoCheckBox.setSelected(usuario.isActivo());
        // Truco para que el checkbox no tenga fondo gris
        activoCheckBox.setBackground(Color.decode("#0d1b2a")); 
        activoCheckBox.setForeground(Color.WHITE);
        activoCheckBox.setBounds(150, 150, 50, 20);
        contentPane.add(activoCheckBox);

        // --- BOTÓN GUARDAR ---
        JButton btnGuardar = new JButton("Guardar Cambios");
        btnGuardar.setBackground(Color.WHITE); // Botón blanco
        btnGuardar.setForeground(Color.BLACK); // Letra negra
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnGuardar.setFocusPainted(false); // Quita el borde azul al hacer click
        
        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String nuevoNombre = nombreTextField.getText();
                    String nuevoEmail = emailTextField.getText();
                    String nuevoRolNombre = (String) rolComboBox.getSelectedItem();
                    boolean nuevoActivo = activoCheckBox.isSelected();

                    RolDTO rolDtoSeleccionado = roles.stream()
                            .filter(r -> r.getNombre().equals(nuevoRolNombre))
                            .findFirst()
                            .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

                    Rol rolModelo = new Rol(rolDtoSeleccionado.getCodigo(), rolDtoSeleccionado.getNombre());
                    Usuario usuarioModificado = new Usuario(
                            usuarioSeleccionado.getUsername(),
                            usuarioSeleccionado.getPassword(),
                            nuevoNombre,
                            nuevoEmail,
                            rolModelo,
                            nuevoActivo
                    );

                    api.updateUser(usuarioModificado);
                    JOptionPane.showMessageDialog(null, "Usuario actualizado correctamente.");
                    dispose();

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error al modificar usuario: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        btnGuardar.setBounds(50, 210, 150, 30);
        contentPane.add(btnGuardar);

        // --- BOTÓN CANCELAR ---
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(new Color(200, 50, 50)); // Rojo suave
        btnCancelar.setForeground(Color.WHITE); // Letra blanca
        btnCancelar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnCancelar.setFocusPainted(false);
        
        btnCancelar.addActionListener(e -> dispose());
        btnCancelar.setBounds(220, 210, 130, 30);
        contentPane.add(btnCancelar);
    }
}
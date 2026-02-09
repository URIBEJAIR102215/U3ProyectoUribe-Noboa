package vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import controlador.LoginController;

public class LoginFrame extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;

    private JButton btnLogin, btnRegistro;
    private JCheckBox chkMostrar;

    // Mensaje debajo del form (sin JOptionPane)
    private JLabel lblMensaje;

    public LoginFrame() {
        setTitle("Inicio de sesión");
        setSize(520, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        init();
    }

    private void init() {
        Font fontTitulo = new Font("Arial", Font.BOLD, 20);
        Font fontSub = new Font("Arial", Font.PLAIN, 12);
        Font fontLabel = new Font("Arial", Font.BOLD, 13);
        Font fontInput = new Font("Arial", Font.PLAIN, 13);

        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(new EmptyBorder(18, 18, 18, 18));
        root.setBackground(Color.WHITE);

        // ===== CABECERA =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("Bienvenido/a");
        lblTitulo.setFont(fontTitulo);

        JLabel lblSub = new JLabel("Inicia sesión para acceder a la red social.");
        lblSub.setFont(fontSub);
        lblSub.setForeground(new Color(90, 90, 90));

        header.add(lblTitulo, BorderLayout.NORTH);
        header.add(lblSub, BorderLayout.SOUTH);

        root.add(header, BorderLayout.NORTH);

        // ===== FORM =====
        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(Color.WHITE);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(18, 0, 8, 0));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        txtUsuario = crearInput(fontInput);
        txtPassword = new JPasswordField();
        txtPassword.setFont(fontInput);
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(8, 10, 8, 10)
        ));

        // Usuario
        c.gridx = 0; c.gridy = 0;
        JLabel lblUsuario = new JLabel("Usuario");
        lblUsuario.setFont(fontLabel);
        form.add(lblUsuario, c);

        c.gridx = 1;
        form.add(txtUsuario, c);

        // Password
        c.gridx = 0; c.gridy = 1;
        JLabel lblPass = new JLabel("Contraseña");
        lblPass.setFont(fontLabel);
        form.add(lblPass, c);

        c.gridx = 1;
        form.add(txtPassword, c);

        // Mostrar contraseña
        c.gridx = 1; c.gridy = 2;
        chkMostrar = new JCheckBox("Mostrar contraseña");
        chkMostrar.setBackground(Color.WHITE);
        chkMostrar.setFont(fontSub);
        chkMostrar.addActionListener(e -> {
            txtPassword.setEchoChar(chkMostrar.isSelected() ? (char) 0 : '•');
        });
        form.add(chkMostrar, c);

        // Tooltips
        txtUsuario.setToolTipText("Ingrese su usuario.");
        txtPassword.setToolTipText("Ingrese su contraseña.");

        // Mensaje de estado (debajo del form)
        lblMensaje = new JLabel(" ");
        lblMensaje.setFont(fontSub);
        lblMensaje.setForeground(new Color(200, 40, 40)); // rojo suave
        lblMensaje.setBorder(new EmptyBorder(0, 12, 0, 12));

        center.add(form, BorderLayout.CENTER);
        center.add(lblMensaje, BorderLayout.SOUTH);

        root.add(center, BorderLayout.CENTER);

        // ===== BOTONES =====
        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        acciones.setBackground(Color.WHITE);

        btnRegistro = new JButton("Crear cuenta");
        btnLogin = new JButton("Ingresar");

        estilizarBotonSecundario(btnRegistro);
        estilizarBotonPrimario(btnLogin);

        btnRegistro.addActionListener(e -> new RegistroFrame().setVisible(true));
        btnLogin.addActionListener(e -> login());

        // Enter para ingresar
        getRootPane().setDefaultButton(btnLogin);

        acciones.add(btnRegistro);
        acciones.add(btnLogin);

        root.add(acciones, BorderLayout.SOUTH);

        setContentPane(root);
    }

    private JTextField crearInput(Font fontInput) {
        JTextField t = new JTextField();
        t.setFont(fontInput);
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(8, 10, 8, 10)
        ));
        t.setBackground(Color.WHITE);
        return t;
    }

    private void estilizarBotonPrimario(JButton b) {
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(10, 16, 10, 16));
        b.setBackground(new Color(45, 122, 255));
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Arial", Font.BOLD, 13));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void estilizarBotonSecundario(JButton b) {
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(10, 16, 10, 16));
        b.setBackground(new Color(240, 240, 240));
        b.setForeground(new Color(50, 50, 50));
        b.setFont(new Font("Arial", Font.BOLD, 13));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void mostrarError(String msg) {
        lblMensaje.setText(msg);
    }

    private void limpiarError() {
        lblMensaje.setText(" ");
    }

    private void login() {
        limpiarError();

        String usuario = txtUsuario.getText().trim();
        String password = new String(txtPassword.getPassword());

        // Validaciones antes del controller
        if (usuario.isEmpty()) {
            mostrarError("Ingrese su usuario.");
            txtUsuario.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            mostrarError("Ingrese su contraseña.");
            txtPassword.requestFocus();
            return;
        }

        // Llamada al controlador (mantiene tu flujo actual)
        LoginController.login(usuario, password, this);
    }
}

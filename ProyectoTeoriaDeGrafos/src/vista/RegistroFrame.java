package vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import controlador.ArchivoController;
import controlador.Sistema;
import modelo.NodoUsuario;

import java.awt.*;

public class RegistroFrame extends JFrame {

    private JTextField txtUsuario, txtNombres, txtApellidos;
    private JPasswordField txtPassword;

    private JButton btnRegistrar, btnCancelar;
    private JCheckBox chkMostrar;

    public RegistroFrame() {
        setTitle("Registro");
        setSize(520, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        init();
    }

    private void init() {
        // Fuente general
        Font fontTitulo = new Font("Arial", Font.BOLD, 20);
        Font fontSub = new Font("Arial", Font.PLAIN, 12);
        Font fontLabel = new Font("Arial", Font.BOLD, 13);
        Font fontInput = new Font("Arial", Font.PLAIN, 13);

        // ===== CONTENEDOR PRINCIPAL =====
        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(new EmptyBorder(18, 18, 18, 18));
        root.setBackground(Color.WHITE);

        // ===== CABECERA =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("Crear cuenta");
        lblTitulo.setFont(fontTitulo);

        JLabel lblSub = new JLabel("Regístrate para conectarte con otros usuarios.");
        lblSub.setFont(fontSub);
        lblSub.setForeground(new Color(90, 90, 90));

        header.add(lblTitulo, BorderLayout.NORTH);
        header.add(lblSub, BorderLayout.SOUTH);

        root.add(header, BorderLayout.NORTH);

        // ===== FORM =====
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(18, 0, 18, 0));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;
        c.gridy = 0;

        // Helpers para inputs
        txtUsuario = crearInput(fontInput, "Ej: inkia_01");
        txtNombres = crearInput(fontInput, "Ej: Inkia Jhadith");
        txtApellidos = crearInput(fontInput, "Ej: Noboa");
        txtPassword = new JPasswordField();
        txtPassword.setFont(fontInput);
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(8, 10, 8, 10)
        ));

        // Labels + fields
        agregarFila(form, c, fontLabel, "Usuario", txtUsuario);
        agregarFila(form, c, fontLabel, "Nombres", txtNombres);
        agregarFila(form, c, fontLabel, "Apellidos", txtApellidos);

        // Password row (con show/hide)
        c.gridx = 0;
        c.gridy++;
        JLabel lblPass = new JLabel("Contraseña");
        lblPass.setFont(fontLabel);
        form.add(lblPass, c);

        c.gridx = 1;
        form.add(txtPassword, c);

        c.gridy++;
        c.gridx = 1;
        chkMostrar = new JCheckBox("Mostrar contraseña");
        chkMostrar.setBackground(Color.WHITE);
        chkMostrar.setFont(fontSub);
        chkMostrar.addActionListener(e -> {
            txtPassword.setEchoChar(chkMostrar.isSelected() ? (char) 0 : '•');
        });
        form.add(chkMostrar, c);

        // Tooltips (ayuda)
        txtUsuario.setToolTipText("Puede incluir letras, números y caracteres especiales.");
        txtNombres.setToolTipText("Solo letras y espacios.");
        txtApellidos.setToolTipText("Solo letras y espacios.");
        txtPassword.setToolTipText("No se permiten espacios vacíos.");

        root.add(form, BorderLayout.CENTER);

        // ===== BOTONES =====
        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        acciones.setBackground(Color.WHITE);

        btnCancelar = new JButton("Cancelar");
        btnRegistrar = new JButton("Crear cuenta");

        estilizarBotonSecundario(btnCancelar);
        estilizarBotonPrimario(btnRegistrar);

        btnCancelar.addActionListener(e -> dispose());
        btnRegistrar.addActionListener(e -> registrar());

        acciones.add(btnCancelar);
        acciones.add(btnRegistrar);

        root.add(acciones, BorderLayout.SOUTH);

        setContentPane(root);
    }

    private JTextField crearInput(Font fontInput, String placeholder) {
        JTextField t = new JTextField();
        t.setFont(fontInput);
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(8, 10, 8, 10)
        ));
        t.setBackground(Color.WHITE);
        t.setToolTipText(placeholder);
        return t;
    }

    private void agregarFila(JPanel form, GridBagConstraints c, Font fontLabel, String label, JComponent field) {
        c.gridx = 0;
        c.gridy++;
        JLabel lbl = new JLabel(label);
        lbl.setFont(fontLabel);
        form.add(lbl, c);

        c.gridx = 1;
        form.add(field, c);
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

    // ===== LÓGICA (igual que antes, solo ordenada) =====
    private void registrar() {
        String usuario = txtUsuario.getText().trim();
        String nombres = txtNombres.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (usuario.isEmpty() || nombres.isEmpty() || apellidos.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos.");
            return;
        }

        if (!nombres.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(this, "Nombres inválidos");
            return;
        }

        if (!apellidos.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(this, "Apellidos inválidos");
            return;
        }

        if (password.contains(" ") || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Contraseña inválida");
            return;
        }

        if (Sistema.grafo.buscarUsuario(usuario) != null) {
            JOptionPane.showMessageDialog(this, "Usuario ya existe");
            return;
        }

        NodoUsuario nuevo = new NodoUsuario(usuario, nombres, apellidos, password, "USER");
        Sistema.grafo.agregarUsuario(nuevo);
        ArchivoController.guardarUsuario(nuevo);

        JOptionPane.showMessageDialog(this, "Usuario registrado");
        dispose();
    }
}

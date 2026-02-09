package vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import controlador.ArchivoController;
import controlador.Sistema;
import modelo.NodoAmigo;
import modelo.NodoUsuario;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class UserFrame extends JFrame {

    private String usuario;

    // Buscar usuarios
    private JTextField txtBuscar;
    private JTable tablaResultados;
    private DefaultTableModel modeloTabla;

    // Mis amigos
    private JTable tablaAmigos;
    private DefaultTableModel modeloAmigos;
    private JLabel lblMisAmigos;

    // Botones
    private JButton btnAgregar;
    private JButton btnEliminar;
    private JButton btnComunes;
    private JButton btnVolver;

    // Mensaje de estado
    private JLabel lblEstado;

    public UserFrame(String usuario) {
        this.usuario = usuario;

        setTitle("Red Social - " + usuario);
        setSize(1020, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        init();
        cargarMisAmigos();
    }

    private void init() {
        Font fontTitulo = new Font("Arial", Font.BOLD, 18);
        Font fontSub = new Font("Arial", Font.PLAIN, 12);
        Font fontBtn = new Font("Arial", Font.BOLD, 13);

        Color blanco = Color.WHITE;
        Color grisTexto = new Color(90, 90, 90);
        Color borde = new Color(220, 220, 220);
        Color azul = new Color(45, 122, 255);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(blanco);
        root.setBorder(new EmptyBorder(14, 14, 14, 14));
        setContentPane(root);

        // ===== HEADER =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(blanco);
        header.setBorder(new EmptyBorder(6, 6, 10, 6));

        JLabel lblTitulo = new JLabel("Panel del Usuario: " + usuario);
        lblTitulo.setFont(fontTitulo);

        JLabel lblSub = new JLabel("Busca usuarios, agrega/elimina amigos y revisa amigos comunes.");
        lblSub.setFont(fontSub);
        lblSub.setForeground(grisTexto);

        header.add(lblTitulo, BorderLayout.NORTH);
        header.add(lblSub, BorderLayout.SOUTH);

        root.add(header, BorderLayout.NORTH);

        // ===== CENTRO (TABLA RESULTADOS) =====
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Usuario");
        modeloTabla.addColumn("Nombres");
        modeloTabla.addColumn("Apellidos");

        tablaResultados = new JTable(modeloTabla);
        estilizarTabla(tablaResultados);

        JScrollPane scrollResultados = new JScrollPane(tablaResultados);
        scrollResultados.setBorder(BorderFactory.createLineBorder(borde));

        JPanel panelCentro = new JPanel(new BorderLayout());
        panelCentro.setBackground(blanco);
        panelCentro.setBorder(new EmptyBorder(0, 10, 0, 10));

        JLabel lblRes = new JLabel("Usuarios encontrados");
        lblRes.setFont(new Font("Arial", Font.BOLD, 13));
        lblRes.setBorder(new EmptyBorder(0, 0, 8, 0));

        panelCentro.add(lblRes, BorderLayout.NORTH);
        panelCentro.add(scrollResultados, BorderLayout.CENTER);

        root.add(panelCentro, BorderLayout.CENTER);

        // ===== IZQUIERDA (BUSCAR) =====
        JPanel panelIzq = new JPanel(new BorderLayout());
        panelIzq.setBackground(blanco);
        panelIzq.setPreferredSize(new Dimension(270, 0));
        panelIzq.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde),
                new EmptyBorder(12, 12, 12, 12)
        ));

        JLabel lblBuscar = new JLabel("Buscar usuario");
        lblBuscar.setFont(new Font("Arial", Font.BOLD, 13));

        JLabel lblHint = new JLabel("Escribe usuario, nombre o apellido");
        lblHint.setFont(fontSub);
        lblHint.setForeground(grisTexto);

        txtBuscar = new JTextField();
        txtBuscar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde),
                new EmptyBorder(8, 10, 8, 10)
        ));

        JPanel topIzq = new JPanel(new GridLayout(3, 1, 0, 6));
        topIzq.setBackground(blanco);
        topIzq.add(lblBuscar);
        topIzq.add(lblHint);
        topIzq.add(txtBuscar);

        panelIzq.add(topIzq, BorderLayout.NORTH);

        lblEstado = new JLabel(" ");
        lblEstado.setFont(fontSub);
        lblEstado.setForeground(new Color(40, 130, 40));
        lblEstado.setBorder(new EmptyBorder(10, 2, 0, 2));
        panelIzq.add(lblEstado, BorderLayout.SOUTH);

        root.add(panelIzq, BorderLayout.WEST);

        // ===== DERECHA (MIS AMIGOS) =====
        JPanel panelDer = new JPanel(new BorderLayout());
        panelDer.setBackground(blanco);
        panelDer.setPreferredSize(new Dimension(250, 0));
        panelDer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde),
                new EmptyBorder(12, 12, 12, 12)
        ));

        lblMisAmigos = new JLabel("Mis Amigos (0)", JLabel.LEFT);
        lblMisAmigos.setFont(new Font("Arial", Font.BOLD, 13));
        lblMisAmigos.setBorder(new EmptyBorder(0, 0, 8, 0));

        modeloAmigos = new DefaultTableModel();
        modeloAmigos.addColumn("Usuario");

        tablaAmigos = new JTable(modeloAmigos);
        estilizarTabla(tablaAmigos);

        JScrollPane scrollAmigos = new JScrollPane(tablaAmigos);
        scrollAmigos.setBorder(BorderFactory.createLineBorder(borde));

        panelDer.add(lblMisAmigos, BorderLayout.NORTH);
        panelDer.add(scrollAmigos, BorderLayout.CENTER);

        root.add(panelDer, BorderLayout.EAST);

        // ===== ACCIONES ABAJO =====
        btnAgregar = new JButton("Agregar");
        btnEliminar = new JButton("Eliminar amigo");
        btnComunes = new JButton("Amigos comunes");
        btnVolver = new JButton("Cerrar sesión");

        estilizarBotonSecundario(btnVolver, fontBtn);
        estilizarBotonSecundario(btnEliminar, fontBtn);
        estilizarBotonSecundario(btnComunes, fontBtn);
        estilizarBotonPrimario(btnAgregar, azul, fontBtn);

        btnAgregar.addActionListener(e -> agregarAmigo());
        btnEliminar.addActionListener(e -> eliminarAmigo());
        btnComunes.addActionListener(e -> mostrarAmigosComunes());
        btnVolver.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        acciones.setBackground(blanco);
        acciones.setBorder(new EmptyBorder(10, 0, 0, 0));
        acciones.add(btnVolver);
        acciones.add(btnComunes);
        acciones.add(btnEliminar);
        acciones.add(btnAgregar);

        root.add(acciones, BorderLayout.SOUTH);

        // ===== EVENTO BÚSQUEDA =====
        txtBuscar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                buscarUsuarios(txtBuscar.getText());
            }
        });

        getRootPane().setDefaultButton(btnAgregar);
    }

    private void estilizarTabla(JTable t) {
        t.setRowHeight(26);
        t.setShowGrid(false);
        t.setSelectionBackground(new Color(230, 240, 255));
        t.setSelectionForeground(Color.BLACK);

        JTableHeader h = t.getTableHeader();
        h.setFont(new Font("Arial", Font.BOLD, 12));
        h.setReorderingAllowed(false);
    }

    private void estilizarBotonPrimario(JButton b, Color color, Font f) {
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(10, 16, 10, 16));
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFont(f);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void estilizarBotonSecundario(JButton b, Font f) {
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(10, 16, 10, 16));
        b.setBackground(new Color(240, 240, 240));
        b.setForeground(new Color(50, 50, 50));
        b.setFont(f);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // === BÚSQUEDA TOLERANTE ===
    private double similitud(String campo, String texto) {
        campo = campo.toLowerCase();
        if (campo.contains(texto)) return 1.0;

        int comunes = 0;
        int min = Math.min(campo.length(), texto.length());
        for (int i = 0; i < min; i++) {
            if (campo.charAt(i) == texto.charAt(i)) comunes++;
        }
        return (campo.length() == 0) ? 0 : (double) comunes / campo.length();
    }

    private boolean coincide(NodoUsuario u, String texto) {
        return similitud(u.getUsuario(), texto) >= 0.6 ||
               similitud(u.getNombres(), texto) >= 0.6 ||
               similitud(u.getApellidos(), texto) >= 0.6;
    }

    private void buscarUsuarios(String texto) {
        modeloTabla.setRowCount(0);
        setEstado(" ", true);

        if (texto == null || texto.trim().isEmpty()) return;
        texto = texto.toLowerCase();

        NodoUsuario aux = Sistema.grafo.getListaUsuarios().getCabeza();
        while (aux != null) {
            if (coincide(aux, texto)) {
                modeloTabla.addRow(new Object[]{
                        aux.getUsuario(),
                        aux.getNombres(),
                        aux.getApellidos()
                });
            }
            aux = aux.getSiguiente();
        }
    }

    // === MIS AMIGOS ===
    private void cargarMisAmigos() {
        modeloAmigos.setRowCount(0);

        NodoUsuario yo = Sistema.grafo.buscarUsuario(usuario);
        if (yo == null) return;

        int cont = 0;
        NodoAmigo aux = yo.getListaAmigos().getCabeza();
        while (aux != null) {
            modeloAmigos.addRow(new Object[]{ aux.getRef().getUsuario() });
            cont++;
            aux = aux.getSiguiente();
        }
        lblMisAmigos.setText("Mis Amigos (" + cont + ")");
    }

    // === AGREGAR AMIGO ===
    private void agregarAmigo() {
        setEstado(" ", true);

        int fila = tablaResultados.getSelectedRow();
        if (fila == -1) {
            setEstado("Selecciona un usuario en la tabla.", false);
            return;
        }

        String seleccionado = modeloTabla.getValueAt(fila, 0).toString();

        if (seleccionado.equals(usuario)) {
            setEstado("No puedes agregarte a ti mismo.", false);
            return;
        }

        NodoUsuario yo = Sistema.grafo.buscarUsuario(usuario);
        if (yo != null && yo.getListaAmigos().existe(seleccionado)) {
            setEstado("Ese usuario ya es tu amigo.", false);
            return;
        }

        Sistema.grafo.agregarAmistad(usuario, seleccionado);
        ArchivoController.guardarTodo(Sistema.grafo);

        cargarMisAmigos();
        setEstado("Amigo agregado: " + seleccionado, true);
    }

    // === ELIMINAR AMIGO (desde tabla Mis Amigos) ===
    private void eliminarAmigo() {
        setEstado(" ", true);

        int fila = tablaAmigos.getSelectedRow();
        if (fila == -1) {
            setEstado("Selecciona un amigo en la lista 'Mis Amigos'.", false);
            return;
        }

        String amigo = modeloAmigos.getValueAt(fila, 0).toString();

        int op = JOptionPane.showConfirmDialog(this,
                "¿Eliminar a " + amigo + " de tus amigos?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (op != JOptionPane.YES_OPTION) return;

        Sistema.grafo.eliminarAmistad(usuario, amigo);
        ArchivoController.guardarTodo(Sistema.grafo);

        cargarMisAmigos();
        setEstado("Amigo eliminado: " + amigo, true);
    }

    // === AMIGOS COMUNES (yo vs usuario seleccionado en resultados) ===
    private void mostrarAmigosComunes() {
        setEstado(" ", true);

        int fila = tablaResultados.getSelectedRow();
        if (fila == -1) {
            setEstado("Selecciona un usuario en 'Usuarios encontrados'.", false);
            return;
        }

        String otro = modeloTabla.getValueAt(fila, 0).toString();
        if (otro.equals(usuario)) {
            setEstado("Selecciona a otra persona, no a ti mismo.", false);
            return;
        }

        String comunes = Sistema.grafo.amigosComunes(usuario, otro);

        if (comunes == null || comunes.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No tienes amigos comunes con " + otro + ".");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Amigos comunes con " + otro + ":\n\n" + comunes);
        }
    }

    private void setEstado(String msg, boolean ok) {
        if (ok) lblEstado.setForeground(new Color(40, 130, 40));
        else lblEstado.setForeground(new Color(200, 40, 40));
        lblEstado.setText(msg);
    }
}

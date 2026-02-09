package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AdminFrame extends JFrame {

    private JTable tablaUsuarios;
    private DefaultTableModel modeloTabla;

    private JButton btnActualizar;
    private JButton btnVerRelaciones;
    private JButton btnVerCaminos;
    private JButton btnVerUltimo;
    private JButton btnVolver;

    public AdminFrame() {
        setTitle("Administrador - Red Social (Grafos)");
        setSize(750, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        inicializarComponentes();
        new controlador.AdminController(this);
    }

    private void inicializarComponentes() {
        JLabel lblTitulo = new JLabel("Panel Administrador - Visualización de la Red", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Usuario");
        modeloTabla.addColumn("Nombres");
        modeloTabla.addColumn("Apellidos");
        modeloTabla.addColumn("Conexiones");

        tablaUsuarios = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tablaUsuarios);

        btnActualizar = new JButton("Actualizar");
        btnVerRelaciones = new JButton("Ver Relaciones");
        btnVerCaminos = new JButton("Ver Caminos");
        btnVerUltimo = new JButton("Ver ultimo");
        btnVolver = new JButton("Cerrar sesión");

        btnVolver.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnActualizar);
        panelBotones.add(btnVerRelaciones);
        panelBotones.add(btnVerCaminos);
        panelBotones.add(btnVerUltimo);
        panelBotones.add(btnVolver);

        setLayout(new BorderLayout());
        add(lblTitulo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    public DefaultTableModel getModeloTabla() {
        return modeloTabla;
    }

    public JButton getBtnActualizar() {
        return btnActualizar;
    }

    public JButton getBtnVerRelaciones() {
        return btnVerRelaciones;
    }

    public JButton getBtnVerCaminos() {
        return btnVerCaminos;
    }

    public JButton getBtnVerUltimo() {
        return btnVerUltimo;
    }

    public JTable getTablaUsuarios() {
        return tablaUsuarios;
    }
}

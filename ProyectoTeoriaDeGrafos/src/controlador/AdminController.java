package controlador;

import modelo.*;
import vista.AdminFrame;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class AdminController {

    private AdminFrame vista;

    public AdminController(AdminFrame vista) {
        this.vista = vista;

        if (vista.getBtnActualizar() != null)
            vista.getBtnActualizar().addActionListener(e -> cargarListaNormal());

        // VER RELACIONES: amigos directos (1 usuario seleccionado)
        if (vista.getBtnVerRelaciones() != null)
            vista.getBtnVerRelaciones().addActionListener(e -> verRelacionesSeleccion());

        // VER ÚLTIMO: pila (orden inverso)
        if (vista.getBtnVerUltimo() != null)
            vista.getBtnVerUltimo().addActionListener(e -> cargarConPila());

        // VER CAMINOS: camino indirecto (2 usuarios seleccionados)
        if (vista.getBtnVerCaminos() != null)
            vista.getBtnVerCaminos().addActionListener(e -> verCaminoSeleccion());

        cargarListaNormal();
    }

    private void cargarListaNormal() {
        DefaultTableModel modelo = vista.getModeloTabla();
        modelo.setRowCount(0);

        NodoUsuario aux = Sistema.grafo.getListaUsuarios().getCabeza();
        while (aux != null) {
            modelo.addRow(new Object[]{
                    aux.getUsuario(),
                    aux.getNombres(),
                    aux.getApellidos(),
                    aux.getListaAmigos().contar()
            });
            aux = aux.getSiguiente();
        }
    }

    private void cargarConPila() {
        DefaultTableModel modelo = vista.getModeloTabla();
        modelo.setRowCount(0);

        PilaUsuarios pila = new PilaUsuarios();

        NodoUsuario aux = Sistema.grafo.getListaUsuarios().getCabeza();
        while (aux != null) {
            pila.push(aux);
            aux = aux.getSiguiente();
        }

        while (!pila.estaVacia()) {
            NodoUsuario u = pila.pop();
            modelo.addRow(new Object[]{
                    u.getUsuario(),
                    u.getNombres(),
                    u.getApellidos(),
                    u.getListaAmigos().contar()
            });
        }
    }

    // BOTÓN: VER CAMINOS (2 seleccionados)
    private void verCaminoSeleccion() {
        int[] filas = vista.getTablaUsuarios().getSelectedRows();
        if (filas == null || filas.length != 2) {
            JOptionPane.showMessageDialog(vista, "Selecciona EXACTAMENTE 2 usuarios en la tabla.");
            return;
        }

        String u1 = vista.getModeloTabla().getValueAt(filas[0], 0).toString();
        String u2 = vista.getModeloTabla().getValueAt(filas[1], 0).toString();

        ResultadoCamino res = Sistema.grafo.encontrarCaminoDFSConSaltos(u1, u2);

        if (res == null) {
            JOptionPane.showMessageDialog(vista, "No existe camino entre " + u1 + " y " + u2);
        } else {
            JOptionPane.showMessageDialog(vista,
                    "Camino encontrado:\n" + res.getRuta() +
                    "\n\nSaltos (distancia): " + res.getSaltos());
        }
    }

    // BOTÓN: VER RELACIONES (1 seleccionado)
    private void verRelacionesSeleccion() {
        int fila = vista.getTablaUsuarios().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Selecciona 1 usuario en la tabla.");
            return;
        }

        String u = vista.getModeloTabla().getValueAt(fila, 0).toString();
        NodoUsuario nodo = Sistema.grafo.buscarUsuario(u);

        if (nodo == null) {
            JOptionPane.showMessageDialog(vista, "Usuario no encontrado.");
            return;
        }

        if (nodo.getListaAmigos().contar() == 0) {
            JOptionPane.showMessageDialog(vista, "El usuario " + u + " no tiene amigos (relaciones directas).");
            return;
        }

        String texto = "Relaciones directas (amigos) de " + u + ":\n\n";
        NodoAmigo aux = nodo.getListaAmigos().getCabeza();
        while (aux != null) {
            texto += "- " + aux.getRef().getUsuario() + "\n";
            aux = aux.getSiguiente();
        }

        JOptionPane.showMessageDialog(vista, texto);
    }
}

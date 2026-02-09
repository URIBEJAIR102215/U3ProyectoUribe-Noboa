package controlador;

import vista.LoginFrame;

public class Main {
    public static void main(String[] args) {
        ArchivoController.cargarUsuarios(Sistema.grafo);
        new LoginFrame().setVisible(true);
    }
}
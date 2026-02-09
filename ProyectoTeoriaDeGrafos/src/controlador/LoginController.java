package controlador;

import javax.swing.*;
import vista.*;

public class LoginController {

    public static void login(String usuario, String password, JFrame frame) {
        if (!Sistema.grafo.validarLogin(usuario, password)) {
            JOptionPane.showMessageDialog(frame, "Credenciales incorrectas");
            return;
        }

        String rol = Sistema.grafo.obtenerRol(usuario);
        frame.dispose();

        if (rol.equals("ADMIN")) {
            new AdminFrame().setVisible(true);
        } else {
            new UserFrame(usuario).setVisible(true);
        }
    }
}

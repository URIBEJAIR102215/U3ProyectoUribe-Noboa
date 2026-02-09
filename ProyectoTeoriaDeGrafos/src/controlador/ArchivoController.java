package controlador;

import modelo.*;
import java.io.*;

public class ArchivoController {

    private static final String ARCHIVO = "usuarios.txt";

    public static void cargarUsuarios(GrafoUsuarios grafo) {
        try {
            File archivo = new File(ARCHIVO);

            if (!archivo.exists()) {
                BufferedWriter bw = new BufferedWriter(new FileWriter(archivo));
                bw.write("admin|Administrador|Sistema|admin123|ADMIN|");
                bw.newLine();
                bw.close();
            }

            // FASE 1: NODOS
            BufferedReader br = new BufferedReader(new FileReader(archivo));
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] d = linea.split("\\|");

                // Compatibilidad por si faltan columnas
                String usuario = d[0];
                String nombres = (d.length > 1) ? d[1] : "";
                String apellidos = (d.length > 2) ? d[2] : "";
                String password = (d.length > 3) ? d[3] : "";
                String rol = (d.length > 4) ? d[4] : "USER";

                NodoUsuario u = new NodoUsuario(usuario, nombres, apellidos, password, rol);
                grafo.agregarUsuario(u);
            }
            br.close();

            // FASE 2: ARISTAS (amistades)
            BufferedReader br2 = new BufferedReader(new FileReader(archivo));
            String linea2;

            while ((linea2 = br2.readLine()) != null) {
                String[] d = linea2.split("\\|");
                if (d.length < 6 || d[5].isEmpty()) continue;

                String usuario = d[0];
                String[] amigos = d[5].split(",");

                for (String a : amigos) {
                    if (!a.trim().isEmpty()) {
                        grafo.agregarAmistad(usuario, a.trim());
                    }
                }
            }
            br2.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void guardarTodo(GrafoUsuarios grafo) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO));

            NodoUsuario aux = grafo.getListaUsuarios().getCabeza();
            while (aux != null) {
                bw.write(
                        aux.getUsuario() + "|" +
                        aux.getNombres() + "|" +
                        aux.getApellidos() + "|" +
                        aux.getPassword() + "|" +
                        aux.getRol() + "|" +
                        aux.obtenerAmigosComoTexto()
                );
                bw.newLine();
                aux = aux.getSiguiente();
            }

            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Registro inicial (sin amigos)
    public static void guardarUsuario(NodoUsuario u) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO, true));
            bw.write(
                    u.getUsuario() + "|" +
                    u.getNombres() + "|" +
                    u.getApellidos() + "|" +
                    u.getPassword() + "|" +
                    u.getRol() + "|"
            );
            bw.newLine();
            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

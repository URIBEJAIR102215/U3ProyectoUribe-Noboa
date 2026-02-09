package modelo;

public class ListaUsuarios {

    private NodoUsuario cabeza;

    public ListaUsuarios() {
        cabeza = null;
    }

    public void insertar(NodoUsuario nuevo) {
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoUsuario aux = cabeza;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
    }

    public NodoUsuario buscar(String usuario) {
        NodoUsuario aux = cabeza;
        while (aux != null) {
            if (aux.getUsuario().equals(usuario)) {
                return aux;
            }
            aux = aux.getSiguiente();
        }
        return null;
    }

    public boolean existe(String usuario) {
        return buscar(usuario) != null;
    }

    public NodoUsuario getCabeza() {
        return cabeza;
    }

    public int contar() {
        int cont = 0;
        NodoUsuario aux = cabeza;
        while (aux != null) {
            cont++;
            aux = aux.getSiguiente();
        }
        return cont;
    }
}

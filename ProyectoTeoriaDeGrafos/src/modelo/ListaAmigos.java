package modelo;

public class ListaAmigos {

    private NodoAmigo cabeza;

    public ListaAmigos() {
        cabeza = null;
    }

    public NodoAmigo getCabeza() {
        return cabeza;
    }

    public boolean existe(String usuario) {
        NodoAmigo aux = cabeza;
        while (aux != null) {
            if (aux.getRef().getUsuario().equals(usuario)) return true;
            aux = aux.getSiguiente();
        }
        return false;
    }

    public void insertar(NodoUsuario u) {
        if (u == null) return;

        NodoAmigo nuevo = new NodoAmigo(u);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoAmigo aux = cabeza;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
    }

    public int contar() {
        int c = 0;
        NodoAmigo aux = cabeza;
        while (aux != null) {
            c++;
            aux = aux.getSiguiente();
        }
        return c;
    }

    // eliminar amigo por usuario (devuelve true si eliminó)
    public boolean eliminar(String usuario) {
        if (cabeza == null) return false;

        if (cabeza.getRef().getUsuario().equals(usuario)) {
            cabeza = cabeza.getSiguiente();
            return true;
        }

        NodoAmigo ant = cabeza;
        NodoAmigo act = cabeza.getSiguiente();

        while (act != null) {
            if (act.getRef().getUsuario().equals(usuario)) {
                ant.setSiguiente(act.getSiguiente());
                return true;
            }
            ant = act;
            act = act.getSiguiente();
        }
        return false;
    }
}

package modelo;

public class ListaString {

    private static class Nodo {
        String dato;
        Nodo sig;

        Nodo(String dato) {
            this.dato = dato;
            this.sig = null;
        }
    }

    private Nodo cabeza;

    public ListaString() {
        cabeza = null;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public void agregarFinal(String dato) {
        Nodo n = new Nodo(dato);
        if (cabeza == null) {
            cabeza = n;
            return;
        }
        Nodo aux = cabeza;
        while (aux.sig != null) aux = aux.sig;
        aux.sig = n;
    }

    public boolean contiene(String dato) {
        Nodo aux = cabeza;
        while (aux != null) {
            if (aux.dato.equals(dato)) return true;
            aux = aux.sig;
        }
        return false;
    }

    public void eliminarUltimo() {
        if (cabeza == null) return;
        if (cabeza.sig == null) {
            cabeza = null;
            return;
        }
        Nodo aux = cabeza;
        while (aux.sig.sig != null) aux = aux.sig;
        aux.sig = null;
    }

    public int contar() {
        int c = 0;
        Nodo aux = cabeza;
        while (aux != null) {
            c++;
            aux = aux.sig;
        }
        return c;
    }

    public String toRutaFlechas() {
        String r = "";
        Nodo aux = cabeza;
        while (aux != null) {
            r += aux.dato;
            if (aux.sig != null) r += " -> ";
            aux = aux.sig;
        }
        return r;
    }
}

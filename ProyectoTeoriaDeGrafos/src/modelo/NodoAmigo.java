package modelo;

public class NodoAmigo {
    private NodoUsuario ref;
    private NodoAmigo siguiente;

    public NodoAmigo(NodoUsuario ref) {
        this.ref = ref;
        this.siguiente = null;
    }

    public NodoUsuario getRef() {
        return ref;
    }

    public NodoAmigo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoAmigo siguiente) {
        this.siguiente = siguiente;
    }
}

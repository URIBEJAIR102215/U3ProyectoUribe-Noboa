package modelo;

public class PilaUsuarios {

    private static class NodoPila {
        NodoUsuario ref;
        NodoPila sig;

        NodoPila(NodoUsuario ref) {
            this.ref = ref;
            this.sig = null;
        }
    }

    private NodoPila cima;

    public PilaUsuarios() {
        cima = null;
    }

    public void push(NodoUsuario u) {
        if (u == null) return;
        NodoPila n = new NodoPila(u);
        n.sig = cima;
        cima = n;
    }

    public NodoUsuario pop() {
        if (cima == null) return null;
        NodoUsuario r = cima.ref;
        cima = cima.sig;
        return r;
    }

    public boolean estaVacia() {
        return cima == null;
    }
}

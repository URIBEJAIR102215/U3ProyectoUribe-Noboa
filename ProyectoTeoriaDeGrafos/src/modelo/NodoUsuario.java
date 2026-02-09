package modelo;

public class NodoUsuario {

    private String usuario;
    private String nombres;
    private String apellidos;
    private String password;
    private String rol;

    // Amigos ya NO usan ListaUsuarios (evita romper enlaces)
    private ListaAmigos listaAmigos;

    // Este puntero SOLO se usa para la lista global de usuarios
    private NodoUsuario siguiente;

    public NodoUsuario(String usuario, String nombres, String apellidos, String password, String rol) {
        this.usuario = usuario;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.password = password;
        this.rol = rol;
        this.listaAmigos = new ListaAmigos();
        this.siguiente = null;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getPassword() {
        return password;
    }

    public String getRol() {
        return rol;
    }

    public ListaAmigos getListaAmigos() {
        return listaAmigos;
    }

    public NodoUsuario getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoUsuario siguiente) {
        this.siguiente = siguiente;
    }

    // amigos como "a,b,c"
    public String obtenerAmigosComoTexto() {
        String texto = "";
        NodoAmigo aux = listaAmigos.getCabeza();

        while (aux != null) {
            texto += aux.getRef().getUsuario();
            if (aux.getSiguiente() != null) texto += ",";
            aux = aux.getSiguiente();
        }
        return texto;
    }
}

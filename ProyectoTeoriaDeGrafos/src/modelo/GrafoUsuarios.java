package modelo;

public class GrafoUsuarios {

    private ListaUsuarios listaUsuarios;

    public GrafoUsuarios() {
        listaUsuarios = new ListaUsuarios();
    }

    public void agregarUsuario(NodoUsuario usuario) {
        if (!listaUsuarios.existe(usuario.getUsuario())) {
            listaUsuarios.insertar(usuario);
        }
    }

    public NodoUsuario buscarUsuario(String usuario) {
        return listaUsuarios.buscar(usuario);
    }

    public boolean validarLogin(String usuario, String password) {
        NodoUsuario u = buscarUsuario(usuario);
        return u != null && u.getPassword().equals(password);
    }

    public String obtenerRol(String usuario) {
        NodoUsuario u = buscarUsuario(usuario);
        return (u != null) ? u.getRol() : null;
    }

    public void agregarAmistad(String u1, String u2) {
        if (u1 == null || u2 == null) return;
        if (u1.equals(u2)) return;

        NodoUsuario n1 = buscarUsuario(u1);
        NodoUsuario n2 = buscarUsuario(u2);

        if (n1 == null || n2 == null) return;

        if (!n1.getListaAmigos().existe(u2)) {
            n1.getListaAmigos().insertar(n2);
        }
        if (!n2.getListaAmigos().existe(u1)) {
            n2.getListaAmigos().insertar(n1);
        }
    }

    public ListaUsuarios getListaUsuarios() {
        return listaUsuarios;
    }

    // DFS: CAMINO ENTRE USUARIOS
    public String encontrarCaminoDFS(String origen, String destino) {
        NodoUsuario o = buscarUsuario(origen);
        NodoUsuario d = buscarUsuario(destino);
        if (o == null || d == null) return null;

        ListaString visitados = new ListaString();
        ListaString camino = new ListaString();

        boolean ok = dfs(o, destino, visitados, camino);
        return ok ? camino.toRutaFlechas() : null;
    }

    private boolean dfs(NodoUsuario actual, String destino, ListaString visitados, ListaString camino) {
        visitados.agregarFinal(actual.getUsuario());
        camino.agregarFinal(actual.getUsuario());

        if (actual.getUsuario().equals(destino)) return true;

        NodoAmigo aux = actual.getListaAmigos().getCabeza();
        while (aux != null) {
            NodoUsuario vecino = aux.getRef();
            if (!visitados.contiene(vecino.getUsuario())) {
                if (dfs(vecino, destino, visitados, camino)) return true;
            }
            aux = aux.getSiguiente();
        }

        camino.eliminarUltimo(); // backtracking
        return false;
    }
    
 // DFS: CAMINO + SALTOS
 public ResultadoCamino encontrarCaminoDFSConSaltos(String origen, String destino) {
     NodoUsuario o = buscarUsuario(origen);
     NodoUsuario d = buscarUsuario(destino);
     if (o == null || d == null) return null;

     ListaString visitados = new ListaString();
     ListaString camino = new ListaString();

     boolean ok = dfs(o, destino, visitados, camino);
     if (!ok) return null;

     String ruta = camino.toRutaFlechas();
     int nodosEnRuta = camino.contar();
     int saltos = (nodosEnRuta > 0) ? (nodosEnRuta - 1) : 0;

     return new ResultadoCamino(ruta, saltos);
 }
 
//ELIMINAR AMISTAD (ARISTA)
public void eliminarAmistad(String u1, String u2) {
  if (u1 == null || u2 == null) return;
  if (u1.equals(u2)) return;

  NodoUsuario n1 = buscarUsuario(u1);
  NodoUsuario n2 = buscarUsuario(u2);

  if (n1 == null || n2 == null) return;

  // borra en ambos sentidos
  n1.getListaAmigos().eliminar(u2);
  n2.getListaAmigos().eliminar(u1);
}

//AMIGOS COMUNES (INTERSECCIÓN)
//devuelve texto listo para UI
public String amigosComunes(String u1, String u2) {
  NodoUsuario a = buscarUsuario(u1);
  NodoUsuario b = buscarUsuario(u2);
  if (a == null || b == null) return "";

  String texto = "";
  NodoAmigo auxA = a.getListaAmigos().getCabeza();

  while (auxA != null) {
      String cand = auxA.getRef().getUsuario();
      if (b.getListaAmigos().existe(cand)) {
          texto += "- " + cand + "\n";
      }
      auxA = auxA.getSiguiente();
  }

  return texto;
}


}

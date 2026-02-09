package modelo;

public class ResultadoCamino {
    private String ruta;
    private int saltos;

    public ResultadoCamino(String ruta, int saltos) {
        this.ruta = ruta;
        this.saltos = saltos;
    }

    public String getRuta() {
        return ruta;
    }

    public int getSaltos() {
        return saltos;
    }
}

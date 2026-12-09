package CompetenciaAtletismo;

public class Prueba {

    private String nombre;
    private int minimo;
    private int minimoResultado;
    private int maximoResultado;
    private boolean menorEsMejor;

    public Prueba(
            String nombre,
            int minimo,
            int minimoResultado,
            int maximoResultado,
            boolean menorEsMejor) {

        this.nombre = nombre;
        this.minimo = minimo;
        this.minimoResultado = minimoResultado;
        this.maximoResultado = maximoResultado;
        this.menorEsMejor = menorEsMejor;
    }

    public boolean cumple(int resultado) {

        if (menorEsMejor) {
            return resultado < minimo;
        }

        return resultado >= minimo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getMinimoResultado() {
        return minimoResultado;
    }

    public int getMaximoResultado() {
        return maximoResultado;
    }
}
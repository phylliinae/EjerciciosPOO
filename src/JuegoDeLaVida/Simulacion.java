package JuegoDeLaVida;

public class Simulacion {
    private Tablero tablero;
    private int generacion;
    private boolean[][] estadosIniciales;

    public Simulacion(Tablero tablero) {
        // Recibe un tablero que existe independientemente de la simulación.
        this.tablero = tablero;
        generacion = 0;
        estadosIniciales = tablero.copiarEstados();
    }

    public Tablero getTablero() { return tablero; }
    public int getGeneracion() { return generacion; }

    public void avanzarGeneracion(ReglaEvolucion regla) {
        tablero.avanzarGeneracion(regla);
        generacion++;
    }

    public void reiniciar() {
        tablero.restaurarEstados(estadosIniciales);
        generacion = 0;
    }
}

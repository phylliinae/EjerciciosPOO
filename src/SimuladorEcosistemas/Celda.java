package SimuladorEcosistemas;

public class Celda {
    private int fila;
    private int columna;
    private SerVivo habitante;

    public Celda(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int getFila() { return fila; }
    public int getColumna() { return columna; }
    public SerVivo getHabitante() { return habitante; }
    public boolean estaVacia() { return habitante == null; }
    public void establecerHabitante(SerVivo habitante) { this.habitante = habitante; }
    public void vaciar() { habitante = null; }
}

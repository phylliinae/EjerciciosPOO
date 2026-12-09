package SimuladorEcosistemas;

public class Simulacion {
    private Ecosistema ecosistema;
    private int turno;
    private char[][] configuracionInicial;

    public Simulacion(Ecosistema ecosistema) {
        // Agregación: recibe un ecosistema creado fuera de esta clase.
        this.ecosistema = ecosistema;
        turno = 0;
        configuracionInicial = new char[ecosistema.getFilas()][ecosistema.getColumnas()];
        for (int fila = 0; fila < ecosistema.getFilas(); fila++) {
            for (int columna = 0; columna < ecosistema.getColumnas(); columna++) {
                Celda celda = ecosistema.obtenerCelda(fila, columna);
                if (!celda.estaVacia()) {
                    configuracionInicial[fila][columna] = celda.getHabitante().getSimbolo();
                }
            }
        }
    }

    public Ecosistema getEcosistema() { return ecosistema; }
    public int getTurno() { return turno; }

    public void avanzarTurno() {
        ecosistema.avanzarTurno();
        turno++;
    }

    public void reiniciar() {
        ecosistema.limpiar();
        turno = 0;
        // Reconstruye las especies en las mismas posiciones iniciales.
        for (int fila = 0; fila < ecosistema.getFilas(); fila++) {
            for (int columna = 0; columna < ecosistema.getColumnas(); columna++) {
                Celda celda = ecosistema.obtenerCelda(fila, columna);
                char simbolo = configuracionInicial[fila][columna];
                if (simbolo == 'P') {
                    celda.establecerHabitante(new Planta());
                } else if (simbolo == 'H') {
                    celda.establecerHabitante(new Herbivoro(12));
                } else if (simbolo == 'C') {
                    celda.establecerHabitante(new Carnivoro(12));
                }
            }
        }
    }
}

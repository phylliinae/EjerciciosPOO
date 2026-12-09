package JuegoDeLaVida;

public class Tablero {
    private int filas;
    private int columnas;
    private Celula[][] celulas;

    public Tablero(int filas, int columnas) {
        // Las dimensiones ya fueron validadas por la aplicación.
        this.filas = filas;
        this.columnas = columnas;
        celulas = new Celula[filas][columnas];
        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                celulas[fila][columna] = new Celula();
            }
        }
    }

    public int getFilas() { return filas; }
    public int getColumnas() { return columnas; }

    public boolean esPosicionValida(int fila, int columna) {
        return fila >= 0 && fila < filas && columna >= 0 && columna < columnas;
    }

    public boolean estaViva(int fila, int columna) {
        // Fuera del tablero no hay células vivas: los bordes no se conectan.
        if (!esPosicionValida(fila, columna)) {
            return false;
        }
        return celulas[fila][columna].estaViva();
    }

    public void establecerEstado(int fila, int columna, boolean viva) {
        if (esPosicionValida(fila, columna)) {
            celulas[fila][columna].establecerEstado(viva);
        }
    }

    public int contarVecinosVivos(int fila, int columna) {
        int cantidad = 0;
        for (int desplazamientoFila = -1; desplazamientoFila <= 1; desplazamientoFila++) {
            for (int desplazamientoColumna = -1; desplazamientoColumna <= 1; desplazamientoColumna++) {
                if (desplazamientoFila != 0 || desplazamientoColumna != 0) {
                    if (estaViva(fila + desplazamientoFila, columna + desplazamientoColumna)) {
                        cantidad++;
                    }
                }
            }
        }
        return cantidad;
    }

    public void avanzarGeneracion(ReglaEvolucion regla) {
        boolean[][] siguientesEstados = new boolean[filas][columnas];
        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                int vecinos = contarVecinosVivos(fila, columna);
                siguientesEstados[fila][columna] = regla.calcularSiguienteEstado(estaViva(fila, columna), vecinos);
            }
        }
        // Se actualiza después de calcular TODO: no se mezclan generaciones.
        restaurarEstados(siguientesEstados);
    }

    public int contarVivas() {
        int cantidad = 0;
        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                if (estaViva(fila, columna)) {
                    cantidad++;
                }
            }
        }
        return cantidad;
    }

    public int contarMuertas() {
        return filas * columnas - contarVivas();
    }

    public boolean[][] copiarEstados() {
        boolean[][] copia = new boolean[filas][columnas];
        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                copia[fila][columna] = estaViva(fila, columna);
            }
        }
        return copia;
    }

    public void restaurarEstados(boolean[][] estados) {
        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                establecerEstado(fila, columna, estados[fila][columna]);
            }
        }
    }

    public void limpiar() {
        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                establecerEstado(fila, columna, false);
            }
        }
    }
}

package ConcursoDardos;

public class Competidor {
    private int numero;
    // Cada fila representa una ronda y cada columna un lanzamiento.
    private int[][] lanzamientos = new int[3][10];
    private int[] totales = new int[3];

    public Competidor(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public boolean registrarLanzamiento(int ronda, int tiro, int puntos) {
        if (puntos < 0 || puntos > 20 || puntos % 5 != 0) {
            return false;
        }
        lanzamientos[ronda][tiro] = puntos;
        return true;
    }

    public int detPuntaje(int ronda, int tiro) {
        return lanzamientos[ronda][tiro];
    }

    public int totalPts(int ronda) {
        int suma = 0;
        for (int tiro = 0; tiro < lanzamientos[ronda].length; tiro++) {
            suma += detPuntaje(ronda, tiro);
        }
        totales[ronda] = suma;
        return suma;
    }

    public int ptjeJugador() {
        // El puntaje final corresponde únicamente a la mejor ronda.
        int mejor = 0;
        for (int ronda = 0; ronda < totales.length; ronda++) {
            totalPts(ronda);
            if (totales[ronda] > mejor) {
                mejor = totales[ronda];
            }
        }
        return mejor;
    }
}

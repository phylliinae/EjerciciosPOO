package CompetenciaAtletismo;

public class Deportista {

    private int puntaje;

    public Deportista() {
        puntaje = 0;
    }

    public void sumarPuntos(int puntos) {
        puntaje += puntos;
    }

    public int getPuntaje() {
        return puntaje;
    }
}
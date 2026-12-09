package CompetenciaAtletismo;

public class Evaluador {

    public int calcularPuntos(boolean cumple, int intento) {

        if (!cumple) {
            return 0;
        }

        if (intento == 1) {
            return 15;
        }

        if (intento == 2) {
            return 10;
        }

        return 5;
    }

    public double calcularNota(int puntaje) {

        if (puntaje >= 27) {
            return (1.0 / 9) * puntaje + 1;
        }

        return (1.0 / 6) * puntaje - 0.5;
    }

    public boolean aprobo(double nota) {
        return nota >= 4.0;
    }
}
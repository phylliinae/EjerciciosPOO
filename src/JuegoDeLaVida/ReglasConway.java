package JuegoDeLaVida;

public class ReglasConway implements ReglaEvolucion {
    @Override
    public boolean calcularSiguienteEstado(boolean viva, int vecinosVivos) {
        if (viva) {
            return vecinosVivos == 2 || vecinosVivos == 3;
        }
        return vecinosVivos == 3;
    }
}

package JuegoDeLaVida;

public class Celula {
    private boolean viva;

    public Celula() {
        viva = false;
    }

    public boolean estaViva() {
        return viva;
    }

    public void establecerEstado(boolean viva) {
        this.viva = viva;
    }
}

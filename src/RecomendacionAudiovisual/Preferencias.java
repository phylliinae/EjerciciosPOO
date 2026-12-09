package RecomendacionAudiovisual;

public class Preferencias {
    private String generoFavorito;
    private String tipoFavorito;
    private int tiempoDisponible;
    private double valoracionMinima;

    public Preferencias(String generoFavorito, String tipoFavorito, int tiempoDisponible, double valoracionMinima) {
        this.generoFavorito = generoFavorito;
        this.tipoFavorito = tipoFavorito;
        this.tiempoDisponible = tiempoDisponible;
        this.valoracionMinima = valoracionMinima;
    }

    public String getGeneroFavorito() {
        return generoFavorito;
    }

    public String getTipoFavorito() {
        return tipoFavorito;
    }

    public int getTiempoDisponible() {
        return tiempoDisponible;
    }

    public double getValoracionMinima() {
        return valoracionMinima;
    }
}

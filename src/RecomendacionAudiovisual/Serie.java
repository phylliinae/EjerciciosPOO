package RecomendacionAudiovisual;

public class Serie extends ContenidoAudiovisual {
    private int temporadas;
    private int episodios;
    private int duracionEpisodio;

    public Serie(String identificador, String titulo, String genero, int edadMinima, double valoracion, int temporadas, int episodios, int duracionEpisodio) {
        super(identificador, titulo, genero, edadMinima, valoracion);
        this.temporadas = temporadas;
        this.episodios = episodios;
        this.duracionEpisodio = duracionEpisodio;
    }

    public int getTemporadas() {
        return temporadas;
    }

    public int getEpisodios() {
        return episodios;
    }

    @Override
    public String getTipo() {
        return "Serie";
    }

    @Override
    public int getDuracion() {
        return duracionEpisodio;
    }

    @Override
    public String obtenerInformacion() {
        return obtenerDatosGenerales() + " | Temporadas: " + temporadas + " | Episodios totales: " + episodios + " | Duración por episodio: " + duracionEpisodio + " min";
    }
}

package RecomendacionAudiovisual;

public class Documental extends ContenidoAudiovisual {
    private int duracionMinutos;
    private String tematica;

    public Documental(String identificador, String titulo, String genero, int edadMinima, double valoracion, int duracionMinutos, String tematica) {
        super(identificador, titulo, genero, edadMinima, valoracion);
        this.duracionMinutos = duracionMinutos;
        this.tematica = tematica;
    }

    public String getTematica() {
        return tematica;
    }

    @Override
    public String getTipo() {
        return "Documental";
    }

    @Override
    public int getDuracion() {
        return duracionMinutos;
    }

    @Override
    public String obtenerInformacion() {
        return obtenerDatosGenerales() + " | Duración: " + duracionMinutos + " min | Temática: " + tematica;
    }
}

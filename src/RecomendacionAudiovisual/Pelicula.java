package RecomendacionAudiovisual;

public class Pelicula extends ContenidoAudiovisual {
    private int duracionMinutos;

    public Pelicula(String identificador, String titulo, String genero, int edadMinima, double valoracion, int duracionMinutos) {
        super(identificador, titulo, genero, edadMinima, valoracion);
        this.duracionMinutos = duracionMinutos;
    }

    @Override
    public String getTipo() {
        return "Película";
    }

    @Override
    public int getDuracion() {
        return duracionMinutos;
    }

    @Override
    public String obtenerInformacion() {
        return obtenerDatosGenerales() + " | Duración: " + duracionMinutos + " min";
    }
}

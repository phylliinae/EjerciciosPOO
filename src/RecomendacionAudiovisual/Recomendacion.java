package RecomendacionAudiovisual;

public class Recomendacion {
    private ContenidoAudiovisual contenido;
    private int puntaje;

    public Recomendacion(ContenidoAudiovisual contenido, int puntaje) {
        this.contenido = contenido;
        this.puntaje = puntaje;
    }

    public ContenidoAudiovisual getContenido() {
        return contenido;
    }

    public int getPuntaje() {
        return puntaje;
    }
}

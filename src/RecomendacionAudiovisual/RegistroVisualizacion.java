package RecomendacionAudiovisual;

public class RegistroVisualizacion {
    private ContenidoAudiovisual contenido;

     RegistroVisualizacion(ContenidoAudiovisual contenido) {
        this.contenido = contenido;
    }

    public ContenidoAudiovisual getContenido() {
        return contenido;
    }
}

package RecomendacionAudiovisual;

public interface EstrategiaRecomendacion {
    int calcularPuntaje(ContenidoAudiovisual contenido, Preferencias preferencias);
}

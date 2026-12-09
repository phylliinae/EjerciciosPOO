package RecomendacionAudiovisual;

public class EstrategiaPersonalizada implements EstrategiaRecomendacion {
    private static final int PUNTOS_GENERO = 40;
    private static final int PUNTOS_TIPO = 25;
    private static final int PUNTOS_TIEMPO = 20;
    private static final int PUNTOS_VALORACION = 15;

    @Override
    public int calcularPuntaje(ContenidoAudiovisual contenido, Preferencias preferencias) {
        int puntaje = 0;
        if (contenido.getGenero().equalsIgnoreCase(preferencias.getGeneroFavorito())) {
            puntaje += PUNTOS_GENERO;
        }
        if (contenido.getTipo().equalsIgnoreCase(preferencias.getTipoFavorito())) {
            puntaje += PUNTOS_TIPO;
        }
        if (contenido.getDuracion() <= preferencias.getTiempoDisponible()) {
            puntaje += PUNTOS_TIEMPO;
        }
        if (contenido.getValoracion() >= preferencias.getValoracionMinima()) {
            puntaje += PUNTOS_VALORACION;
        }
        return puntaje;
    }
}

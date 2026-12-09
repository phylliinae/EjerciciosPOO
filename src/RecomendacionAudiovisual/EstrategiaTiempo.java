package RecomendacionAudiovisual;

public class EstrategiaTiempo implements EstrategiaRecomendacion {
    private static final int PUNTOS_GENERO = 20;
    private static final int PUNTOS_TIPO = 15;
    private static final int PUNTOS_TIEMPO = 50;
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

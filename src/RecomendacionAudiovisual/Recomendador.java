package RecomendacionAudiovisual;

import java.util.ArrayList;

public class Recomendador {
    public ArrayList<Recomendacion> generarRecomendaciones(Usuario usuario, Catalogo catalogo, EstrategiaRecomendacion estrategia) {
        ArrayList<Recomendacion> recomendaciones = new ArrayList<>();
        if (usuario == null) {
            return recomendaciones;
        }
        if (!usuario.tienePreferencias()) {
            return recomendaciones;
        }
        if (estrategia == null) {
            return recomendaciones;
        }
        for (ContenidoAudiovisual contenido : catalogo.listarContenidos()) {
            if (usuario.getEdad() >= contenido.getEdadMinima()) {
                if (!usuario.haVisto(contenido)) {
                    int puntaje = estrategia.calcularPuntaje(contenido, usuario.getPreferencias());
                    recomendaciones.add(new Recomendacion(contenido, puntaje));
                }
            }
        }
        ordenarRecomendaciones(recomendaciones);
        return recomendaciones;
    }
    private void ordenarRecomendaciones(ArrayList<Recomendacion> recomendaciones) {
        // Burbuja: intercambiar vecinos solo si el segundo debe ir primero.
        for (int pasada = 0; pasada < recomendaciones.size() - 1; pasada++) {
            for (int i = 0; i < recomendaciones.size() - 1 - pasada; i++) {
                Recomendacion primera = recomendaciones.get(i);
                Recomendacion segunda = recomendaciones.get(i + 1);
                boolean intercambiar = false;
                if (segunda.getPuntaje() > primera.getPuntaje()) {
                    intercambiar = true;
                } else if (segunda.getPuntaje() == primera.getPuntaje()) {
                    if (segunda.getContenido().getValoracion() > primera.getContenido().getValoracion()) {
                        intercambiar = true;
                    }
                }
                // En empate completo no se intercambia: conserva el orden inicial.
                if (intercambiar) {
                    recomendaciones.set(i, segunda);
                    recomendaciones.set(i + 1, primera);
                }
            }
        }
    }
}

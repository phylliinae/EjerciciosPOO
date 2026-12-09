package RecomendacionAudiovisual;

import java.util.ArrayList;

public class Catalogo {
    private ArrayList<ContenidoAudiovisual> contenidos = new ArrayList<>();

    public boolean agregarContenido(ContenidoAudiovisual contenido) {
        if (contenido == null) {
            return false;
        }
        if (contenido.getIdentificador() == null) {
            return false;
        }
        if (contenido.getIdentificador().isBlank()) {
            return false;
        }
        if (buscarContenido(contenido.getIdentificador()) != null) {
            return false;
        }
        if (contenido.getEdadMinima() < 0) {
            return false;
        }
        if (contenido.getDuracion() <= 0) {
            return false;
        }
        if (!(contenido.getValoracion() >= 1 && contenido.getValoracion() <= 5)) {
            return false;
        }
        contenidos.add(contenido);
        return true;
    }
    public ContenidoAudiovisual buscarContenido(String identificador) {
        for (ContenidoAudiovisual contenido : contenidos) {
            if (contenido.getIdentificador().equalsIgnoreCase(identificador)) {
                return contenido;
            }
        }
        return null;
    }
    public ArrayList<ContenidoAudiovisual> listarContenidos() {
        return new ArrayList<>(contenidos);
    }
    public ArrayList<String> listarGeneros() {
        ArrayList<String> generos = new ArrayList<>();
        for (ContenidoAudiovisual contenido : contenidos) {
            if (!generos.contains(contenido.getGenero())) {
                generos.add(contenido.getGenero());
            }
        }
        return generos;
    }
    public ArrayList<String> listarTipos() {
        ArrayList<String> tipos = new ArrayList<>();
        tipos.add("Película");
        tipos.add("Serie");
        tipos.add("Documental");
        return tipos;
    }
}

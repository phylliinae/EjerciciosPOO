package GestorMusica;

import java.util.ArrayList;
import java.util.List;

public class BibliotecaMusical {

    private List<Cancion> canciones;

    public BibliotecaMusical() {
        canciones = new ArrayList<>();
    }

    public void agregarCancion(Cancion cancion) {
        canciones.add(cancion);
    }

    public void mostrarCanciones() {
        for (Cancion cancion : canciones) {
            cancion.mostrarInformacion();
            System.out.println("----------------");
        }
    }

    public void buscarCancion(String titulo) {
        for (Cancion cancion : canciones) {
            if (cancion.getTitulo().equalsIgnoreCase(titulo)) {
                cancion.mostrarInformacion();
                return;
            }
        }

        System.out.println("Canción no encontrada.");
    }
}

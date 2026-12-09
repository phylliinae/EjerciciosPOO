package GestorMusica;

public class Cancion {

    private String titulo;
    private int duracion;
    private Artista artista;

    public Cancion(String titulo, int duracion, Artista artista) {
        this.titulo = titulo;
        this.duracion = duracion;
        this.artista = artista;
    }

    public String getTitulo() {
        return titulo;
    }

    public void mostrarInformacion() {
        System.out.println("Título: " + titulo);
        System.out.println("Duración: " + duracion + " segundos");
        System.out.println("Artista: " + artista.getNombre());
    }
}
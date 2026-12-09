package GestorMusica;

public class Main {

    public static void main(String[] args) {

        Artista artista1 = new Artista("Shakira", "Pop");
        Artista artista2 = new Artista("Queen", "Rock");

        Cancion cancion1 = new Cancion(
                "Antologia", 270, artista1
        );

        Cancion cancion2 = new Cancion(
                "Bohemian Rhapsody", 355, artista2
        );

        BibliotecaMusical biblioteca = new BibliotecaMusical();

        biblioteca.agregarCancion(cancion1);
        biblioteca.agregarCancion(cancion2);

        System.out.println("MI BIBLIOTECA MUSICAL");
        biblioteca.mostrarCanciones();

        System.out.println("BUSCAR CANCION");
        biblioteca.buscarCancion("Antologia");
    }
}
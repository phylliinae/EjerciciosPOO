package RecomendacionAudiovisual;

public class DatosIniciales {
    public static Catalogo crearCatalogo() {
        Catalogo catalogo = new Catalogo();
        catalogo.agregarContenido(new Pelicula("01", "Más allá del universo", "Ciencia ficción", 14, 4.8, 120));
        catalogo.agregarContenido(new Serie("02", "Ciudad oculta", "Misterio", 16, 4.5, 2, 16, 45));
        catalogo.agregarContenido(new Documental("03", "Océanos profundos", "Naturaleza", 7, 4.7, 60, "Vida marina"));
        catalogo.agregarContenido(new Pelicula("04", "El último planeta", "Ciencia ficción", 14, 4.2, 90));
        catalogo.agregarContenido(new Serie("05", "Una vida diferente", "Drama", 14, 4.6, 3, 30, 30));
        catalogo.agregarContenido(new Documental("06", "Secretos del espacio", "Ciencia ficción", 7, 4.9, 50, "Exploración espacial"));
        return catalogo;
    }
}

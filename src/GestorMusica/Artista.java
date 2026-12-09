package GestorMusica;

public class Artista {

    //los atributos solo se pueden acceder directamente desde la propia clase
    private String nombre;
    private String genero;

    public Artista(String nombre, String genero) {
        this.nombre = nombre;
        this.genero = genero; //diferencia el atributo del objeto del parámetro recibido
    }

    //permite utilizar el constructor y los métodos desde otras clases
    public String getNombre(){
        return nombre;
    }

    //permiten consultar los atributos desde otras clases
    public String getGenero(){
        return genero;
    }

    public void mostrarInformacion() {
        System.out.println("Artista: " + nombre);
        System.out.println("Género: " + genero);
    }
}

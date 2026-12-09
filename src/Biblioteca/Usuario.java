package Biblioteca;

// Clase Usuario: representa a una persona registrada en la biblioteca.
// Contiene un contador (librosPrestados) que indica cuántos libros tiene prestados.
public class Usuario {

    // Atributos de la clase.
    private int codigo;
    private String nombre;
    private int edad;

    // Contador: cuántos libros tiene prestados el usuario en este momento.
    private int librosPrestados;

    // Constructor con parámetros.
    public Usuario(int codigo, String nombre, int edad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.edad = edad;
        this.librosPrestados = 0; // el contador inicia en cero
    }

    // Métodos "getter": devuelven el valor de un atributo.
    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public int getLibrosPrestados() {
        return librosPrestados;
    }

    // Contador: aumenta cuando el usuario toma un libro prestado.
    public void incrementarPrestamos() {
        librosPrestados++;
    }

    // Contador: disminuye cuando el usuario devuelve un libro.
    public void decrementarPrestamos() {
        librosPrestados--;
    }

    // Método sin valor de retorno: muestra la información del usuario.
    public void mostrarInformacion() {
        System.out.println("Código " + codigo + " | " + nombre + " | Edad " + edad
                + " | Libros prestados: " + librosPrestados);
    }
}

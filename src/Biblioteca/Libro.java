package Biblioteca;

// Clase Libro: representa un libro de la biblioteca.
// Demuestra: clase, atributos, constructor con parámetros,
// métodos con valor de retorno (getters) y métodos sin valor de retorno.
public class Libro {

    // Atributos (variables de instancia) de la clase.
    private int codigo;
    private String titulo;
    private String autor;
    private int anio;            // año de publicación
    private boolean disponible;  // true = disponible, false = prestado

    // Constructor con parámetros: al registrarse, el libro queda disponible.
    public Libro(int codigo, String titulo, String autor, int anio) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.disponible = true;
    }

    // Métodos "getter": devuelven el valor de un atributo.
    public int getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnio() {
        return anio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    // Métodos que modifican el estado del libro.
    public void marcarPrestado() {
        disponible = false;
    }

    public void marcarDisponible() {
        disponible = true;
    }

    // Método sin valor de retorno: muestra la información del libro.
    public void mostrarInformacion() {
        String estado;

        // if/else: convierte el estado a texto para mostrarlo.
        if (disponible) {
            estado = "Disponible";
        } else {
            estado = "Prestado";
        }

        System.out.println("Código " + codigo + " | " + titulo + " | " + autor
                + " | Año " + anio + " | " + estado);
    }
}

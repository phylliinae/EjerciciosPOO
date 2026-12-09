package Biblioteca;

// Clase Prestamo: representa el préstamo de un libro a un usuario.
// Un objeto Prestamo relaciona un Libro con un Usuario y guarda los días.
public class Prestamo {

    // Atributos de la clase.
    private Libro libro;
    private Usuario usuario;
    private int dias;
    private boolean activo; // true = préstamo vigente, false = devuelto

    // Constructor con parámetros: al crear el préstamo queda activo.
    public Prestamo(Libro libro, Usuario usuario, int dias) {
        this.libro = libro;
        this.usuario = usuario;
        this.dias = dias;
        this.activo = true;
    }

    // Métodos "getter": devuelven el valor de un atributo.
    public Libro getLibro() {
        return libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public int getDias() {
        return dias;
    }

    public boolean isActivo() {
        return activo;
    }

    // Método que finaliza el préstamo (cuando se devuelve el libro).
    public void finalizar() {
        activo = false;
    }
}

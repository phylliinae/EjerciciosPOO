package RegistroLibros;

public class Catalogo {
    private Libro[] libros = new Libro[5];
    private int cantidad = 0;

    public boolean estaLleno() {
        return cantidad == libros.length;
    }

    public Libro buscar(String codigo) {
        // Solo recorremos las posiciones que ya tienen un libro.
        for (int i = 0; i < cantidad; i++) {
            if (libros[i].getCodigo().equalsIgnoreCase(codigo)) {
                return libros[i];
            }
        }
        return null;
    }

    public boolean registrar(Libro libro) {
        if (estaLleno() || buscar(libro.getCodigo()) != null) {
            return false;
        }

        // Antes de aumentar el contador, cantidad indica la primera posición libre.
        libros[cantidad] = libro;
        cantidad++;
        return true;
    }

    public int getCantidad() {
        return cantidad;
    }

    public Libro obtenerLibro(int indice) {
        if (indice < 0 || indice >= cantidad) {
            return null;
        }
        return libros[indice];
    }
}

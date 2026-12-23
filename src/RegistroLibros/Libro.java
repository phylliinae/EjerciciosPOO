package RegistroLibros;

public class Libro {
    private String codigo;
    private String titulo;

    public Libro(String codigo, String titulo) {
        this.codigo = codigo;
        this.titulo = titulo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }
}

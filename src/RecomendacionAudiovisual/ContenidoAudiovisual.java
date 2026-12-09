package RecomendacionAudiovisual;

public abstract class ContenidoAudiovisual {
    private String identificador;
    private String titulo;
    private String genero;
    private int edadMinima;
    private double valoracion;

    public ContenidoAudiovisual(String identificador, String titulo, String genero, int edadMinima, double valoracion) {
        this.identificador = identificador;
        this.titulo = titulo;
        this.genero = genero;
        this.edadMinima = edadMinima;
        this.valoracion = valoracion;
    }

    public String getIdentificador() {
        return identificador;
    }
    public String getTitulo() {
        return titulo;
    }
    public String getGenero() {
        return genero;
    }
    public int getEdadMinima() {
        return edadMinima;
    }
    public double getValoracion() {
        return valoracion;
    }
    public abstract String getTipo();
    public abstract int getDuracion();
    public abstract String obtenerInformacion();

    protected String obtenerDatosGenerales() {
        return identificador + " | " + titulo + " | " + getTipo() + " | " + genero
                + " | Edad mínima: " + edadMinima + " | Valoración: " + valoracion;
    }
}

package JuegoDeLaVida;

public abstract class ConfiguracionInicial {
    private String nombre;

    public ConfiguracionInicial(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }

    public abstract void aplicar(Tablero tablero);
}

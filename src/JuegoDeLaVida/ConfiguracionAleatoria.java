package JuegoDeLaVida;

import java.util.Random;

public class ConfiguracionAleatoria extends ConfiguracionInicial {
    private int porcentajeVivas;

    public ConfiguracionAleatoria(int porcentajeVivas) {
        super("Aleatoria");
        this.porcentajeVivas = porcentajeVivas;
    }

    @Override
    public void aplicar(Tablero tablero) {
        Random generador = new Random();
        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            for (int columna = 0; columna < tablero.getColumnas(); columna++) {
                boolean viva = generador.nextInt(100) < porcentajeVivas;
                tablero.establecerEstado(fila, columna, viva);
            }
        }
    }
}

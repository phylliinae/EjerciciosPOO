package JuegoDeLaVida;

import java.util.ArrayList;

public class ConfiguracionManual extends ConfiguracionInicial {
    private ArrayList<Posicion> posiciones;

    public ConfiguracionManual() {
        super("Manual");
        posiciones = new ArrayList<Posicion>();
    }

    public boolean agregarPosicion(int fila, int columna, Tablero tablero) {
        if (!tablero.esPosicionValida(fila, columna)) {
            return false;
        }
        for (Posicion posicion : posiciones) {
            if (posicion.getFila() == fila && posicion.getColumna() == columna) {
                return false;
            }
        }
        posiciones.add(new Posicion(fila, columna));
        return true;
    }

    @Override
    public void aplicar(Tablero tablero) {
        tablero.limpiar();
        for (Posicion posicion : posiciones) {
            tablero.establecerEstado(posicion.getFila(), posicion.getColumna(), true);
        }
    }
}

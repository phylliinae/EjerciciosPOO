package CompetenciaAtletismo;

import java.util.Random;

public class GeneradorResultados {

    private Random random;

    public GeneradorResultados() {
        random = new Random();
    }

    public int generarResultado(Prueba prueba) {

        int minimo = prueba.getMinimoResultado();
        int maximo = prueba.getMaximoResultado();

        return random.nextInt(maximo - minimo + 1) + minimo;
    }
}
package SimuladorEcosistemas;

public class Planta extends SerVivo {
    public String getTipo() { return "Planta"; }
    public char getSimbolo() { return 'P'; }

    @Override
    public void actuar(Ecosistema ecosistema, Celda origen) {
        intentarReproducirse(ecosistema, origen);
    }

    @Override
    public void intentarReproducirse(Ecosistema ecosistema, Celda origen) {
        if (ecosistema.ocurreProbabilidad(20)) {
            Celda destino = ecosistema.elegirVaciaVecina(origen);
            if (destino != null) {
                destino.establecerHabitante(new Planta());
            }
        }
    }
}

package SimuladorEcosistemas;

public class Herbivoro extends Animal {
    public Herbivoro(int energia) { super(energia); }
    public String getTipo() { return "Herbívoro"; }
    public char getSimbolo() { return 'H'; }

    @Override
    public boolean puedeComer(SerVivo serVivo) {
        return serVivo instanceof Planta;
    }

    @Override
    public Animal crearCria() { return new Herbivoro(6); }
}

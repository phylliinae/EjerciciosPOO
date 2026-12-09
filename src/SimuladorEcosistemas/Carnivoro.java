package SimuladorEcosistemas;

public class Carnivoro extends Animal {
    public Carnivoro(int energia) { super(energia); }
    public String getTipo() { return "Carnívoro"; }
    public char getSimbolo() { return 'C'; }

    @Override
    public boolean puedeComer(SerVivo serVivo) {
        return serVivo instanceof Herbivoro;
    }

    @Override
    public Animal crearCria() { return new Carnivoro(6); }
}

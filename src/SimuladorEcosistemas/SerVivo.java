package SimuladorEcosistemas;

// Define lo que comparten plantas y animales, sin crear un ser vivo genérico.
public abstract class SerVivo implements Reproducible {
    private static int siguienteIdentificador = 1;
    private int identificador;
    private int turnosVividos;

    public SerVivo() {
        identificador = siguienteIdentificador;
        siguienteIdentificador++;
        turnosVividos = 0;
    }

    public int getIdentificador() { return identificador; }
    public int getTurnosVividos() { return turnosVividos; }
    public void cumplirTurno() { turnosVividos++; }
    public abstract String getTipo();
    public abstract char getSimbolo();
    public abstract void actuar(Ecosistema ecosistema, Celda origen);

    public String obtenerInformacion() {
        return getTipo() + " #" + identificador + " | Turnos vividos: " + turnosVividos;
    }
}

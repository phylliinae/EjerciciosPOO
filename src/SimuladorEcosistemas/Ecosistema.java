package SimuladorEcosistemas;

import java.util.ArrayList;
import java.util.Random;

public class Ecosistema {
    private Celda[][] celdas;
    private int filas;
    private int columnas;
    private Random generador;

    public Ecosistema(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        generador = new Random();
        // Composición: el ecosistema crea las celdas que forman su tablero.
        celdas = new Celda[filas][columnas];
        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                celdas[fila][columna] = new Celda(fila, columna);
            }
        }
    }

    public int getFilas() { return filas; }
    public int getColumnas() { return columnas; }

    public Celda obtenerCelda(int fila, int columna) {
        if (fila < 0 || fila >= filas || columna < 0 || columna >= columnas) {
            return null;
        }
        return celdas[fila][columna];
    }

    public ArrayList<Celda> obtenerVecinas(Celda origen) {
        ArrayList<Celda> vecinas = new ArrayList<Celda>();
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (df != 0 || dc != 0) {
                    Celda vecina = obtenerCelda(origen.getFila() + df, origen.getColumna() + dc);
                    if (vecina != null) {
                        vecinas.add(vecina);
                    }
                }
            }
        }
        return vecinas;
    }

    public Celda elegirCelda(ArrayList<Celda> opciones) {
        if (opciones.isEmpty()) {
            return null;
        }
        return opciones.get(generador.nextInt(opciones.size()));
    }

    public Celda elegirVaciaVecina(Celda origen) {
        ArrayList<Celda> vacias = new ArrayList<Celda>();
        for (Celda vecina : obtenerVecinas(origen)) {
            if (vecina.estaVacia()) {
                vacias.add(vecina);
            }
        }
        return elegirCelda(vacias);
    }

    public boolean ocurreProbabilidad(int porcentaje) {
        return generador.nextInt(100) < porcentaje;
    }

    public boolean agregarAleatoriamente(SerVivo individuo) {
        ArrayList<Celda> vacias = new ArrayList<Celda>();
        for (Celda[] fila : celdas) {
            for (Celda celda : fila) {
                if (celda.estaVacia()) {
                    vacias.add(celda);
                }
            }
        }
        Celda destino = elegirCelda(vacias);
        if (destino == null) {
            return false;
        }
        destino.establecerHabitante(individuo);
        return true;
    }

    public ArrayList<SerVivo> obtenerIndividuos() {
        ArrayList<SerVivo> individuos = new ArrayList<SerVivo>();
        for (Celda[] fila : celdas) {
            for (Celda celda : fila) {
                if (!celda.estaVacia()) {
                    individuos.add(celda.getHabitante());
                }
            }
        }
        return individuos;
    }

    public Celda buscarIndividuo(SerVivo individuo) {
        for (Celda[] fila : celdas) {
            for (Celda celda : fila) {
                if (celda.getHabitante() == individuo) {
                    return celda;
                }
            }
        }
        return null;
    }

    public void avanzarTurno() {
        // La copia contiene solo a los individuos presentes al comenzar.
        // Una cría no entra en esta lista; moverse no agrega una segunda acción.
        ArrayList<SerVivo> pendientes = obtenerIndividuos();
        while (!pendientes.isEmpty()) {
            // Orden aleatorio para no favorecer siempre a la esquina superior.
            int indice = generador.nextInt(pendientes.size());
            SerVivo individuo = pendientes.remove(indice);
            Celda ubicacion = buscarIndividuo(individuo);
            // Un individuo comido antes de su acción ya no está en el tablero.
            if (ubicacion != null) {
                individuo.cumplirTurno();
                individuo.actuar(this, ubicacion); // Polimorfismo.
            }
        }
    }

    public int contarPorSimbolo(char simbolo) {
        int cantidad = 0;
        for (SerVivo individuo : obtenerIndividuos()) {
            if (individuo.getSimbolo() == simbolo) {
                cantidad++;
            }
        }
        return cantidad;
    }

    public int contarVacias() {
        return filas * columnas - obtenerIndividuos().size();
    }

    public void limpiar() {
        for (Celda[] fila : celdas) {
            for (Celda celda : fila) {
                celda.vaciar();
            }
        }
    }
}

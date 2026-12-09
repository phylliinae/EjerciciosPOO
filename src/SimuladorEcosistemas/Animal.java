package SimuladorEcosistemas;

import java.util.ArrayList;

// Reúne la conducta común; cada especie define su alimento y sus crías.
public abstract class Animal extends SerVivo {
    private int energia;

    public Animal(int energia) {
        this.energia = energia;
    }

    public int getEnergia() { return energia; }
    public abstract boolean puedeComer(SerVivo serVivo);
    public abstract Animal crearCria();

    @Override
    public String obtenerInformacion() {
        return super.obtenerInformacion() + " | Energía: " + energia;
    }

    @Override
    public void actuar(Ecosistema ecosistema, Celda origen) {
        energia--;
        if (energia <= 0) {
            origen.vaciar();
            return;
        }

        ArrayList<Celda> alimentos = new ArrayList<Celda>();
        for (Celda vecina : ecosistema.obtenerVecinas(origen)) {
            if (!vecina.estaVacia() && puedeComer(vecina.getHabitante())) {
                alimentos.add(vecina);
            }
        }

        // Prioriza comer. Si no hay alimento, intenta ir a una casilla vacía.
        Celda destino = ecosistema.elegirCelda(alimentos);
        if (destino != null) {
            energia = Math.min(20, energia + 8);
        } else {
            destino = ecosistema.elegirVaciaVecina(origen);
        }
        if (destino != null) {
            destino.establecerHabitante(this);
            origen.vaciar();
            origen = destino;
        }
        intentarReproducirse(ecosistema, origen);
    }

    @Override
    public void intentarReproducirse(Ecosistema ecosistema, Celda origen) {
        if (energia >= 16 && ecosistema.ocurreProbabilidad(25)) {
            Celda destino = ecosistema.elegirVaciaVecina(origen);
            if (destino != null) {
                destino.establecerHabitante(crearCria());
                energia -= 6;
            }
        }
    }
}

package blackjack;
import blackjack.observer.*;
import blackjack.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class JuegoBlackjack implements Observable {
    private final List<Observador> observadores = new ArrayList<>();
    private final Partida partida;

    // partida infinita
    public JuegoBlackjack(int cantMazos) {
        this.partida = new Partida(cantMazos);
    }

    // partida c/max rondas
    public JuegoBlackjack(int cantMazos, int rondasMax) {
        this.partida = new Partida(cantMazos, rondasMax);
    }

    public boolean agregarJugador(String nombre) {
        boolean agregado = partida.agregarJugador(new Jugador(nombre));
        if (agregado) {
            notificarObservadores();
        }

        return agregado;
    }

    public boolean sacarJugador(Jugador jugador) {
        boolean eliminado = partida.sacarJugador(jugador);
        if (eliminado) {
            notificarObservadores();
        }

        return eliminado;
    }

    public boolean iniciarPartida() {
        boolean seInicio = partida.iniciar();
        if (seInicio) {
            notificarObservadores();
        }

        return seInicio;
    }

    public Map<Jugador, Integer> getPuntajes() {
        return partida.getPuntajes();
    }

    public List<Jugador> ganadoresDePartida() {
        return partida.ganadoresDePartida();
    }

    public Jugador getJugadorActual() {
        return partida.getJugadorActual();
    }

    // ----------------- Observer
    @Override
    public void agregarObservador(Observador observador) {
        if (!observadores.contains(observador)) {
            observadores.add(observador);
        }
    } // dado el observador agregarlo a una lista de observadores que tiene esta clase observada

    @Override
    public void quitarObservador(Observador observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores() {
        for (Observador observador : observadores) {
            observador.actualizar();
        }
    }
}

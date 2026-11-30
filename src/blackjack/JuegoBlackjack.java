package blackjack;
import blackjack.observer.*;
import blackjack.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class JuegoBlackjack implements Observable {
    private final List<Observador> observadores = new ArrayList<>();
    private Partida partida = null;

    public void nuevaPartida(int cantMazos) {        // partida infinita
        this.partida = new Partida(cantMazos);
        notificarObservadores();
    }

    public void nuevaPartida(int cantMazos, int rondasMax) {    // partida c/max rondas
        this.partida = new Partida(cantMazos, rondasMax);
        notificarObservadores();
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

    public boolean pedirCarta() {
        boolean pedir = partida.pedirCarta();
        notificarObservadores();
        return pedir;
    }

    public void plantarse() {
        partida.plantarse();
        notificarObservadores();
    }

    public void agregarJugadorPendienteEliminar(Jugador jugador) {
        partida.agregarJugadorAPendienteEliminar(jugador);
        notificarObservadores();
    }

    public boolean rondaTerminada() {
        if (partida.rondaEstaTerminada()) { return true; }
        else return false;
    }

    public void siguienteRonda() {
        partida.siguienteRonda();
        notificarObservadores();
    }

    public boolean partidaTerminada() {
        return partida.partidaEstaTerminada();
    }

    public Map<Jugador, Integer> getPuntajes() {
        return partida.getPuntajes();
    }

    public Map<Jugador, Resultado> getResultadosRonda() {
        return partida.getResultadosRonda();
    }

    public List<Jugador> ganadoresDePartida() {
        return partida.ganadoresDePartida();
    }

    public List<Carta> getCartasParticipante(Participante p) { return partida.getCartasParticipante(p); }

    public Jugador getJugadorActual() {return partida.getJugadorActual();}
    public Dealer getDealer() {return partida.getDealerDeRonda(); }
    public int getTotalActual(Participante p) { return partida.getPuntajeParticipante(p); }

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

package blackjack;
import blackjack.enums.Evento;
import blackjack.enums.Resultado;
import blackjack.observer.*;
import blackjack.model.*;
import java.util.List;
import java.util.Map;

public class JuegoBlackjack extends Observable {
    private Partida partida = null;

    public void nuevaPartida(int cantMazos) {        // partida infinita
        this.partida = new Partida(cantMazos);
        notificarObservadores(Evento.NUEVA_PARTIDA);
    }

    public void nuevaPartida(int cantMazos, int rondasMax) {    // partida c/max rondas
        this.partida = new Partida(cantMazos, rondasMax);
        notificarObservadores(Evento.NUEVA_PARTIDA);
    }

    public boolean agregarJugador(String nombre) {
        boolean agregado = partida.agregarJugador(new Jugador(nombre));
        if (agregado) {
            notificarObservadores(Evento.CAMBIO_LISTA_JUGADORES);
        }

        return agregado;
    }

    public boolean sacarJugador(Jugador jugador) {
        boolean eliminado = partida.sacarJugador(jugador);
        if (eliminado) {
            notificarObservadores(Evento.CAMBIO_LISTA_JUGADORES);
        }

        return eliminado;
    }

    public boolean iniciarPartida() {
        boolean seInicio = partida.iniciar();
        if (seInicio) {
            notificarEventosDeRonda();  // (porque puede pasar tmb que termine directo si todos tienen blackjack)
        }

        return seInicio;
    }

    public boolean pedirCarta() {
        boolean pedir = partida.pedirCarta();
        if (pedir) {
            notificarObservadores(Evento.CARTA_REPARTIDA);
        } else {
            notificarEventosDeRonda();
        }
        return pedir;
    }

    public void plantarse() {
        partida.plantarse();
        notificarEventosDeRonda();
    }

    public void agregarJugadorPendienteEliminar(Jugador jugador) {
        partida.agregarJugadorAPendienteEliminar(jugador);

        if (partida.rondaEstaTerminada() && partida.partidaEstaTerminada()) {
            notificarObservadores(Evento.PARTIDA_FINALIZADA);
        }
    }

    public boolean rondaTerminada() {
        if (partida.rondaEstaTerminada()) {
            return true;
        } else return false;
    }

    public void siguienteRonda() {
        partida.siguienteRonda();
        notificarEventosDeRonda();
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

    public List<Carta> getCartasParticipante(Participante p) {
        return partida.getCartasParticipante(p);
    }

    public Jugador getJugadorActual() {
        return partida.getJugadorActual();
    }

    public Dealer getDealer() {
        return partida.getDealerDeRonda();
    }

    public int getTotalActual(Participante p) {
        return partida.getPuntajeParticipante(p);
    }

    //---------------- observer
    private void notificarEventosDeRonda() {
        if (partida.rondaEstaTerminada()) {
            notificarObservadores(Evento.RONDA_FINALIZADA);
            if (partida.partidaEstaTerminada()) {
                notificarObservadores(Evento.PARTIDA_FINALIZADA);
            }
        } else {
            notificarObservadores(Evento.CAMBIO_TURNO);
        }
    }
}

package blackjack.model;
import blackjack.enums.Estado;
import blackjack.enums.Resultado;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Ronda {
    private final List<Jugador> jugadores;
    private int indJugadorActual = 0;
    private final Dealer dealer;
    private final Mazo mazo;
    private Estado estado;
    private final Map<Jugador, Resultado> resultados = new LinkedHashMap<>();

    public Ronda(List<Jugador> jugadores, int cantMazos) {
        this.jugadores = new ArrayList<>(jugadores);
        dealer = new Dealer();
        mazo = new Mazo(cantMazos);
        estado = Estado.REPARTIENDO;
    }

    // --------------------------------- logica de ronda
    public void iniciar() {
        if (estado != Estado.REPARTIENDO) {
            throw new IllegalStateException("Ronda ya iniciada.");
        }

        for (Jugador j : jugadores) {
            j.vaciarMano();   // porque sino cuando arranco una ronda nueva le quedan las cartas de antes
        }

        repartoInicial();
        estado = Estado.TURNO_JUGADORES;

        saltearBlackjacks();

        if (indJugadorActual >= jugadores.size()) {
            pasarTurnoDealer();
        }
    }

    public boolean pedirCarta() {
        Jugador j = getJugadorActual();
        j.recibirCarta(mazo.repartir());

        if (!j.puedePedir()) {   // si se paso O llego a 21
            avanzarTurno();
            return false;
        }
        return true;
    }

    public void plantarse() {
        avanzarTurno();
    }

    // --------------------------------- internos/privados
    private void avanzarTurno() {
        indJugadorActual++;
        saltearBlackjacks();

        if (indJugadorActual >= jugadores.size()) {   // no queda nadie p jugar
            pasarTurnoDealer();
        }
    }

    private void saltearBlackjacks() {  // si el jugador tiene blackjack no tiene sentido hacer su turno
        while (indJugadorActual < jugadores.size()
                && jugadores.get(indJugadorActual).getMano().tieneBlackjack()) {
            indJugadorActual++;
        }
    }

    private void pasarTurnoDealer() {
        estado = Estado.TURNO_DEALER;
        dealer.recibirCarta(mazo.repartir());   // la 2da carta

        while (dealer.puedePedir()) {
            dealer.recibirCarta(mazo.repartir());   // sigue sacando mientras que no llegue a 17
        }

        finalizarRonda();
    }

    private void finalizarRonda() {
        puntuacionesFinalesRonda();
        estado = Estado.FINALIZADA;
    }


    private void repartoInicial() {
        for (Jugador j : jugadores) {   // 2 para cada uno
            j.recibirCarta(mazo.repartir());
            j.recibirCarta(mazo.repartir());
        }

        // 1 para el dealer (la 2da la revela desp de que pasaron todos)
        dealer.recibirCarta(mazo.repartir());
    }

    private Resultado determinarResultado(Jugador jugador) {    // para comparar cada jugador vs dealer
        Mano manoJugador = jugador.getMano();
        Mano manoDealer = dealer.getMano();

        if (manoJugador.sePasoDe21()) return Resultado.PIERDE;

        if (manoJugador.leGanaA(manoDealer)) {
            return manoJugador.tieneBlackjack() ? Resultado.BLACKJACK : Resultado.GANA;
        }

        if (manoDealer.leGanaA(manoJugador)) {
            return Resultado.PIERDE;
        }

        return Resultado.EMPATE;
    }

    private void puntuacionesFinalesRonda() {
        // llama a determinar resultado x cada jugador y guarda en resultados
        for (Jugador j : jugadores) {
            resultados.put(j, determinarResultado((j)));
        }
    }

    // --------------------------------- getters
    public Map<Jugador, Resultado> getResultados() {
        return new LinkedHashMap<>(resultados); // retorno una copia por si las dudas
    }

    public Estado getEstadoRonda() {
        return estado;
    }

    public Jugador getJugadorActual() {
        if (indJugadorActual >= jugadores.size()) return null;
        return jugadores.get(indJugadorActual);
    }
    public Dealer getDealer() {
        return dealer;
    }

    public int getPuntajeParticipante(Participante p) {
        return p.getMano().getTotal();
    }

    public List<Carta> getCartasParticipante(Participante p) { return p.getMano().getCartas(); }
}
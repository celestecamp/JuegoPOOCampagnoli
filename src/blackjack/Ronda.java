package blackjack;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Ronda {
    private final List<Jugador> jugadores;
    private final Dealer dealer;
    private final Mazo mazo;
    private Estado estado;
    private final Map<Jugador, Resultado> resultados = new LinkedHashMap<>();

    public Ronda(List<Jugador> jugadores, int cantMazos) {
        this.jugadores = jugadores;
        dealer = new Dealer();
        mazo = new Mazo(cantMazos);
        estado = Estado.REPARTIENDO;
    }

    // --------------------------------- logica de ronda
    public void jugar() {
        repartoInicial();

        estado = Estado.TURNO_JUGADORES;
        for (Jugador j : jugadores) {
            if (!j.getMano().tieneBlackjack()) {    // si tiene blackjack no hace falta la logica de turno
                jugarTurno(j);
            }
        }

        // ahora que pasaron todos los jugadores, con el dealer
        estado = Estado.TURNO_DEALER;
        dealer.recibirCarta(mazo.repartir());   // la segunda carta
        jugarTurno(dealer);

        // ronda terminada!
        puntuacionesFinalesRonda();
        estado = Estado.FINALIZADA;
    }

    // --------------------------------- getters
    public int getPuntajeDealer() {
        return dealer.getMano().getTotal();
    }

    public Map<Jugador, Resultado> getResultados() {
        return resultados;
    }

    public Estado getEstadoRonda() {
        return estado;
    }

    // --------------------------------- warning: privados, internos
    private void repartoInicial() {
        for (Jugador j : jugadores) {   // 2 para cada uno
            j.recibirCarta(mazo.repartir());
            j.recibirCarta(mazo.repartir());
        }

        // 1 para el dealer
        dealer.recibirCarta(mazo.repartir());
    }

    private void jugarTurno(Participante p) {
        while (!p.getMano().sePasoDe21() && p.decidir(getPuntajeDealer()) == Decision.PEDIR) {
            p.recibirCarta(mazo.repartir());
        }
    }

    private Resultado determinarResultado(Jugador jugador) {    // para comparar cada jugador vs dealer
        Mano manoJugador = jugador.getMano();
        Mano manoDealer = dealer.getMano();

        if(manoJugador.sePasoDe21()) return Resultado.PIERDE;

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
}
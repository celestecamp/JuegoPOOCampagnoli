package blackjack;

import java.util.LinkedHashMap;
import java.util.Map;

public class Partida {
    private final Map<Jugador, Integer> jugadores = new LinkedHashMap<>();  // para guardar puntaje total de c/ jugador
    private Mazo mazo;
    private Estado estado;
    private static final int maxJugadores = 7;
    private static final int minJugadores = 4;

    public Partida (Mazo mazo) {
        this.mazo = mazo;
        estado = Estado.SIN_EMPEZAR;
    }

    public void agregarJugador(Jugador jugador) {
        if (jugadores.size() == maxJugadores) {    // validacion para que no meta mas del maximo
            throw new IllegalStateException("Maximo de jugadores alcanzado");
        }

        jugadores.put(jugador, 0);
    }

    public void sacarJugador(Jugador jugador) { // para cuando uno quiere irse

    }

    public boolean tieneMinJugadores() {
        return jugadores.size() > 3;
    }

    public void iniciar() {
        // validar tieneMinJugadores

        // inicia rondas
    }

    public Map<Jugador, Integer> getPuntajes() {
        Map<Jugador, Integer> puntajes = new LinkedHashMap<>(jugadores);    // retorno una copia para no pasar directamente el map real
        return puntajes;
    }
}
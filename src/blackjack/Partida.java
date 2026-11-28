package blackjack;

import java.util.*;

public class Partida {
    private final Map<Jugador, Integer> jugadoresYPuntajes = new LinkedHashMap<>();  // para guardar puntaje total de c/ jugador
    private final int cantMazos;
    private static final int maxJugadores = 7;
    private static final int minJugadores = 4;
    private List<Jugador> ganadores = new ArrayList<>();

    public Partida (int cantMazos) {
        this.cantMazos = cantMazos;
    }

    public void agregarJugador(Jugador jugador) {
        if (jugadoresYPuntajes.size() >= maxJugadores) {    // validacion para que no meta mas del maximo
            throw new IllegalStateException("Maximo de jugadores alcanzado");
        }

        jugadoresYPuntajes.put(jugador, 0);
    }

    public void sacarJugador(Jugador jugador) { // para cuando uno quiere irse
        jugadoresYPuntajes.remove(jugador);
    }

    public boolean tieneMinJugadores() {
        return jugadoresYPuntajes.size() >= minJugadores;
    }

    public void iniciar() {
        while (tieneMinJugadores()) {
            if (!tieneMinJugadores()) {
                throw new IllegalStateException("No hay jugadores suficientes en partida.");
            }

            List<Jugador> listaJugadores = new ArrayList<>(jugadoresYPuntajes.keySet());
            Ronda ronda = new Ronda(listaJugadores, cantMazos);

            ronda.jugar();

            Map<Jugador, Resultado> resultados = ronda.getResultados();

            for (Jugador j : listaJugadores) {
                int nuevoPuntaje = jugadoresYPuntajes.get(j) + resultados.get(j).getPuntos();
                jugadoresYPuntajes.put(j, nuevoPuntaje);
                // preguntar si se quiere ir, meterlo a una lista y luego x cada uno hacer sacarJugador?
            }
        }

        // finaliza partida una vez que se van tantos jugadores que se llega a menos del minimo necesario
        ganadores = ganadoresDePartida();
    }

    public List<Jugador> ganadoresDePartida() {
        List<Jugador> ganadores = new ArrayList<>();

        int maxPuntos = 0;
        for (int puntos : jugadoresYPuntajes.values()) {
            if (puntos > maxPuntos) {
                maxPuntos = puntos;
            }
        }

        for (Jugador j : jugadoresYPuntajes.keySet()) {
            if (jugadoresYPuntajes.get(j) == maxPuntos) {
                ganadores.add(j);
            }
        }

        return ganadores;
    }

    public Map<Jugador, Integer> getPuntajes() {
        Map<Jugador, Integer> puntajes = new LinkedHashMap<>(jugadoresYPuntajes);    // retorno una copia para no pasar directamente el map real
        return puntajes;
    }
}

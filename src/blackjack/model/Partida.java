package blackjack.model;

import java.util.*;

public class Partida {
    private final Map<Jugador, Integer> jugadoresYPuntajes = new LinkedHashMap<>();  // para guardar puntaje total de c/ jugador
    private List<Jugador> ganadores = new ArrayList<>();
    private Ronda rondaActual;
    private final int cantMazos;
    private static final int maxJugadores = 7;
    private static final int minJugadores = 4;
    private final int rondasMax;   //0: sin limite; partida infinita (a menos que quede sin suficientes jugadores)
    private int rondasJugadas = 0;

    public Partida(int cantMazos) { // constructor para RONDAS INFINITAS
        this(cantMazos, 0);
    }

    public Partida(int cantMazos, int rondasMax) {  // constructor para N RONDAS
        this.cantMazos = cantMazos;
        this.rondasMax = rondasMax;
    }

    public boolean agregarJugador(Jugador jugador) {
        boolean agregado = false;

        if (jugadoresYPuntajes.size() < maxJugadores) {
            jugadoresYPuntajes.put(jugador, 0);
            agregado = true;
        }

        return agregado;
    }

    public boolean sacarJugador(Jugador jugador) { // para cuando uno quiere irse. booleano para saber si fue exitoso
        return jugadoresYPuntajes.remove(jugador) != null;
    }

    public boolean iniciar() {
        if (!tieneMinJugadores()) {
            return false;
        }

        while (tieneMinJugadores()) {
            List<Jugador> listaJugadores = new ArrayList<>(jugadoresYPuntajes.keySet());
            rondaActual = new Ronda(listaJugadores, cantMazos);

            rondaActual.iniciar();

            Map<Jugador, Resultado> resultados = rondaActual.getResultados();

            for (Jugador j : listaJugadores) {
                int nuevoPuntaje = jugadoresYPuntajes.get(j) + resultados.get(j).getPuntos();
                jugadoresYPuntajes.put(j, nuevoPuntaje);
                // preguntar si se quiere ir, meterlo a una lista y luego x cada uno hacer sacarJugador?
            }
        }

        // finaliza partida una vez que se van tantos jugadores que se llega a menos del minimo necesario
        rondasJugadas++;
        ganadores = ganadoresDePartida();
        return true;
    }

    public boolean partidaEstaTerminada() {
        boolean sinJugadores = !tieneMinJugadores();
        boolean limiteAlcanzado = rondasMax > 0 && rondasJugadas >= rondasMax;
        return sinJugadores || limiteAlcanzado;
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

    public boolean tieneMinJugadores() {
        return jugadoresYPuntajes.size() >= minJugadores;
    }

    public Map<Jugador, Integer> getPuntajes() {
        Map<Jugador, Integer> puntajes = new LinkedHashMap<>(jugadoresYPuntajes);    // retorno una copia para no pasar directamente el map real
        return puntajes;
    }

    public Jugador getJugadorActual() {
        return rondaActual.getJugadorActual();
    }
}

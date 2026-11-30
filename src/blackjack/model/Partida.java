package blackjack.model;

import blackjack.enums.Estado;
import blackjack.enums.Resultado;

import java.util.*;

public class Partida {
    private final Map<Jugador, Integer> jugadoresYPuntajes = new LinkedHashMap<>();  // para guardar puntaje total de c/ jugador
    private final Set<Jugador> jugadoresARetirar = new HashSet<>();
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
        for (Jugador j : jugadoresYPuntajes.keySet()) {
            if (j.getNombre().equalsIgnoreCase(jugador.getNombre())) {
                return false;
            }
        }

        if (jugadoresYPuntajes.size() >= maxJugadores) { return false; }

        jugadoresYPuntajes.put(jugador, 0);
        return true;
    }

    public boolean sacarJugador(Jugador jugador) { // para cuando uno quiere irse. booleano para saber si fue exitoso
        return jugadoresYPuntajes.remove(jugador) != null;
    }

    public boolean iniciar() {
        if (!tieneMinJugadores()) {
            return false;
        }
        siguienteRonda();
        return true;
    }

    public void siguienteRonda() {
        eliminarJugadores();

        rondaActual = new Ronda(new ArrayList<>(jugadoresYPuntajes.keySet()), cantMazos);
        rondaActual.iniciar();
        verificarFinDeRonda();  // (puede pasar que a todos les salga blackjack)
    }

    private void verificarFinDeRonda() {
        if (rondaEstaTerminada()) {
            rondasJugadas++;
            actualizarPuntajes();
        }
    }

    public void agregarJugadorAPendienteEliminar(Jugador jugador) {
        if (jugadoresYPuntajes.containsKey(jugador)) {
            jugadoresARetirar.add(jugador);
        }
    }

    private void eliminarJugadores() {
        for (Jugador j : jugadoresARetirar) {
            jugadoresYPuntajes.remove(j);
        }
        jugadoresARetirar.clear();    // lo reseteo para la prox ronda
    }

    private void actualizarPuntajes() {
        Map<Jugador, Resultado> resultadosRonda = rondaActual.getResultados();

        for (Map.Entry<Jugador, Resultado> entry : resultadosRonda.entrySet()) {
            Jugador jugador = entry.getKey();
            Resultado resultado = entry.getValue();

            int puntosGanados = calcularPuntos(resultado);

            int puntajeActual = jugadoresYPuntajes.getOrDefault(jugador, 0);
            jugadoresYPuntajes.put(jugador, puntajeActual + puntosGanados);
        }
    }

    private int calcularPuntos(Resultado resultado) {
        return switch (resultado) {
            case BLACKJACK -> 2;
            case GANA -> 1;
            case EMPATE, PIERDE -> 0;
        };
    }

    public boolean partidaEstaTerminada() {
        boolean sinJugadores = !tieneMinJugadores();
        boolean limiteAlcanzado = rondasMax > 0 && rondasJugadas >= rondasMax;
        return sinJugadores || limiteAlcanzado;
    }

    public boolean faltaMinJugadores() {
        return !tieneMinJugadores();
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
        int jugadoresQueVanaSeguir = jugadoresYPuntajes.size() - jugadoresARetirar.size();
        return jugadoresQueVanaSeguir >= minJugadores;
    }

    public Map<Jugador, Integer> getPuntajes() {
        Map<Jugador, Integer> puntajes = new LinkedHashMap<>(jugadoresYPuntajes);    // retorno una copia para no pasar directamente el map real
        return puntajes;
    }

    public Jugador getJugadorActual() { return rondaActual.getJugadorActual(); }

    // ---------- llamadas a getters de Ronda (para ingresar por fachada)
    public boolean pedirCarta() {
        boolean puede = rondaActual.pedirCarta();
        verificarFinDeRonda();
        return puede;
    }

    public void plantarse() {
        rondaActual.plantarse();
        verificarFinDeRonda();
    }

    public List<Carta> getCartasParticipante(Participante p) { return rondaActual.getCartasParticipante(p);
    }

    public int getPuntajeParticipante(Participante p) {
        return rondaActual.getPuntajeParticipante(p);
    }

    public Dealer getDealerDeRonda() {return rondaActual.getDealer();}

    public boolean rondaEstaTerminada() {return rondaActual.getEstadoRonda() == Estado.FINALIZADA; }

    public Map<Jugador, Resultado> getResultadosRonda() {
        return rondaActual.getResultados();
    }
}

package blackjack.controlador;

import blackjack.JuegoBlackjack;
import blackjack.enums.Decision;
import blackjack.enums.Evento;
import blackjack.enums.Resultado;
import blackjack.model.*;
import blackjack.observer.IObservable;
import blackjack.observer.IObservador;
import blackjack.vista.VistaConsola;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ControladorConsola implements IObservador {
    private JuegoBlackjack modelo;
    private VistaConsola vista;

    public ControladorConsola(JuegoBlackjack modelo) {
        this.modelo = modelo;
        this.modelo.agregarObservador(this);
    }

    public void setVista(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciar() { // se ejecuta cuando se entra al juego
        while (true) {
            vista.mostrarMenu();
            int opcion = vista.obtenerOpcion();

            switch(opcion) {
                case 1:
                    comenzarNuevaPartida();
                    break;
                case 2:
                    irAReglas();
                    break;
                case 3:
                    salir();
                    return; // corta el while true
                default:
                    vista.mostrarMensaje("Opcion no valida.");
                    break;
            }
        }
    }

    private void comenzarNuevaPartida() {
        vista.limpiarPantallaConLineasEnBlanco();
        vista.mostrarConfiguracion();

        String modalidad = vista.ingresarModalidad();
        int cantRondas = 0;
        if (modalidad.charAt(0) == 'l') cantRondas = vista.pedirCantRondas();
        int cantMazos = vista.pedirCantidadMazos();

        if (cantRondas != 0) modelo.nuevaPartida(cantMazos, cantRondas);
        else modelo.nuevaPartida(cantMazos);

        int cantJugadores = vista.pedirCantidadJugadores();
        vista.ingresoNombres();
        for (int i = 0; i < cantJugadores; i++) {
            while (!modelo.agregarJugador(vista.pedirNombre(i + 1, cantJugadores))) {
                vista.mostrarMensaje("Ese jugador ya existe. Elija otro nombre.");
            }
        }

        vista.mostrarConfigCompletada(modalidad, cantJugadores, cantMazos);
        vista.limpiarPantallaConLineasEnBlanco();

        jugarPartida();
    }

    private void jugarPartida() {
        if (!modelo.iniciarPartida()) {
            vista.mostrarMensaje("No se puede iniciar.");
            return;
        }

        while (true) {
            jugarRonda();

            if (modelo.partidaTerminada()) {
                vista.mostrarMensaje("---- PARTIDA FINALIZADA ----");
                break;
            }

            vista.mostrarMensaje("Comenzando siguiente ronda...");
            modelo.siguienteRonda();
        }
    }

    private void jugarRonda() {
        while (!modelo.rondaTerminada()) {
            Jugador j = modelo.getJugadorActual();
            Decision d = vista.pedirDecision();
            boolean turnoContinua = false;

            if (d == Decision.PEDIR) {
                turnoContinua = modelo.pedirCarta();
                vista.limpiarPantallaConLineasEnBlanco();
                vista.mostrarManoParticipante(
                        "Dealer",
                        pasarCartasAString(modelo.getCartasParticipante(modelo.getDealer())),
                        modelo.getTotalActual(modelo.getDealer())
                );
                vista.mostrarManoParticipante(
                        j.getNombre(),
                        pasarCartasAString(modelo.getCartasParticipante(j)),
                        modelo.getTotalActual(j)
                );
            } else {
                vista.mostrarSePlantaParticipante(j.getNombre(), modelo.getTotalActual(j));
                modelo.plantarse();
            }

            if (!turnoContinua) {
                if (vista.preguntarSacarJugador()) {
                    modelo.agregarJugadorPendienteEliminar(j);
                    vista.mostrarMensaje("Saldras al finalizar la ronda.");
                }

                modelo.confirmarFinTurno();
            }
        }
    }

    private void irAReglas() {
        vista.mostrarReglas();
    }

    private void salir() {
        vista.mostrarMensaje("Hasta pronto!");
    }

    // ----- metodos para convertir parametros etc
    private void mostrarResultadosYPuntajesRonda() {
        Map<String, Resultado> resultadosPorString = new LinkedHashMap<>();
        for (Map.Entry<Jugador, Resultado> entry : modelo.getResultadosRonda().entrySet()) {
            resultadosPorString.put(entry.getKey().getNombre(), entry.getValue());
        }
        vista.mostrarResultados(resultadosPorString);

        Map<String, Integer> puntajesPorString = new LinkedHashMap<>();
        for (Map.Entry<Jugador, Integer> entry : modelo.getPuntajes().entrySet()) {
            puntajesPorString.put(entry.getKey().getNombre(), entry.getValue());
        }
        vista.mostrarPuntajesPartida(puntajesPorString);
    }

    private void mostrarGanadoresPartida() {
        List<String> nombresGanadores = new ArrayList<>();
        for (Jugador j : modelo.ganadoresDePartida()) {
            nombresGanadores.add(j.getNombre());
        }
        vista.mostrarGanadoresDePartida(nombresGanadores);
    }

    private List<String> pasarCartasAString(List<Carta> cartas) {
        List<String> cartasString = new ArrayList<>();
        for (Carta c : cartas) {
            cartasString.add(pasarUnaCartaAString(c));
        }
        return cartasString;
    }

    private String pasarUnaCartaAString(Carta carta) {
        return switch (carta.getValor()) {
            case AS -> "A";
            case J  -> "J";
            case Q  -> "Q";
            case K  -> "K";
            default -> String.valueOf(carta.getValor().getPuntos());
        };
    }

    // ------------ observer
    @Override
    public void actualizar(IObservable observable, Object e) {
        Evento evento = (Evento) e;

        switch (evento) {
            case CAMBIO_TURNO:
                Jugador actual = modelo.getJugadorActual();
                vista.mostrarTurno(actual.getNombre());
                vista.mostrarManoParticipante(
                        "Dealer",
                        pasarCartasAString(modelo.getCartasParticipante(modelo.getDealer())),
                        modelo.getTotalActual(modelo.getDealer())
                );
                vista.mostrarManoParticipante(
                        actual.getNombre(),
                        pasarCartasAString(modelo.getCartasParticipante(actual)),
                        modelo.getTotalActual(actual)
                );
                break;

            case RONDA_FINALIZADA:
                Map<String, Integer> totalesRonda = new LinkedHashMap<>();
                for (Jugador jugador : modelo.getResultadosRonda().keySet()) {
                    totalesRonda.put(jugador.getNombre(), modelo.getTotalActual(jugador));
                }
                vista.mostrarInicioTurnoDealer(totalesRonda);

                vista.mostrarManoParticipante(
                        "Dealer",
                        pasarCartasAString(modelo.getCartasParticipante(modelo.getDealer())),
                        modelo.getTotalActual(modelo.getDealer())
                );
                vista.mostrarMensaje("Ronda finalizada!");
                mostrarResultadosYPuntajesRonda();
                break;

            case PARTIDA_FINALIZADA:
                if (modelo.partidaTerminoPorJugadoresMin()) {
                    vista.mostrarMensaje("\nLA PARTIDA HA FINALIZADO! porque quedaron menos jugadores de los necesarios.");
                } else {
                    vista.mostrarMensaje("\nSe han completado todas las rondas de la partida!");
                }

                mostrarGanadoresPartida();
                break;

            default:
                break;
        }
    }
}

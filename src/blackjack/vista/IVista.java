package blackjack.vista;

import blackjack.enums.Decision;
import blackjack.enums.Resultado;

import java.util.List;
import java.util.Map;

public interface IVista {
    public void mostrarMenu();
    public int obtenerOpcion();
    public void mostrarMensaje(String mensaje);
    public void mostrarReglas();

    // ------------------------- CONFIG DE PARTIDA
    public void mostrarConfiguracion();
    public String ingresarModalidad();
    public int pedirCantRondas();
    public int pedirCantidadJugadores();
    public int pedirCantidadMazos();
    public void ingresoNombres();
    public String pedirNombre(int numero, int total);
    public void mostrarConfigCompletada(String modalidad, int jugadores, int mazos);

    // ------------------------- PARTE DE JUGADOR
    public void mostrarTurno(String nombre);
    public Decision pedirDecision();
    public void mostrarManoParticipante(String nombre, List<String> cartas, int total);

    // ------------------------- FIN DE JUEGO
    public void mostrarInicioTurnoDealer(Map<String, Integer> totales);
    public void mostrarSePlantaParticipante(String nombre, int total);
    public void mostrarResultados(Map<String, Resultado> resultados);
    public boolean preguntarSacarJugador();
    public void mostrarGanadoresDePartida(List<String> ganadores);
    public void mostrarPuntajesPartida(Map<String, Integer> puntajes);

}
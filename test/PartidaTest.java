import blackjack.model.Jugador;
import blackjack.model.Partida;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PartidaTest {
    @Test
    public void testAgregarJugadorSePasaDelMaximo() {
        Partida p = new Partida(1);
        p.agregarJugador(new Jugador("Pedro"));
        p.agregarJugador(new Jugador("Juan"));
        p.agregarJugador(new Jugador("Luis"));
        p.agregarJugador(new Jugador("Tomas"));
        p.agregarJugador(new Jugador("Manuel"));
        p.agregarJugador(new Jugador("Carlos"));
        p.agregarJugador(new Jugador("Patricio"));

        try {
            p.agregarJugador(new Jugador("Gaston"));
        } catch (IllegalStateException _) {}
    }

    @Test
    public void testIniciarMenosDe4Jugadores() {
        Partida p = new Partida(1);
        p.agregarJugador(new Jugador("Pedro"));
        p.agregarJugador(new Jugador("Juan"));
        p.agregarJugador(new Jugador("Luis"));

        try {
            p.iniciar();
        } catch (IllegalStateException e) {}
    }
}

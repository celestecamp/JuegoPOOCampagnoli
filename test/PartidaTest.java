import blackjack.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PartidaTest {
    @Test
    public void testAgregarJugadorSePasaDelMaximo() {
        Mazo mazo = new Mazo(1);
        Partida p = new Partida(mazo);
        p.agregarJugador(new Jugador("Pedro"));
        p.agregarJugador(new Jugador("Juan"));
        p.agregarJugador(new Jugador("Luis"));
        p.agregarJugador(new Jugador("Tomas"));
        p.agregarJugador(new Jugador("Manuel"));
        p.agregarJugador(new Jugador("Carlos"));
        p.agregarJugador(new Jugador("Patricio"));

        try {
            p.agregarJugador(new Jugador("Gaston"));
        } catch (IllegalStateException _) {

        }
    }

    @Test
    public void testIniciarMenosDe4Jugadores() {
        Mazo mazo = new Mazo(1);
        Partida p = new Partida(mazo);
        p.agregarJugador(new Jugador("Pedro"));
        p.agregarJugador(new Jugador("Juan"));
        p.agregarJugador(new Jugador("Luis"));

        try {
            p.iniciar();
        } catch (IllegalStateException e) {

        }
    }
}

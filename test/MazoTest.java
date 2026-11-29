import blackjack.model.Mazo;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MazoTest {
    @Test
    public void testRepartirYAcabarMazo() {
        Mazo mazo = new Mazo(1);
        int totalCartas = mazo.cartasRestantes();

        for (int i = 0; i < totalCartas; i++) {
            mazo.repartir();
        }
        assertEquals(0, mazo.cartasRestantes());

        mazo.repartir();
        assertEquals(51, mazo.cartasRestantes());
    }

    @Test
    public void CadaBarajaTiene52Cartas() {
        Mazo mazo1 = new Mazo(1);
        assertEquals(52, mazo1.cartasRestantes());
        Mazo mazo2 = new Mazo(3);
        assertEquals((52*3), mazo2.cartasRestantes());
    }
}

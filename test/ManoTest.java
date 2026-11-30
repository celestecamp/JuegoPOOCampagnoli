import blackjack.model.Carta;
import blackjack.model.Mano;
import blackjack.enums.Palo;
import blackjack.enums.Valor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ManoTest {
    @Test
    public void asY10EsBlackjack() {
        Mano mano = new Mano();
        mano.agregarCarta(new Carta(Palo.PICAS, Valor.AS));
        mano.agregarCarta(new Carta(Palo.CORAZONES, Valor.K));
        assertEquals(21, mano.getTotal());
        assertTrue(mano.tieneBlackjack());
    }

    @Test
    public void asVale1SiSePasa() {
        Mano mano = new Mano();
        mano.agregarCarta(new Carta(Palo.PICAS, Valor.AS));
        mano.agregarCarta(new Carta(Palo.CORAZONES, Valor.SEIS));
        mano.agregarCarta(new Carta(Palo.DIAMANTES, Valor.NUEVE));
        assertEquals(16, mano.getTotal());
    }
}

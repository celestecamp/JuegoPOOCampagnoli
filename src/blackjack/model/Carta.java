package blackjack.model;

import blackjack.enums.Palo;
import blackjack.enums.Valor;

public class Carta {
    private final Palo palo;
    private final Valor valor;

    public Carta (Palo palo, Valor valor) {
        this.palo = palo;
        this.valor = valor;
    }

    public Palo getPalo () {
        return palo;
    }

    public Valor getValor() {
        return valor;
    }

}

package blackjack.model;

import java.util.ArrayList;
import java.util.List;

public class Mano {
    private final List<Carta> cartasEnMano = new ArrayList<>();

    // (no necesita constructor explicito)

    public void agregarCarta(Carta c) {
        cartasEnMano.add(c);
    }

    public void vaciar(){
        cartasEnMano.clear();
    }

    public boolean sePasoDe21() {
        return getTotal() > 21;
    }

    public boolean tieneBlackjack() {
        return (cartasEnMano.size() == 2) && (getTotal() == 21);
    }

    public boolean leGanaA(Mano otra) { // para comparar jugador con el dealer desp
        if (sePasoDe21()) return false;
        if (otra.sePasoDe21()) return true;

        if (tieneBlackjack() != otra.tieneBlackjack()) return tieneBlackjack();

        return getTotal() > otra.getTotal();
    }

    public int getTotal () {
        int puntuacion = 0, ases = 0;

        for (Carta c : cartasEnMano) {
            puntuacion += c.getValor().getPuntos();

            if (c.getValor().esAs()) {
                ases++;
            }
        }

        while (puntuacion > 21 && ases > 0) {   // si se pasó de 21 se le cambia el valor a los As
            puntuacion -= 10;
            ases--;
        }

        return puntuacion;
    }

    public List<Carta> getCartas() {
        return new ArrayList<>(cartasEnMano);
    }
}

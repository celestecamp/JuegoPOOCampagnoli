package blackjack.model;

import blackjack.enums.Palo;
import blackjack.enums.Valor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mazo {
    private final List<Carta> cartas = new ArrayList<>();
    private final int cantBarajas;

    public Mazo (int cantBarajas) { // instrucciones: '1 o MAS barajas inglesas de 52 cartas'
        this.cantBarajas = cantBarajas;
        armar();
        barajar();
    }

    public int cartasRestantes() {
        return cartas.size();
    }

    private void armar() {
        cartas.clear();

        for (int i = 0; i < cantBarajas; i++) { // en c/baraja
            for (Palo p : Palo.values()) {  // de c/palo
                for (Valor v : Valor.values()) {    // agregar una de todos los valores
                    cartas.add(new Carta(p, v));
                }
            }
        }
    }

    public void barajar() {
        Collections.shuffle(cartas);    // mezclar la lista de cartas
    }

    public Carta repartir() {
        if (cartas.isEmpty()) { // si se acabo el mazo mientras se reparte, arranca uno nuevo
            armar();
            barajar();
        }

        return cartas.remove(cartas.size() - 1); // saca la de arriba
    }
}
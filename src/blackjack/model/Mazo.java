package blackjack.model;

import blackjack.enums.Palo;
import blackjack.enums.Valor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mazo {
    private final List<Carta> cartas = new ArrayList<>();
    private final int cantBarajas;

    public Mazo (int cantBarajas) { // Instrucciones: '1 o MAS barajas inglesas de 52 cartas'
        this.cantBarajas = cantBarajas;
        armar();
        barajar();
    }

    public int cartasRestantes() {
        return cartas.size();
    }

    private void armar() {
        cartas.clear();

        for (int i = 0; i < cantBarajas; i++) { // En cada baraja
            for (Palo p : Palo.values()) {  // De cada palo
                for (Valor v : Valor.values()) {    // Agregar una de todos los valores
                    cartas.add(new Carta(p, v));
                }
            }
        }
    }

    public void barajar() {
        Collections.shuffle(cartas);    // Mezclar la lista
    }

    public Carta repartir() {
        if (cartas.isEmpty()) { // Si se acabo el mazo mientras se reparte, arranca uno nuevo
            armar();
            barajar();
        }

        return cartas.remove(cartas.size() - 1); // Saca la de arriba
    }
}
package blackjack.model;

public class Jugador extends Participante {

    public Jugador (String nombre) {
        super(nombre);
    }

    @Override
    public boolean puedePedir() {
        return !getMano().sePasoDe21();
    }

    public void vaciarMano() {
        getMano().vaciar();
    }
}

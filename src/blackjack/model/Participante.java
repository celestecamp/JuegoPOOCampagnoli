package blackjack.model;

public abstract class Participante {
    private final Mano mano = new Mano();
    private final String nombre;

    public Participante (String nombre) {
        this.nombre = nombre;
    }

    public abstract boolean puedePedir();

    public void recibirCarta(Carta carta) {
        mano.agregarCarta(carta);
    }

    public Mano getMano() { return mano; }
    public String getNombre() { return nombre; }

}
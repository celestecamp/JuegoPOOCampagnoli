package blackjack.model;

public abstract class Participante {
    private final Mano mano = new Mano();
    private final String nombre;

    public Participante (String nombre) {
        this.nombre = nombre;
    }

    //public abstract Decision decidir (int puntajeDealer);
    public abstract boolean puedePedir();

    public Mano getMano() {
        return mano;
    }

    public String getNombre() {
        return nombre;
    }

    public void recibirCarta(Carta carta) {
        mano.agregarCarta(carta);
    }
}
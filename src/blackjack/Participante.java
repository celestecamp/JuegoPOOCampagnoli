package blackjack;

public abstract class Participante {
    protected final Mano mano = new Mano();
    private final String nombre;

    public Participante (String nombre) {
        this.nombre = nombre;
    }

    public abstract Decision decidir (int puntajeDealer);

    public Mano getMano() {
        return mano;
    }

    public String getNombre() {
        return nombre;
    }
}
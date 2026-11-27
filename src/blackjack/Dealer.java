package blackjack;

public class Dealer extends Participante {
    public Dealer () {
        super("Dealer");
    }

    @Override
    public Decision decidir(int puntajeDealer) {
        return puntajeDealer < 17 ? Decision.PEDIR : Decision.PLANTARSE; // dealer sigue sacando hasta minimo 17 ptos, luego se planta
    }
}

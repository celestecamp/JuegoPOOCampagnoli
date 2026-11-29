package blackjack.model;

public class Dealer extends Participante {
    public Dealer () {
        super("Dealer");
    }

    @Override
    public boolean puedePedir() {
        return getMano().getTotal() < 17;
    }
}

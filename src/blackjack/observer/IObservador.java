package blackjack.observer;

public interface IObservador {
    public void actualizar(IObservable observable, Object e);
}
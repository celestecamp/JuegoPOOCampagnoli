package blackjack.enums;

public enum Resultado {
    BLACKJACK(2), GANA(1), EMPATE(0), PIERDE(0);

    private final int puntos;

    Resultado (int puntos) {
        this.puntos = puntos;
    }

    public int getPuntos() {
        return puntos;
    }
}

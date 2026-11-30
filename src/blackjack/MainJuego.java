package blackjack;

import blackjack.controlador.ControladorConsola;
import blackjack.vista.IVista;
import blackjack.vista.VistaConsola;

public class MainJuego {
    public static void main(String[] args) {
        JuegoBlackjack modelo = new JuegoBlackjack();
        ControladorConsola controlador = new ControladorConsola(modelo);
        IVista vista = new VistaConsola(controlador);

        controlador.iniciar();
    }
}

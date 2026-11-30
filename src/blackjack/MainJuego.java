package blackjack;

import blackjack.controlador.ControladorConsola;
import blackjack.vista.IVista;
import blackjack.vista.VistaConsola;

public class MainJuego {
    public static void main(String[] args) {
        // Instanciar el modelo unico
        JuegoBlackjack modelo = new JuegoBlackjack();

        // Creación del controlador
        ControladorConsola controlador = new ControladorConsola(modelo);

        // Crear la vista y vincularla con el controlador
        IVista vista = new VistaConsola(controlador);

        controlador.iniciar();
    }
}

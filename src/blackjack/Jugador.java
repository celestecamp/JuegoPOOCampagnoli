package blackjack;
import java.util.Scanner;

public class Jugador extends Participante {
    private Scanner scanner;

    public Jugador (String nombre) {
        super(nombre);
    }

    @Override
    public Decision decidir(int puntajeDealer) {    // TODO: PASAR A LA VISTA
        System.out.println("Su mano es: " + getMano().getTotal());
        System.out.println(("Puntos del dealer: " + puntajeDealer));

        while (true) {
            System.out.println("Plantarse (p) o Pedir Carta (c)? ");
            String eleccion = scanner.nextLine().toLowerCase();

            if (eleccion.equals("p") || eleccion.equals("c")) {
                return eleccion.equals("p") ? Decision.PLANTARSE : Decision.PEDIR;
            }

            System.out.println("Opcion invalida, vuelva a intentar!");
        }
    }
}

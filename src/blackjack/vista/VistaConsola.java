package blackjack.vista;
import blackjack.controlador.ControladorConsola;
import blackjack.enums.Decision;
import blackjack.enums.Resultado;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class VistaConsola implements IVista {
    private final ControladorConsola controlador;
    private final Scanner sc;

    public VistaConsola(ControladorConsola controlador) {
        // programación defensiva
        this.controlador = controlador;
        this.sc = new Scanner(System.in);
        this.controlador.setVista(this);
    }

    public void mostrarMenu() {
        System.out.println("<< BLACKJACK >>");
        System.out.println("""
                1. Nueva Partida
                2. Reglas
                3. Salir""");
        System.out.print("Seleccione una opcion: ");
    }

    public int obtenerOpcion() {
        while (true) {
            if (sc.hasNextInt()) {
                int opcion = sc.nextInt();
                sc.nextLine();
                return opcion;
            } else {
                sc.nextLine();
                System.out.print("Error! Ingresa un numero valido: ");
            }
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarReglas() {
        System.out.println("""
                << BIENVENIDO/A AL JUEGO BLACKJACK! >>
                -Se utilizan 1 o varias barajas ingles de 52 cartas, sin comodines, cuyos valores son:
                Numericas: suman su valor.
                Figuras: suman 10.
                As: suma 11 mientras el total no pase de 21, en cuyo caso suma 1.
                -Jugadores: 4-7
                -Cartas iniciales por mano: 2
                -Modalidad de partida: se puede elegir una partida con cantidad de turnos predefinida, o "infinita" (terminara cuando ya no hayan jugadores suficientes para cumplir el minimo).
                
                -OBJETIVO DEL JUEGO: conseguir mayor puntaje que el DEALER, sin pasarse de 21 puntos.
                -BLACKJACK: conseguir 21 puntos con solo dos cartas (As + 10)
                
                -DESARROLLO DEL JUEGO
                Se reparten dos cartas al jugador. Si esas cartas son un As y una de valor 10, consigue Blackjack automatico y su turno se salteara.
                El DEALER comienza con una carta. El jugador toma decisiones en funcion a esa carta:
                PLANTARSE termina su turno, quedandose con el ultimo puntaje que consiguio.
                PEDIR CARTA agrega una nueva carta a su mano, pero si esta carta hace que su total se pase de 21 puntos, el jugador automaticamente PIERDE.
                Al finalizar su turno, cada jugador tiene la opcion de salir del juego. Esto se hara efectivo una vez terminada la ronda, y la siguiente se comenzara sin ese jugador (a menos que hayan quedado menos jugadores que el minimo permitido, en cuyo caso la partida TERMINARA).
                3. Una vez que todos los jugadores hayan finalizado sus turnos, el DEALER comenzara el suyo luego de pedir una segunda carta. Seguira sacando cartas hasta llegar a un minimo de 17 puntos, momento en el cual se plantara. Si se ha pasado de 21, ganaran todos los jugadores que no se hayan pasado.
                4. Se compara el puntaje final entre el dealer y el jugador.
                Quien acumule mayor puntaje al final de la partida sera quien GANE EL JUEGO! (En caso de empate, pueden haber varios ganadores)
                
                -PUNTAJES:
                BLACKJACK: 2
                VICTORIA NORMAL: 1
                EMPATE O DERROTA: 0
                
                Nota: si tanto el jugador como el dealer consiguen BLACKJACK, se considera un empate (0 puntos). Si el dealer consigue 21 puntos de manera normal pero el jugador la consigue por BLACKJACK, sera el jugador quien gane.
                """);
        obtenerEnter();
    }

    // ------------------------- CONFIG DE PARTIDA
    public void mostrarConfiguracion() {
        System.out.println();
        System.out.println("Nueva Partida");
        System.out.println("<< CONFIGURAR >>");
        System.out.println("La partida tiene 2 modalidades: INFINITA (i), o LIMITADA POR TURNOS (l). Seleccione una modalidad.");
    }
    public String ingresarModalidad() {
        while (true) {
            System.out.print("Modalidad: ");
            String eleccion = obtenerOpcionesString();

            if (eleccion.equals("i") || eleccion.equals("l")) {
                if (eleccion.equals("i")) return "infinita";
                else return "limitada por turnos";
            }

            System.out.println("Opcion invalida! Elegir 'i' o 'l'.");
        }
    }

    public int pedirCantRondas() {
        return leerEntero("- Cantidad de rondas: ", 1);
    }

    public int pedirCantidadJugadores() {
        return leerEntero("- Cantidad de jugadores (4-7): ", 4, 7);
    }

    public int pedirCantidadMazos() {
        return leerEntero("- Cantidad de mazos (1-8): ", 1, 8);
    }

    public void ingresoNombres() {
        System.out.println();
        System.out.println("Ingrese el nombre de cada jugador.");
    }

    public String pedirNombre(int numero, int total) {
        while (true) {
            System.out.print("- " + numero + "/" + total + ": ");
            String nombre = sc.nextLine().trim();

            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede estar vacio.");
            } else if (nombre.length() > 15) {
                System.out.println("El nombre puede tener hasta " + 15 + " caracteres!");
            } else if (nombre.equalsIgnoreCase("dealer")) {
                System.out.println("Ese nombre no esta permitido.");
            } else {
                return nombre;
            }
        }
    }

    public void mostrarConfigCompletada(String modalidad, int jugadores, int mazos) {
        System.out.println();
        System.out.println("Creando una partida " + modalidad + " con " + jugadores + " jugadores y " + mazos + " mazos...");
        obtenerEnter();
    }

    // ------------------------- PARTE DE JUGADOR
    public void mostrarTurno(String nombre) {
        System.out.println();
        System.out.print("-- TURNO DE " + nombre.toUpperCase() + " --");
    }

    public Decision pedirDecision() {
        System.out.println();
        System.out.println("P (PEDIR) | S (PLANTARSE)");

        while (true) {
            System.out.print("Decide: ");
            String texto = sc.nextLine().trim().toLowerCase();

            if (texto.equals("p")) return Decision.PEDIR;
            if (texto.equals("s")) return Decision.PLANTARSE;

            System.out.println("Opcion invalida, ingresa P o S.");
        }
    }

    public void mostrarManoParticipante(String nombre, List<String> cartas, int total) {
        System.out.println();
        System.out.println("Mano de " + nombre + " (TOTAL = " + total + ")");
        System.out.println(dibujarCartas(cartas));
    }

    // ------------------------- FIN DE JUEGO
    public void mostrarInicioTurnoDealer(Map<String, Integer> totales) {
        System.out.println();
        System.out.println("TURNO DEL DEALER");
        System.out.println("Todos han terminado sus turnos.");
        System.out.println("Puntajes alcanzados:");

        for (String nombre : totales.keySet()) {
            System.out.println(nombre.toUpperCase() + " " + totales.get(nombre));
        }
    }

    public void mostrarSePlantaParticipante(String nombre, int total) {
        System.out.println();
        System.out.println(nombre.toUpperCase() + " SE HA PLANTADO CON " + total + " !");
    }

    public void mostrarResultados(Map<String, Resultado> resultados) {
        System.out.println();
        for (Map.Entry<String, Resultado> e : resultados.entrySet()) {
            System.out.println(e.getKey() + " " + textoResultado(e.getValue()));
        }
    }

    public boolean preguntarSacarJugador() {
        while (true) {
            System.out.print("Desea salir al finalizar la ronda? (s/n): ");
            String opcion = obtenerOpcionesString();

            if (opcion.equals("s")) return true;
            else if (opcion.equals("n")) return false;

            System.out.println("Opcion invalida. 's' para SI, 'n' para NO.");
        }
    }

    public void mostrarGanadoresDePartida(List<String> ganadores) {
        System.out.println();

        if (ganadores.size() != 1) System.out.println("-- GANADORES DE LA PARTIDA --");
        else System.out.println("-- GANADOR DE LA PARTIDA --");

        for (String j : ganadores) {
            System.out.println(j);
        }

        obtenerEnter();
    }

    public void mostrarPuntajesPartida(Map<String, Integer> puntajes) {
        System.out.println();
        System.out.println("-- PUNTAJES TOTALES --");
        for (Map.Entry<String, Integer> j : puntajes.entrySet()) {
            System.out.println(j.getKey() + ": " + j.getValue());
        }
    }

    // ------------------------- internos
    private String textoResultado(Resultado resultado) {
        switch (resultado) {
            case BLACKJACK: return "ha GANADO CON BLACKJACK!";
            case GANA:      return "ha GANADO.";
            case EMPATE:    return "ha EMPATADO.";
            default:        return "ha PERDIDO.";
        }
    }

    private void obtenerEnter() {
        System.out.println();
        System.out.print("Presiona ENTER para continuar...");
        sc.nextLine();
        limpiarPantallaConLineasEnBlanco();
    }

    private int leerEntero(String texto, int min) {
        while (true) {
            System.out.print(texto);
            try {
                int n = sc.nextInt();
                sc.nextLine();
                if (n >= min) {
                    return n;
                }
                System.out.println("Invalido! El valor debe ser minimo " + min + ".");
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Invalido! Debe ingresar un numero.");
            }
        }
    }
    private int leerEntero(String texto, int min, int max) {
        while (true) {
            System.out.print(texto);
            try {
                int n = sc.nextInt();
                sc.nextLine();
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Invalido! El valor debe ser entre " + min + " y " + max +".");
            }
        }
    }

    private String obtenerOpcionesString () {
        return sc.nextLine().trim().toLowerCase();
    }

    // ------------------------- estetico
    private String dibujarCartas(List<String> cartas) {
        StringBuilder arriba = new StringBuilder();
        StringBuilder medio = new StringBuilder();
        StringBuilder abajo = new StringBuilder();

        for (String c : cartas) {
            arriba.append("+---+ ");
            medio.append(String.format("|%-3s| ", c));
            abajo.append("+---+ ");
        }

        return arriba + "\n" + medio + "\n" + abajo;
    }


    public void limpiarPantallaConLineasEnBlanco() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}

# Trabajo Práctico Final: Blackjack
María Celeste Campagnoli Martinez 

Legajo: 190162

En este proyecto se incluye la implementación **en consola** del juego **Blackjack**, permitiendo la participación de entre 4 y 7 jugadores, y consistiendo de dos modalidades a elegir: partida por cantidad fija de rondas, o partida infinita hasta que los jugadores decidan retirarse.

Para desarrollar este juego, se han utilizado los siguientes recursos:

- IDE: IntelliJ IDEA
- Versión de Java: 26.0.2

Se ejecuta a través de un archivo "Main.java" incluido en el proyecto.

## Arquitectura del proyecto
La arquitectura está dividida en capas según el patrón MVC:

- Vista (consola)
- Controlador
- Modelo

La vista muestra el estado del juego y captura las entradas del usuario. El controlador coordina el flujo, actualiza el modelo y reacciona a las notificaciones para actualizar la vista.

En este caso, la clase JuegoBlackjack hereda de una clase abstracta Observable y es la "entrada" al resto del modelo, funcionando como fachada para distintas funciones de la Partida y notificando eventos al controlador.

### Diagrama de clases base (sin MVC y Observer)
![Diagrama Modelo Base](docsExtra/BlackjackModeloBase.jpg)

### Diagrama de clases final
![Diagrama Final](docsExtra/BlackjackCompleto.jpg)

## Presentación del trabajo
[Ver presentacion](docsExtra/Blackjack_Presentacion.pdf)
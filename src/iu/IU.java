/**
 * Representa la interfaz del juego Toma 6, en este proyecto va a ser una entrada/salida en modo texto
 * Se recomienda una implementación modular.
 */
package iu;

import core.Jugador;
import core.Mesa;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class IU {

    private final Scanner teclado;

    public IU() {
        teclado = new Scanner(System.in);
    }

    /**
     * Lee un número de teclado
     *
     * @param msg El mensaje a visualizar.
     * @return El numero como entero
     */
    public int leeNum(String msg) {
        boolean repite;
        int toret = 0;

        do {
            repite = false;
            System.out.print(msg);
            try {
                toret = Integer.parseInt(teclado.nextLine());
            } catch (NumberFormatException exc) {
                repite = true;
            }
        } while (repite);

        return toret;
    }

    /**
     * Lee un texto de teclado
     *
     * @param msg El mensaje a utilizar
     * @return El texto como String
     */
    public String leeString(String msg) {
        String toret;
        System.out.print(msg);
        toret = teclado.nextLine();
        return toret;
    }

    /**
     * Muestra un mensaje por pantalla
     *
     * @param msg El mensaje a mostrar
     */
    public void mostrarMensaje(String msg) {
        System.out.print(msg);
    }

    /**
     * Solicita los nombres de los jugadores por teclado y los almacena en una
     * estructura de datos
     *
     * @return Los datos de los jugadores almacenados en la estructura de datos
     * correspondiente
     */
    public Collection<String> pedirNombresJugadores() {
        int numJugadores = 0;
        while (numJugadores < 2 || numJugadores > 10) {
            mostrarMensaje("Cuantos jugadores van a jugar? (Entre 2 y 10): ");
            numJugadores = leeNum("");
        }
        Collection<String> nombresJugadores = new ArrayList<>();
        for (int i = 0; i < numJugadores; i++) {
            String nombre = leeString("Ingrese el nombre del jugador " + (i + 1) + ": ");
            nombresJugadores.add(nombre);
        }
        mostrarMensaje("-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.\n");
        return nombresJugadores;
    }

    /**
     * Muestra por pantalla los datos de un jugador
     *
     * @param jugador Jugador para el cual se mostrarán los datos por pantalla
     */
    private void mostrarJugador(Jugador jugador) {
        mostrarMensaje("Cartas de " + jugador.getNombre() + ":\n");
        mostrarMensaje(jugador.toString());
    }

    /**
     * Muestra por pantalla los datos de una coleccion de jugadores
     *
     * @param jugadores Jugadores cuyos datos se mostrarán por pantalla
     */
    public void mostrarJugadores(List<Jugador> jugadores) {
        for (Jugador jugador : jugadores) {
            mostrarJugador(jugador);
            mostrarMensaje("-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.\n");
        }
    }

    public void mostrarMesa(Mesa mesa) {
        mostrarMensaje("CARTAS EN LA MESA:\n");
        mostrarMensaje(mesa.toString());
        mostrarMensaje("-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.\n");
    }

    public int seleccionarCarta(Jugador j) {
        mostrarJugador(j);
        int pos = 0;
        while (pos < 1 || pos > j.getTamMano()) {
            pos = leeNum("Escribe la posicion de la carta de tu mano que quieras seleccionar: ");
            mostrarMensaje("-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.\n");
        }
        return pos - 1;
    }

    public void mostrarSeleccionadas(List<Jugador> jugadores) {
        mostrarMensaje("CARTAS SELECCIONADAS:\n");
        for (int i = 0; i < jugadores.size(); i++) {
            mostrarMensaje(jugadores.get(i).getNombre() + ": " + jugadores.get(i).getSeleccionada() + "\n");
        }
        mostrarMensaje("-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.\n");
    }

    public int seleccionarFila(Jugador j) {
        int pos = 0;
        while (pos < 1 || pos > 4) {
            pos = leeNum(j.getNombre() + ", elige la fila en la que quieres colocar tu carta(acumularas todos los bueyes de dicha fila):\n");
        }
        return pos;
    }

    public boolean rondaFinalizada(List<Jugador> jugadores) {
        boolean fin = false;
        mostrarMensaje("LA RONDA HA FINALIZADO\nRECUENTO:\n");
        mostrarMensaje("-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.\n");
        for (Jugador j : jugadores) {
            int numBueyes = j.getBueyes();
            String nombre = j.getNombre();
            if (j.getBueyes() >= 66) {
                mostrarMensaje(nombre + " tiene " + numBueyes + " (ha sobrepasado los 66) por lo que ha perdido la partida\n");
                fin = true;
            } else {
                mostrarMensaje(nombre + " tiene " + numBueyes + " bueyes\n");
            }
        }
        mostrarMensaje("-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.\n");
        return fin;
    }

    public void mostrarGanadores(List<Jugador> ganadores) {
        StringBuilder sb = new StringBuilder("GANADOR/ES: ");
        for (Jugador ganador : ganadores) {
            sb.append(ganador.getNombre()).append(", ");
        }
        sb.deleteCharAt(sb.length() - 2);
        mostrarMensaje(sb.toString());
    }
}

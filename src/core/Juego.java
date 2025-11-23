/**
 * Representa el juego Toma 6, con sus reglas (definidas en el documento Primera entrega).
 * Se recomienda una implementación modular.
 */
package core;

import iu.IU;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Juego {

    private final IU iu;
    private Baraja baraja;
    private List<Jugador> jugadores;
    private Mesa mesa;

    public Juego(IU iu) {
        this.iu = iu;
        this.baraja = new Baraja();
        this.jugadores = new ArrayList<>();
        Collection<String> nombresJugadores = iu.pedirNombresJugadores();
        for (String nombre : nombresJugadores) {
            jugadores.add(new Jugador(nombre));
        }
        this.mesa = new Mesa();
    }

    public void jugar() {
        do {
            baraja.barajar();
            repartirJugadores();
            repartirMesa();
            iu.mostrarMesa(mesa);
            for (int i = 0; i < 10; i++) {
                for (Jugador j : jugadores) {
                    j.setSeleccionada(iu.seleccionarCarta(j));
                }
                ordenarJugadores(jugadores);
                iu.mostrarSeleccionadas(jugadores);
                for (Jugador j : jugadores) {
                    if (mesa.colocarCartas(j)) {
                        mesa.cartaMenor(j, (iu.seleccionarFila(j) - 1));
                    }
                }
                iu.mostrarMesa(mesa);
            }
            mesa.devolverCartas(baraja);
            for (Jugador j : jugadores) {
                j.devolverCartasJug(baraja);
            }
        } while (!iu.rondaFinalizada(jugadores));
        iu.mostrarGanadores(calcularGanadores(jugadores));
    }

    public void repartirJugadores() {
        for (Jugador jugador : jugadores) {
            for (int i = 0; i < 10; i++) {
                jugador.recibirCarta(baraja.sacarCarta());
            }
        }
    }

    public void repartirMesa() {
        for (int i = 0; i < 4; i++) {
            mesa.recibirCarta(baraja.sacarCarta(), i);
        }
    }

    public void ordenarJugadores(List<Jugador> Jugadores) {
        Collections.sort(jugadores, (jugador1, jugador2) -> jugador1.getSeleccionada().getNum() - jugador2.getSeleccionada().getNum());
    }

    public List<Jugador> calcularGanadores(List<Jugador> jugadores) {
        List<Jugador> ganadores = new ArrayList<>();
        int minBueyes = Integer.MAX_VALUE;
        for (Jugador j : jugadores) {
            int numBueyes = j.getBueyes();
            if (numBueyes < minBueyes) {
                minBueyes = numBueyes;
            }
        }
        for (Jugador j : jugadores) {
            int numBueyes = j.getBueyes();
            if (numBueyes == minBueyes) {
                ganadores.add(j);
            }
        }
        return ganadores;
    }
}

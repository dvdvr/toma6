/*
* Representa la baraja del juego Toma 6, en total 104 cartas, enumeradas del 1 al 104 con el número de bueyes
* correspondiente en función del valor de la misma (revisar condiciones en el enunciado del juego). 
* Estructura: se utilizará un TAD adecuado
* Funcionalidad: barajar las cartas, devolver la carta situada encima del montón de cartas
 */
package core;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

class Baraja {

    private List<Carta> baraja;

    public Baraja() {
        baraja = new ArrayList<>();
        int bueyes;
        for (int i = 1; i <= 104; i++) {
            if (i % 11 == 0 && i % 10 == 5) {
                bueyes = 7;
            } else if (i % 10 == 0) {
                bueyes = 3;
            } else if (i % 11 == 0) {
                bueyes = 5;
            } else if (i % 10 == 5) {
                bueyes = 2;
            } else {
                bueyes = 1;
            }
            baraja.add(new Carta(i, bueyes));
        }
    }

    public void barajar() {
        Collections.shuffle(baraja);
    }

    public Carta sacarCarta() {
        return baraja.remove(0);
    }

    public void recibirCarta(Carta c) {
        baraja.add(c);
    }
}

package core;

import java.util.List;
import java.util.ArrayList;

public class Mesa {

    private List<Carta>[] filas;

    public Mesa() {
        this.filas = new ArrayList[4];
        for (int i = 0; i < 4; i++) {
            filas[i] = new ArrayList<>();
        }
    }

    public void recibirCarta(Carta c, int i) {
        filas[i].add(c);
    }

    public boolean colocarCartas(Jugador j) {
        boolean cartaMenor = false;                             //booleano para el caso en el que la carta es menor que las de todas las filas
        Carta cartaSelec = j.getSeleccionada();                 //carta del jugador actual
        int numSelec = cartaSelec.getNum();                     //num de la carta seleccionada
        int menorDif = Integer.MAX_VALUE;                       //declara e inicializa una variable para guardar la menor diferencia entre las filas
        int filaMenorDif = -1;                                  //guarda la fila con la menor diferencia
        for (int i = 0; i < 4; i++) {                           //recorre todas las filas
            int numUltimaCarta = filas[i].get(filas[i].size() - 1).getNum(); //num de la ultima carta en dicha fila
            if (numSelec > numUltimaCarta) {                    //si la carta seleccionada es mayor que la carta de la fila calcula la diferencia y la guarda
                int dif = numSelec - numUltimaCarta;
                if (dif < menorDif) {
                    menorDif = dif;
                    filaMenorDif = i;
                }
            }
        }
        if (filaMenorDif == -1) {                               //la carta seleccionada es menor que la ultima carta de todas las filas
            cartaMenor = true;                                  //caso en el que la carta es menor
        } else {
            if (filas[filaMenorDif].size() == 5) {              //la fila correspondiente esta llena
                cartaMenor(j, filaMenorDif);
//                for (Carta carta : filas[filaMenorDif]) {       //recorre todas las cartas de la fila
//                    j.recibirAlMonton(carta);                   //añade la carta al monton del jugador
//                }
//                filas[filaMenorDif].clear();                    //vacia la lista
//                filas[filaMenorDif].add(cartaSelec);            //añade la carta a la fila correspondiente
            } else {
                filas[filaMenorDif].add(cartaSelec);            //añade la carta a la fila correspondiente
            }
        }
        return cartaMenor;
    }

    public void cartaMenor(Jugador j, int filaSelec) {
        for (Carta carta : filas[filaSelec]) {       //recorre todas las cartas de la fila
            j.recibirAlMonton(carta);                //añade la carta al monton del jugador
        }
        filas[filaSelec].clear();                    //vacia la lista
        filas[filaSelec].add(j.getSeleccionada());   //añade la carta a la fila correspondiente
    }

    public void devolverCartas(Baraja baraja) {
        for (int i = 0; i < 4; i++) {
            for (Carta c : filas[i]) {
                baraja.recibirCarta(c);
            }
            filas[i].clear();
        }
    }

    @Override
    public String toString() {
        int numFila = 1;
        StringBuilder sb = new StringBuilder();
        for (List<Carta> fila : filas) {
            sb.append("FILA ").append(numFila).append(":\n");
            for (Carta carta : fila) {
                sb.append(carta).append("\n");
            }
            numFila++;
        }
        return sb.toString();
    }
}

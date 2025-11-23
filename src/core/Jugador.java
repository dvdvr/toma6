/*
 * Representa a un jugador, identificado por el nombre y sus cartas de la mano
 * Estructura mano: se utilizará un TAD adecuado
 * Funcionalidad: Añadir carta a la mano (añadir la carta de foma que queden 
 * ordenadas de menor a mayor por su número), convertir a String el objeto Jugador (toString)
 */
package core;

import java.util.List;
import java.util.ArrayList;

public class Jugador {

    private String nombre;
    private List<Carta> mano;
    private Carta seleccionada;
    private List<Carta> monton;
    private int bueyes;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.bueyes = 0;
        this.mano = new ArrayList<>();
        this.monton = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public int getTamMano() {
        return mano.size();
    }

    public int getBueyes() {
        return this.bueyes;
    }

    public Carta getSeleccionada() {
        return seleccionada;
    }

    public void setSeleccionada(int pos) {
        this.seleccionada = mano.get(pos);
        mano.remove(pos);

    }

    public void recibirCarta(Carta c) {
        int indice = 0;
        while (indice < mano.size() && c.getNum() > mano.get(indice).getNum()) {
            indice++;
        }
        mano.add(indice, c);
    }

    public void recibirAlMonton(Carta c) {
        this.bueyes += c.getBueyes();
        monton.add(c);
    }

    public void devolverCartasJug(Baraja baraja) {
        for (Carta c : monton) {
            baraja.recibirCarta(c);
        }
        monton.clear();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Carta carta : mano) {
            sb.append(i).append(" - ").append(carta).append("\n");
            i++;
        }
        return sb.toString();
    }
}

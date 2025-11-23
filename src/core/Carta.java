/*
 * Representa una carta, formada por un número y la cantidad de bueyes correspondiente
 */
package core;

public class Carta {

    private int num;
    private int bueyes;

    public Carta(int num, int bueyes) {
        this.num = num;
        this.bueyes = bueyes;
    }

    public int getNum() {
        return num;
    }

    public int getBueyes() {
        return bueyes;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(num).append('(').append(bueyes).append(')');
        return sb.toString();
    }
}

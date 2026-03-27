package DeckOfCards;

/**
 * Clase abstracta que representa una carta genérica.
 * @author Cecilia Curlango Rosas
 * @version 2025-2
 */
public abstract class Carta implements Comparable<Carta> {

    private int valor;
    protected Palo palo;
    private String color;
    private int valorBajo;
    private boolean faceup;

    /**
     * Crea una carta que inicialmente no se ve.
     * @param valor valor de la carta (2-14)
     * @param palo palo de la carta
     * @param color color de la carta
     */
    public Carta(int valor, Palo palo, String color) {
        this.valor = valor;
        this.palo = palo;
        this.color = color;

        if (valor == 14) { // As
            valorBajo = 1;
        } else {
            valorBajo = valor;
        }

        faceup = false; // inicia boca abajo
    }

    /**
     * Voltea la carta para que NO se vea su contenido.
     */
    public void makeFaceDown() {
        faceup = false;
    }

    /**
     * Voltea la carta para que se vea su contenido.
     */
    public void makeFaceUp() {
        faceup = true;
    }

    /**
     * Indica si se ve la cara de la carta
     * @return true si está boca arriba, false si está boca abajo
     */
    public boolean isFaceUp() {
        return faceup;
    }

    @Override
    public String toString() {
        if (!faceup) {
            return "@";
        }
        return switch (valor) {
            case 14 -> "A" + palo.getFigura();
            case 11 -> "J" + palo.getFigura();
            case 12 -> "Q" + palo.getFigura();
            case 13 -> "K" + palo.getFigura();
            case 15 -> "Joker";
            default -> valor + palo.getFigura();
        };
    }

    /**
     * Compara si dos cartas tienen el mismo valor
     */
    public boolean tieneElMismoValor(Carta carta) {
        return valor == carta.valor;
    }

    /**
     * Compara si la carta tiene el mismo palo
     */
    public boolean tieneElMismoPalo(Palo palo) {
        return this.palo.equals(palo);
    }

    /**
     * Verifica si la carta es la siguiente en valor a otra
     */
    public boolean esLaSiguiente(Carta carta) {
        if (valor + 1 == carta.valor) {
            return true;
        }
        // Verificar si es As (14) y carta siguiente 2
        return valor == 14 && carta.valor == 2;
    }

    // --- Getters ---

    public int getValor() {
        return valor;
    }

    public Palo getPalo() {
        return palo;
    }

    public String getColor() {
        return color;
    }

    public int getValorBajo() {
        return valorBajo;
    }
}
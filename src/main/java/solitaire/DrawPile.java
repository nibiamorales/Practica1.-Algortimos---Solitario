package solitaire;

import DeckOfCards.CartaInglesa;
import java.util.ArrayList;

/**
 * Modela un mazo de cartas de solitario.
 * @author Cecilia Curlango
 * @version 2025
 */
public class DrawPile {

    private ArrayList<CartaInglesa> cartas;
    private int cuantasCartasSeEntregan = 3;

    public DrawPile() {
        DeckOfCards.Mazo mazo = new DeckOfCards.Mazo();
        cartas = mazo.getCartas();
        setCuantasCartasSeEntregan(3);
    }

    public void setCuantasCartasSeEntregan(int cuantasCartasSeEntregan) {
        this.cuantasCartasSeEntregan = cuantasCartasSeEntregan;
    }

    public int getCuantasCartasSeEntregan() {
        return cuantasCartasSeEntregan;
    }

    // ✅ MÉTODO ÚNICO Y CORREGIDO
    public ArrayList<CartaInglesa> getCartas(int cantidad) {

        ArrayList<CartaInglesa> retiradas = new ArrayList<>();

        int maximo = Math.min(cantidad, cartas.size());

        for (int i = 0; i < maximo; i++) {
            retiradas.add(cartas.remove(0));
        }

        return retiradas;
    }

    // ✅ MÉTODO QUE FALTABA Y ESTÁ USANDO SolitaireGame
    public ArrayList<CartaInglesa> retirarCartas() {
        return getCartas(cuantasCartasSeEntregan);
    }

    public boolean hayCartas() {
        return cartas.size() > 0;
    }

    public CartaInglesa verCarta() {
        if (!cartas.isEmpty()) {
            return cartas.get(cartas.size() - 1);
        }
        return null;
    }

    public void recargar(ArrayList<CartaInglesa> cartasAgregar) {
        cartas = cartasAgregar;
        for (CartaInglesa aCarta : cartas) {
            aCarta.makeFaceDown();
        }
    }

    @Override
    public String toString() {
        if (cartas.isEmpty()) {
            return "-E-";
        }
        return "@";
    }
}
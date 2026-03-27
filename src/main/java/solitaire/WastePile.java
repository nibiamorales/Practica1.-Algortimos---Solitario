package solitaire;

import DeckOfCards.CartaInglesa;

import java.util.ArrayList;
/**
 * Modela el montículo donde se colocan las cartas
 * que se extraen de Draw pile.
 *
 * @author (Cecilia Curlango Rosas)
 * @version (2025-2)
 */

public class WastePile {
    private ArrayList<CartaInglesa> cartas;

    public WastePile() {
        cartas = new ArrayList<>();
    }

    public void addCartas(ArrayList<CartaInglesa> nuevas) {
        cartas.addAll(nuevas);
    }

    public ArrayList<CartaInglesa> emptyPile() {
        ArrayList<CartaInglesa> pile = new ArrayList<>();
        if (!cartas.isEmpty()) {
            pile.addAll(cartas);
            cartas = new ArrayList<>();
        }
        return pile;
    }

    public CartaInglesa verCarta() {
        if (!cartas.isEmpty()) {
            return cartas.get(cartas.size() - 1);
        }
        return null;
    }

    public CartaInglesa getCarta() {
        if (!cartas.isEmpty()) {
            return cartas.remove(cartas.size() - 1);
        }
        return null;
    }

    public boolean hayCartas() {
        return !cartas.isEmpty();
    }

    @Override
    public String toString() {
        if (cartas.isEmpty()) {
            return "---";
        }
        CartaInglesa ultima = cartas.get(cartas.size() - 1);
        ultima.makeFaceUp();
        return ultima.toString();
    }
}
package solitaire;

import DeckOfCards.CartaInglesa;
import DeckOfCards.Palo;

import java.util.ArrayList;

/**
 * Modela un monículo donde se ponen las cartas
 * de un solo palo.
 *
 * @author Cecilia M. Curlango
 * @version 2025
 */
public class FoundationDeck {
    Palo palo;
    ArrayList<CartaInglesa> cartas = new ArrayList<>();

    public FoundationDeck(Palo palo) {
        this.palo = palo;
    }

    public boolean agregarCarta(CartaInglesa carta) {
        if (!carta.tieneElMismoPalo(palo)) return false;

        if (cartas.isEmpty()) {
            if (carta.getValorBajo() == 1) {
                cartas.add(carta);
                return true;
            }
        } else {
            CartaInglesa ultima = cartas.get(cartas.size() - 1);
            if (ultima.getValorBajo() + 1 == carta.getValorBajo()) {
                cartas.add(carta);
                return true;
            }
        }
        return false;
    }

    public CartaInglesa getUltimaCarta() {
        if (!cartas.isEmpty()) {
            return cartas.get(cartas.size() - 1);
        }
        return null;
    }

    public boolean estaVacio() {
        return cartas.isEmpty();
    }
}
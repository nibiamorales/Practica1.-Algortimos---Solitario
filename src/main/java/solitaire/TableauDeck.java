package solitaire;

import DeckOfCards.CartaInglesa;
import java.util.ArrayList;

public class TableauDeck {

    private ArrayList<CartaInglesa> cartas = new ArrayList<>();

    public void inicializar(ArrayList<CartaInglesa> cartas) {
        this.cartas = cartas;
        if (!cartas.isEmpty()) {
            cartas.get(cartas.size() - 1).makeFaceUp();
        }
    }

    public CartaInglesa viewCardStartingAt(int value) {

        for (CartaInglesa carta : cartas) {
            if (carta.isFaceUp() && carta.getValor() == value) {
                return carta;
            }
        }
        return null;
    }


    public ArrayList<CartaInglesa> removeStartingAt(int value) {

        ArrayList<CartaInglesa> removed = new ArrayList<>();

        int index = -1;

        for (int i = 0; i < cartas.size(); i++) {
            CartaInglesa carta = cartas.get(i);
            if (carta.isFaceUp() && carta.getValor() == value) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            while (cartas.size() > index) {
                removed.add(cartas.remove(index));
            }
        }

        return removed;
    }

    public CartaInglesa verUltimaCarta() {
        if (!cartas.isEmpty()) {
            return cartas.get(cartas.size() - 1);
        }
        return null;
    }

    public CartaInglesa removerUltimaCarta() {

        if (cartas.isEmpty()) return null;

        CartaInglesa ultima = cartas.remove(cartas.size() - 1);

        if (!cartas.isEmpty()) {
            cartas.get(cartas.size() - 1).makeFaceUp();
        }

        return ultima;
    }

    public boolean agregarCarta(CartaInglesa carta) {

        if (carta == null) return false;

        if (sePuedeAgregarCarta(carta)) {
            carta.makeFaceUp();
            cartas.add(carta);
            return true;
        }

        return false;
    }

    public boolean agregarBloqueDeCartas(ArrayList<CartaInglesa> bloque) {

        if (bloque == null || bloque.isEmpty()) return false;

        if (sePuedeAgregarCarta(bloque.get(0))) {
            cartas.addAll(bloque);
            return true;
        }

        return false;
    }

    public boolean sePuedeAgregarCarta(CartaInglesa carta) {

        if (carta == null) return false;

        if (!cartas.isEmpty()) {

            CartaInglesa ultima = cartas.get(cartas.size() - 1);

            return !ultima.getColor().equals(carta.getColor())
                    && ultima.getValor() == carta.getValor() + 1;

        } else {
            return carta.getValor() == 13; // Rey
        }
    }

    public boolean isEmpty() {
        return cartas.isEmpty();
    }

    public ArrayList<CartaInglesa> getCards() {
        return cartas;
    }
}
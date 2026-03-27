package solitaire;

import DeckOfCards.CartaInglesa;
import DeckOfCards.Palo;
import java.util.ArrayList;

public class SolitaireGame {
    private ArrayList<TableauDeck> tableau = new ArrayList<>();
    private ArrayList<FoundationDeck> foundation = new ArrayList<>();
    private DrawPile drawPile;
    private WastePile wastePile;

    public SolitaireGame() {
        drawPile = new DrawPile();
        wastePile = new WastePile();
        createTableaux();
        createFoundations();
    }

    private void actualizarCartasOcultas(int indice) {
        TableauDeck t = tableau.get(indice);
        if (!t.isEmpty() && !t.verUltimaCarta().isFaceUp()) {
            t.verUltimaCarta().makeFaceUp();
        }
    }

    public void drawCards() {
        ArrayList<CartaInglesa> cards = drawPile.retirarCartas();
        if (cards != null && !cards.isEmpty()) {
            for(CartaInglesa c : cards) c.makeFaceUp(); // Prueba de mazo
            wastePile.addCartas(cards);
        }
    }

    public void reloadDrawPile() {
        ArrayList<CartaInglesa> cards = wastePile.emptyPile();
        if (cards != null) drawPile.recargar(cards);
    }

    public boolean moveTableauToFoundation(int tIdx) {
        TableauDeck fuente = tableau.get(tIdx);
        CartaInglesa carta = fuente.verUltimaCarta();
        // Prueba de Fundación (As): verifica palo y valor
        if (carta != null && moveCartaToFoundation(carta)) {
            fuente.removerUltimaCarta();
            actualizarCartasOcultas(tIdx);
            return true;
        }
        return false;
    }

    public boolean moveTableauToTableau(int fIdx, int dIdx) {
        TableauDeck fuente = tableau.get(fIdx - 1);
        TableauDeck destino = tableau.get(dIdx - 1);

        // Prueba de Tableau: Solo colores opuestos y valor -1
        int valorE = destino.isEmpty() ? 13 : destino.verUltimaCarta().getValor() - 1;
        CartaInglesa inicio = fuente.viewCardStartingAt(valorE);

        if (inicio != null && destino.sePuedeAgregarCarta(inicio)) {
            destino.agregarBloqueDeCartas(fuente.removeStartingAt(valorE));
            actualizarCartasOcultas(fIdx - 1);
            return true;
        }
        return false;
    }

    private boolean moveCartaToFoundation(CartaInglesa carta) {
        int index = carta.getPalo().ordinal();
        return foundation.get(index).agregarCarta(carta);
    }

    public boolean moveWasteToTableau(int dIdx) {
        TableauDeck destino = tableau.get(dIdx - 1);
        CartaInglesa carta = wastePile.verCarta();
        if (carta != null && destino.agregarCarta(carta)) {
            wastePile.getCarta();
            return true;
        }
        return false;
    }

    public boolean moveWasteToFoundation() {
        CartaInglesa carta = wastePile.verCarta();
        if (carta != null && moveCartaToFoundation(carta)) {
            wastePile.getCarta();
            return true;
        }
        return false;
    }

    public DrawPile getDrawPile() { return drawPile; }
    public WastePile getWastePile() { return wastePile; }
    public ArrayList<TableauDeck> getTableau() { return tableau; }
    public ArrayList<FoundationDeck> getFoundations() { return foundation; }

    private void createFoundations() {
        for (Palo p : Palo.values()) foundation.add(new FoundationDeck(p));
    }

    private void createTableaux() {
        for (int i = 0; i < 7; i++) {
            TableauDeck t = new TableauDeck();
            t.inicializar(drawPile.getCartas(i + 1));
            tableau.add(t);
        }
    }
}
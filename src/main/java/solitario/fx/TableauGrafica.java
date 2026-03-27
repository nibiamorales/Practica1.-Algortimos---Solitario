package solitario.fx;
import javafx.scene.layout.Pane;
import solitaire.TableauDeck;
import DeckOfCards.CartaInglesa;

public class TableauGrafica extends Pane {
    public TableauGrafica(TableauDeck d, int id, int sel, JuegoFX gui) {
        setPrefWidth(100); setMinHeight(600);
        double offsetY = 0;

        if (d.isEmpty()) {
            getChildren().add(new CartaGrafica(null).createEmptySlot());
        } else {
            for (CartaInglesa c : d.getCards()) {
                CartaGrafica cg = new CartaGrafica(c);
                cg.setLayoutY(offsetY);


                if (sel == id && c == d.verUltimaCarta()) {
                    cg.setStyle("-fx-effect: dropshadow(three-pass-box, yellow, 15, 0.5, 0, 0);");
                }

                getChildren().add(cg);
                // si la carta esta boca arriba, se forma la de abajo
                offsetY += c.isFaceUp() ? 35 : 15;
            }
        }

        this.setOnMouseClicked(e -> gui.manejarClicColumna(id));
    }
}
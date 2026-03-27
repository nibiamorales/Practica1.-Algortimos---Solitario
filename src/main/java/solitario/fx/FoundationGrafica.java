package solitario.fx;
import javafx.scene.layout.StackPane;
import solitaire.FoundationDeck;

public class FoundationGrafica extends StackPane {
    public FoundationGrafica(FoundationDeck f, int id, JuegoFX gui){
        getChildren().add(new CartaGrafica(f.getUltimaCarta()));
        this.setOnMouseClicked(e -> gui.manejarClicFoundation(id));
    }
}
package solitario.fx;

import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import solitaire.SolitaireGame;
import java.util.ArrayList;

public class JuegoFX extends Pane{
    private SolitaireGame juego;
    private HBox zonaSuperior = new HBox(25);
    private HBox zonaTableau = new HBox(25);

    private int colSeleccionada = -1;

    public JuegoFX(){
        this.juego = new SolitaireGame();
        this.setStyle("-fx-background-color: #2e7d32;"); // Verde billar
        setPrefSize(1100, 800);

        zonaSuperior.setLayoutX(50); zonaSuperior.setLayoutY(40);
        zonaTableau.setLayoutX(50); zonaTableau.setLayoutY(240);

        getChildren().addAll(zonaSuperior, zonaTableau);
        dibujarTodo();
    }

    public void dibujarTodo() {
        zonaSuperior.getChildren().clear();
        zonaTableau.getChildren().clear();

        HBox mazoBox = new HBox(15);
        CartaGrafica mazoCerrado = new CartaGrafica(null);
        mazoCerrado.setOnMouseClicked(e -> {
            if (juego.getDrawPile().hayCartas()) juego.drawCards();
            else juego.reloadDrawPile();
            colSeleccionada = -1; // reseta la seleccion de robar
            dibujarTodo();
        });

        CartaGrafica descarte = new CartaGrafica(juego.getWastePile().verCarta());
        if (colSeleccionada == 0) descarte.setStyle("-fx-effect: dropshadow(three-pass-box, yellow, 10, 0, 0, 0);");
        descarte.setOnMouseClicked(e -> {
            colSeleccionada = 0;
            dibujarTodo();
        });

        mazoBox.getChildren().addAll(mazoCerrado, descarte);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);


        HBox foundationsBox = new HBox(15); //colocacion de cartas arriba a la dereecha, fundaciones
        for (int i = 0; i < 4; i++) {
            foundationsBox.getChildren().add(new FoundationGrafica(juego.getFoundations().get(i), i, this));
        }

        zonaSuperior.getChildren().addAll(mazoBox, spacer, foundationsBox);

        //tabla de juego (abajo)
        for (int i = 0; i < 7; i++) {
            zonaTableau.getChildren().add(new TableauGrafica(juego.getTableau().get(i), i + 1, colSeleccionada, this));
        }
    }

    public void manejarClicColumna(int idCol) {
        if (colSeleccionada == -1) {
            // primer clic, seleccionar
            if (!juego.getTableau().get(idCol - 1).isEmpty()) {
                colSeleccionada = idCol;
            }
        } else {
            // segundo clic, se mueve la carta
            if (colSeleccionada == 0){
                juego.moveWasteToTableau(idCol);
            } else {
                juego.moveTableauToTableau(colSeleccionada, idCol);
            }
            colSeleccionada = -1;
        }
        dibujarTodo();
    }

    public void manejarClicFoundation(int id) {
        if (colSeleccionada == 0) {
            juego.moveWasteToFoundation();
        } else if (colSeleccionada > 0) {
            juego.moveTableauToFoundation(colSeleccionada - 1);
        }
        colSeleccionada = -1;
        dibujarTodo();
    }
}
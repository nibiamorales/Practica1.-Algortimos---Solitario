package solitario.fx;

import DeckOfCards.CartaInglesa;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class CartaGrafica extends StackPane{

    private CartaInglesa carta;
    private static final Map<String, Image> cache = new HashMap<>();

    public CartaGrafica(CartaInglesa carta) {
        this.carta = carta;
        setPrefSize(100, 140);// dimensiones de mi carta
        actualizarVista();
    }


    public void actualizarVista(){
        getChildren().clear();

        if (carta == null) {
            getChildren().add(createEmptySlot()); // si no hay carta, se dibuja el espacio vacio
            return;
        }

        String nombreArchivo;
        if (carta.isFaceUp()) {
            nombreArchivo = mapearNombreKenney();
        } else {
            nombreArchivo = "card_back.png";
        }

        Image img = cargarImagen(nombreArchivo);

        if (img != null) {
            ImageView view = new ImageView(img);
            view.setFitWidth(100);
            view.setFitHeight(140);
            view.setPreserveRatio(true);
            getChildren().add(view);
        } else {
            getChildren().add(createEmptySlot());
        }
    }

    private String mapearNombreKenney(){
        String nombrePalo = carta.getPalo().name().toLowerCase();
        String paloStr;

        if (nombrePalo.contains("diamante") || nombrePalo.contains("diamond")) paloStr = "diamonds";
        else if (nombrePalo.contains("corazon") || nombrePalo.contains("heart")) paloStr = "hearts";
        else if (nombrePalo.contains("trebol") || nombrePalo.contains("club")) paloStr = "clubs";
        else if (nombrePalo.contains("espada") || nombrePalo.contains("pica") || nombrePalo.contains("spade")) paloStr = "spades";
        else paloStr = "clubs"; // default

        int valor = carta.getValor();
        String valorStr;

        // AS es 14
        if (valor == 14) valorStr = "A";
        else if (valor == 11) valorStr = "J";
        else if (valor == 12) valorStr = "Q";
        else if (valor == 13) valorStr = "K";
        else valorStr = String.format("%02d", valor);

        return "card_" + paloStr + "_" + valorStr + ".png";
    }

    private Image cargarImagen(String nombre) {
        if (cache.containsKey(nombre)) {
            return cache.get(nombre);
        }

        String ruta = "/cards_large/" + nombre;
        InputStream is = getClass().getResourceAsStream(ruta);

        if (is == null) {
            System.err.println("Error: No se encontró la imagen en " + ruta);
            return null;
        }

        Image img = new Image(is);
        cache.put(nombre, img);
        return img;
    }


    public StackPane createEmptySlot() {
        StackPane sp = new StackPane();
        sp.setPrefSize(100, 140);
        sp.setStyle(
                "-fx-border-color: rgba(255, 255, 255, 0.3);" +
                        "-fx-border-width: 2;" +
                        "-fx-border-style: segments(10, 15, 10, 15) line-cap round;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-color: rgba(0, 0, 0, 0.1);" +
                        "-fx-background-radius: 10;"
        );
        return sp;
    }
}
package solitario.fx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class MainFX extends Application {

    @Override
    public void start(Stage stage) {

        JuegoFX root = new JuegoFX();

        // tmaño de la ventana
        Scene scene = new Scene(root, 1100, 800);

        stage.setTitle("Solitario ");
        stage.setScene(scene);

        // centrar ventana
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
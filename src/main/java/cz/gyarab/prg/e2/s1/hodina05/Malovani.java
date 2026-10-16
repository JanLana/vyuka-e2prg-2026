package cz.gyarab.prg.e2.s1.hodina05;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class Malovani extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Vytvoření kolečka: poloměr = 50px, barva = modrá
        Circle circle = new Circle(50, Color.DODGERBLUE);

        // StackPane automaticky vycentruje kolečko uprostřed okna
        StackPane root = new StackPane(circle);

        Scene scene = new Scene(root, 400, 400);

        primaryStage.setTitle("Kolečko");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
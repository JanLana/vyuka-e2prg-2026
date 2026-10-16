package cz.gyarab.prg.e2.s2.hodina05;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class GUIApp extends Application {

    private Pane canvas;

    @Override
    public void start(Stage primaryStage) {
        // Prázdná plocha
        canvas = new Pane();

        // Přidání kruhu: addCircle(x, y, poloměr, barva)
        addCircle(150, 150, 40, Color.DODGERBLUE);
        addCircle(350, 250, 60, Color.RED);

        // Přidání čtverce: addSquare(x, y, strana, barva)
        addSquare(50, 50, 80, Color.GREEN);
        addSquare(250, 100, 100, Color.ORANGE);

        // namaluj scenu
        Scene scene = new Scene(canvas, 400, 400);
        primaryStage.setTitle("Malovani");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public void addCircle(double x, double y, double radius, Color color) {
        Circle circle = new Circle(x, y, radius, color);
        canvas.getChildren().add(circle);
    }

    // Pomocná metoda pro přidání čtverce
    public void addSquare(double x, double y, double size, Color color) {
        Rectangle square = new Rectangle(x, y, size, size);
        square.setFill(color);
        canvas.getChildren().add(square);
    }

    public static void main(String[] args) {
        launch(args);
    }
}

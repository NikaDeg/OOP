package view;

import controller.PetController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class PetView extends Application {
    private static final int sizeOfCanvas = 400;
    private static final int sizeOfPet = 60;

    private Canvas canvas;
    private GraphicsContext gc;
    private Image petImage;
    private PetController controller;

    public void init() {
        controller = new PetController(this);
    }

    public void start(Stage primaryStage) {
        canvas = new Canvas(sizeOfCanvas, sizeOfCanvas);
        gc = canvas.getGraphicsContext2D();

        petImage = new Image(getClass().getResourceAsStream("/dinoNoBackground.jpeg"));

        canvas.setOnMouseMoved(event ->
                controller.mouseMoved(event.getX(), event.getY()));
        canvas.setOnMouseExited(event ->
                controller.mouseExited());

        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, sizeOfCanvas, sizeOfCanvas);
        primaryStage.setTitle("My virtual Dino");
        primaryStage.setScene(scene);
        primaryStage.show();

        updateCanvas(controller.getPetX(), controller.getPetY());
    }

    public void updateCanvas(double petX, double petY) {
        gc.clearRect(0, 0, sizeOfCanvas, sizeOfCanvas);
        gc.drawImage(petImage, petX - sizeOfPet / 2.0, petY - sizeOfPet / 2.0, sizeOfPet, sizeOfPet);
    }
}
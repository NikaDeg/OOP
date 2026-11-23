package controller;

import javafx.application.Platform;

public class PetMover {
    private PetController controller;

    public PetMover(PetController controller) {
        this.controller = controller;
    }

    public void start() {
        new Thread(() -> {
            while (controller.keepRunning()) {
                controller.movePet();
                Platform.runLater(() -> controller.updateView());
                try {
                    Thread.sleep(40);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    return;
                }
            }
        }).start();
    }
}
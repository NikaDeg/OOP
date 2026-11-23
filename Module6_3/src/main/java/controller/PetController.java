package controller;

import model.PetModel;
import view.PetView;

public class PetController {
    private static final double steps = 5;
    private PetModel pet;
    private PetView gui;
    private PetMover mover;

    private double targetX;
    private double targetY;
    private boolean isMoving = false;
    private boolean threadRunning = false;


    public PetController(PetView gui) {
        this.gui = gui;
        this.pet = new PetModel(200, 200);
        this.mover = new PetMover(this);
    }
    public void startMovement() {
        mover.start();
    }

    public synchronized void mouseMoved(double mouseX, double mouseY) {
        targetX = mouseX;
        targetY = mouseY;
        isMoving = true;
        if (!threadRunning) {
            threadRunning = true;
            mover.start();
        }
    }

    public synchronized void mouseExited() {
        isMoving = false;
    }
    public synchronized boolean keepRunning() {
        if (!isMoving) {
            threadRunning = false;
            return false;
        }
        return true;
    }

    public void movePet() {
        double distanceX = targetX - pet.getX();
        double distanceY = targetY - pet.getY();
        double distanceHypotenuse = Math.sqrt(distanceX * distanceX + distanceY * distanceY);

        if (distanceHypotenuse <= steps) {
            pet.setLocation(targetX, targetY);
            isMoving = false;
        } else {
            double newX = pet.getX() + steps * distanceX / distanceHypotenuse;
            double newY = pet.getY() + steps * distanceY / distanceHypotenuse;
            pet.setLocation(newX, newY);
        }
    }
    public void updateView() {
        gui.updateCanvas(pet.getX(), pet.getY());
    }

    public double getPetX() { return pet.getX(); }
    public double getPetY() { return pet.getY(); }
}
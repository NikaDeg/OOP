public class Car {
    private double gasolineTankCapacity;
    private double speed;
    private double gasolineLevel;
    private String typeName;
    private double targetSpeed;
    private boolean cruiseOnOff;

    public Car(String typeName) {
        speed = 0;
        gasolineLevel = 0;
        this.typeName = typeName;
    }
//FOR THE TASK 2

    public Car(double speed, double gasolineTankCapacity) {
        this.speed = speed;
        this.gasolineTankCapacity = gasolineTankCapacity;
        cruiseOnOff = false;
    }

    public void accelerate() {
        System.out.println("Cruise control is ON, accelerating: ");
        while (targetSpeed > speed) {
            speed += 1;
            System.out.println("Car's speed is " + speed + " km/h");
        }
    }

    public void decelerate() {
        System.out.println("Cruise control is ON, decelerating: ");
        while (speed > targetSpeed) {
            speed -= 1;
            System.out.println("Car's speed is " + speed + " km/h");
        }
    }

    public double getSpeed() {
        return speed;
    }

    public String getTypeName() {
        return typeName;
    }

    public void fillTank() {
        gasolineLevel = 100;
    }

    public double getGasolineLevel() {
        return gasolineLevel;
    }


    //FOR THE TASK 4

    public void setTargetSpeed(double targetSpeed) {
        this.targetSpeed = targetSpeed;
    }

    public double getTargetSpeed() {
        return targetSpeed;
    }

    public boolean turnCruiseOnOff() {

        if (cruiseOnOff) {
            cruiseOnOff = false;
            return false;
        }
        if (targetSpeed >= 30 && targetSpeed <= 120) {
            cruiseOnOff = true;
            if (targetSpeed > speed) {
                accelerate();
            } else if (targetSpeed < speed) {
                decelerate();
            }
            return true;
        } else {
            System.out.print("reaching the target speed is not possible ");
            return false;
        }
    }
    public boolean isCruiseOn() {
        return cruiseOnOff;
    }
}
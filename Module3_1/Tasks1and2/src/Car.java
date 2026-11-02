public class Car {
    private double speed;
    private String typeName;
    private double targetSpeed;
    private boolean cruiseOnOff;

    public Car(String typeName, double speed) {
        this.typeName = typeName;
        this.speed = speed;
        cruiseOnOff = false;
    }

    public double speedStep() {
        return 1.0;
    }

    public void accelerate() {
        System.out.println("Cruise control is ON, accelerating: ");
        while (targetSpeed > speed) {
            speed = Math.min(speed + speedStep(), targetSpeed);
            System.out.println("Car's speed is " + speed + " km/h");
        }
    }

    public void decelerate() {
        System.out.println("Cruise control is ON, decelerating: ");
        while (speed > targetSpeed) {
            speed = Math.max(speed - speedStep(), targetSpeed);
            System.out.println("Car's speed is " + speed + " km/h");
        }
    }

    public double getSpeed() {
        return speed;
    }

    public String getTypeName() {
        return typeName;
    }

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

    public double getGasolineConsumption() {
        return 1.0;
    }
}
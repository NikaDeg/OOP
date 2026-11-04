public class Car extends AbstractVehicle {
    private String fuel;
    private String color;

    public Car(String fuel, String color, int wheels, double distance, double fuelSpent) {
        super(wheels, distance, fuelSpent);
        this.fuel = fuel;
        this.color = color;
    }

    @Override
    public void start() {
        System.out.println("Car is starting...");
    }

    @Override
    public void stop() {
        System.out.println("Car is stopping...");
    }

    @Override
    public String getInfo() {
        System.out.println("Car info: ");
        String info = "Type: Car Fuel: " + fuel + " Color: " + color;
        return info;
    }

    @Override
    public void makeSound() {
        System.out.println("BRR");
    }

    @Override
    public double calculateFuelEfficiency() {
        return fuelSpent / distance;
    }
}

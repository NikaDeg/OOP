public class Motorcycle extends AbstractVehicle {
    private String fuel;
    private String color;

    public Motorcycle(String fuel, String color,int wheels, double distance, double fuelSpent) {
        super(wheels,distance,fuelSpent);
        this.fuel = fuel;
        this.color = color;
    }

    @Override
    public void start() {
        System.out.println("Motorcycle is starting...");
    }

    @Override
    public void stop() {
        System.out.println("Motorcycle is stopping...");
    }

    @Override
    public String getInfo() {
        System.out.println("Motorcycle info: ");
        String info = "Type: Motorcycle Fuel: " + fuel + " Color: " + color;
        return info;
    }

    @Override
    public void makeSound() {
        System.out.println("TRRR");
    }

    @Override
    public double calculateFuelEfficiency() {
        return fuelSpent / distance;
    }
}

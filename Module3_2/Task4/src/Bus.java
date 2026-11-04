public class Bus extends AbstractVehicle{
    private String fuel;
    private int capacity;

    public Bus(String fuel, int capacity, int wheels, double distance, double fuelSpent) {
        super(wheels, distance, fuelSpent);
        this.fuel = fuel;
        this.capacity = capacity;
    }

    @Override
    public void start() {
        System.out.println("Bus is starting...");
    }

    @Override
    public void stop() {
        System.out.println("Bus is stopping...");
    }

    @Override
    public String getInfo() {
        System.out.println("Bus info: ");
        String info = "Type: Bus Fuel: " + fuel + " Capacity: " + capacity + " passengers";
        return info;
    }

    @Override
    public void makeSound() {
        System.out.println("SHHH");
    }

    @Override
    public double calculateFuelEfficiency() {
        return fuelSpent / distance;
    }
}

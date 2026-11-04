public class ElectricCar extends AbstractVehicle {
    private String color;
    private String type;

    public ElectricCar(int wheels, String color) {
        super(wheels);
        this.color = color;
        this.type = "Electric";
    }

    @Override
    public void charge() {
        System.out.println("Charging..");
    }

    @Override
    public void makeSound() {
        System.out.println("no sound...");
    }

    @Override
    public String getInfo() {
        System.out.println("electricCar info: ");
        String info = "Type:" + type + " Car  Color: " + color;
        return info;
    }
    @Override
    public void start() {
        System.out.println("Electric car is starting...");
    }

    @Override
    public void stop() {
        System.out.println("Electric car is stopping...");
    }

}

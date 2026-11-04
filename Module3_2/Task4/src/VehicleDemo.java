public class VehicleDemo {
    public static void main(String[] args) {
        Car car = new Car("Electric", "Blue", 4, 100, 5);
        Motorcycle motorcycle = new Motorcycle("Petrol", "Black", 2, 30, 1);
        Bus bus = new Bus("Diesel", 50, 4, 40, 10);

        System.out.println("Vehicle Demo");

        car.start();
        car.stop();
        System.out.println(car.getInfo());

        motorcycle.start();
        motorcycle.stop();
        System.out.println(motorcycle.getInfo());

        bus.start();
        bus.stop();
        System.out.println(bus.getInfo());

        System.out.println("car wheels: " + car.getWheels());
        car.makeSound();
        System.out.println("motorcycle wheels: " + motorcycle.getWheels());
        motorcycle.makeSound();
        System.out.println("bus wheels: " + bus.getWheels());
        bus.makeSound();
        bus.setNumberOfWheels(6);
        System.out.println("bus wheels: " + bus.getWheels());

        System.out.println("car fuel efficiency: " + car.calculateFuelEfficiency() + " l/km");
        System.out.println("motorcycle fuel efficiency: " + motorcycle.calculateFuelEfficiency() + " mpg");
        System.out.println("bus fuel efficiency: " + bus.calculateFuelEfficiency() + " L/km");
    }
}


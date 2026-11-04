public class VehicleDemo {
    public static void main(String[] args){
        Car car = new Car("Electric", "Blue", 4);
        Motorcycle motorcycle = new Motorcycle("Petrol", "Black", 2);
        Bus bus = new Bus("Diesel", 50, 4);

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


        System.out.println("car wheels: "+car.getWheels());
        car.makeSound();
        System.out.println("motorcycle wheels: "+motorcycle.getWheels());
        motorcycle.makeSound();
        System.out.println("bus wheels: "+bus.getWheels());
        bus.makeSound();
        bus.setNumberOfWheels(6);
        System.out.println("bus wheels: "+bus.getWheels());

    }
}

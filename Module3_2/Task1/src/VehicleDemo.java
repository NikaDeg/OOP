public class VehicleDemo {
    public static void main(String[] args){
        Car car = new Car("Electric", "Blue");
        Motorcycle motorcycle = new Motorcycle("Petrol", "Black");
        Bus bus = new Bus("Diesel", 50);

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
    }
}

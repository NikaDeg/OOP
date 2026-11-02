public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 0);
        SportsCar sports = new SportsCar("Sports", 0);
        Bus bus = new Bus("Bus", 0, 50);

        car.setTargetSpeed(32);
        car.turnCruiseOnOff();

        sports.setTargetSpeed(32);
        sports.turnCruiseOnOff();

        System.out.println(car.getGasolineConsumption() + " vs " + sports.getGasolineConsumption());

        bus.passengersEnter(30);
        bus.passengersEnter(30);
        bus.passengersExit(10);
    }
}
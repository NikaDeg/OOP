public class Bus extends Car {
    private int capacity;
    private int passengersOnTheBus;

    public Bus(String typeName, double speed, int capacity) {
        super(typeName, speed);
        this.capacity = capacity;
    }

    public void passengersEnter(int passengers) {
        if (passengers + passengersOnTheBus <= capacity && passengers > 0) {
            passengersOnTheBus += passengers;
            System.out.println(passengers + " passengers have entered a bus, free spots available: " + (capacity - passengersOnTheBus));
            System.out.println("Total amount of passengers on the bus: " + passengersOnTheBus);
        } else {
            System.out.println("Error");
        }
    }

    public void passengersExit(int passengers) {
        if (passengers <= passengersOnTheBus && passengers > 0) {
            passengersOnTheBus -= passengers;
            System.out.println(passengers + " passengers have left a bus, free spots available: " + (capacity - passengersOnTheBus));
            System.out.println("Total amount of passengers on the bus: " + passengersOnTheBus);
        } else {
            System.out.println("Error");
        }
    }
}

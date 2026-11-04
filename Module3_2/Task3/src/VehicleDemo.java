public class VehicleDemo {
    public static void main(String[] args){
        System.out.println("Vehicle Demo");

        ElectricCar electricCar = new ElectricCar(4,"White");
        ElectricMotorcycle electricMotorcycle = new ElectricMotorcycle(2, "Green");

        electricCar.start();
        electricCar.stop();
        System.out.println(electricCar.getInfo());
        electricCar.charge();
        electricCar.makeSound();
        System.out.println("electricCar wheels: "+electricCar.getWheels());

        electricMotorcycle.start();
        electricMotorcycle.stop();
        System.out.println(electricMotorcycle.getInfo());
        electricMotorcycle.charge();
        electricMotorcycle.makeSound();
        System.out.println("electricMotorcycle wheels: "+electricMotorcycle.getWheels());


    }
}

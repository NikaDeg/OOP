import java.util.Scanner;
public class CarDriver {
    public static void main(String[] args) {
//        Car myCar = new Car("Toyota Corolla");
//        myCar.fillTank();
//
//        for (int i = 0; i < 6; i++) {
//            myCar.accelerate();
//            System.out.println(myCar.getTypeName() + ": speed is " + myCar.getSpeed() + " km/h");
//        }
//
//        while (myCar.getSpeed() > 0) {
//            //myCar.decelerate(15);
//            System.out.println(myCar.getTypeName() + ": speed is " + myCar.getSpeed() + " km/h");
//        }

        Car myCar = new Car(50, 45);
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter target speed: ");
        double targetSpeed = Double.parseDouble(scanner.nextLine());
        myCar.setTargetSpeed(targetSpeed);

        myCar.turnCruiseOnOff();
    }
}
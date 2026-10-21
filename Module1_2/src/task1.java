import java.util.Scanner;

public class task1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter temperature in Farenheit: ");
        double temperatureInFarenheit= Double.parseDouble(scanner.nextLine());
        double temperatureInCelsius = ((temperatureInFarenheit - 32.0) * (5/9.0));
        System.out.printf("Converted to Celsius: %.1f", temperatureInCelsius );
        scanner.close();
    }
}

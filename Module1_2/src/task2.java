import java.util.Scanner;
public class task2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a first length: ");
        int firstLeg = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter a second length: ");
        int secondLeg = Integer.parseInt(scanner.nextLine());
        double hypotenuse = Math.sqrt(Math.pow(firstLeg,2)+ Math.pow(secondLeg,2));
        System.out.println("The length of the hypotenuse is: " + hypotenuse);
        scanner.close();
    }
}

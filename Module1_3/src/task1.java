import java.util.Scanner;
public class task1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter coefficient a: ");
        double a = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter coefficient b: ");
        double b = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter coefficient c: ");
        double c = Double.parseDouble(scanner.nextLine());
        double checkRootsFormula = (Math.pow(b,2) - 4*a*c);

        if (checkRootsFormula > 0){
            double firstRoot = (-b + Math.sqrt(checkRootsFormula))/(2*a);
            double secondRoot = (-b - Math.sqrt(checkRootsFormula))/(2*a);
            System.out.println("Root 1: " + firstRoot + " Root 2: " + secondRoot);
        } else if (checkRootsFormula == 0){
            double oneRoot = (-b/(2*a));
            System.out.println("Only one root: " + oneRoot );
        } else {
            System.out.println("No real roots");
        }


    }
}

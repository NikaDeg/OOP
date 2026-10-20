import java.util.Scanner;

public class task3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Give the first number:");
        int first = Integer.parseInt(scanner.nextLine());

        System.out.println("Give the second number:");
        int second = Integer.parseInt(scanner.nextLine());

        System.out.println("Give the third number:");
        int third = Integer.parseInt(scanner.nextLine());

        System.out.println("The sum of the numbers is " + (first + second + third));
        System.out.println("The product of the numbers is " + (first * second * third));
        System.out.println("The average of the numbers is " + ((first + second + third)/ 3.0));

    }
}
// since we needed average as a float, but we had 3 numbers as integers,
// I just added in average formula /3.0 - so the result is in float format,
// but sum and average are not affected by that

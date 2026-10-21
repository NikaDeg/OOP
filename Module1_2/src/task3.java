import java.util.Scanner;
public class task3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter weight in grams: ");
        int weightInGrams = Integer.parseInt(scanner.nextLine());

        int leiviskä = (int)(weightInGrams / (20 * 32 * 13.28));
        int naula = (int)((weightInGrams-leiviskä * 20 * 32 * 13.28) /( 32 * 13.28));
        double luoti = (weightInGrams-leiviskä * 20 * 32 * 13.28-naula * 32 * 13.28) / 13.28;


        System.out.print(weightInGrams +" grams is " + leiviskä + " leiviskä, " + naula + " naula, ");
        System.out.printf( "%.2f", luoti );
        System.out.print(" luoti.");
    }
}

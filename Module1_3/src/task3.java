import java.util.Scanner;
public class task3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int startInteger;
        int endInteger;
        do {
            System.out.print("Enter positive start integer: ");
            startInteger = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter positive end integer: ");
            endInteger = Integer.parseInt(scanner.nextLine());
            if (startInteger >= endInteger || startInteger <= 0 || endInteger <= 0 ){
                System.out.println("Start integer should be < than end integer.");
            }
        } while (startInteger >= endInteger || startInteger <= 0 || endInteger <= 0 );

        System.out.print("Prime numbers in provided range: ");

        for (int i = startInteger; i<=endInteger; i++){
           int sumOfDivisions = 0;
           for (int j = i; j > 0 ; j--) {
               if (i % j == 0) {
                   sumOfDivisions += 1;
               }
           }
           if (sumOfDivisions == 2){
               System.out.print(i + " ");
           }
        }
    }
}

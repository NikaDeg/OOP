import java.util.Scanner;
public class task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];

        System.out.println("Enter the integers into the array: ");

        for (int i = 0; i < size; i++) {
            System.out.print("Integer " + (i+1) + ": " );
            numbers[i] = scanner.nextInt();
        }
        int[] numbersNoDuplicates = new int[size];
        int amount = 0;

        for (int i = 0; i < size; i++){
            boolean duplicate = false;
            for (int j = 0 ; j < amount; j++ ){
                if (numbers[i] == numbersNoDuplicates[j]) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate){
                numbersNoDuplicates[amount] = numbers[i];
                amount++;
            }
        }
        System.out.print("Array with no duplicates: ");
        for (int i = 0; i < amount; i++){
            System.out.print( numbersNoDuplicates[i] + " ");
        }

    }
}

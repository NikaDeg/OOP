import java.util.Scanner;
public class task2 {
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
        int maxSum = Integer.MIN_VALUE;
        int index1 = 0;
        int index2  = 0;

        for (int i = 0; i < size; i++){
            int sum = 0;
            for (int j = i; j < size; j++){
                sum = sum + numbers[j];
                if (maxSum < sum){
                    maxSum = sum;
                    index1 = i;
                    index2 = j;
                }
            }
        }

        System.out.println("Max sum is: " + maxSum);
        System.out.print("Integers: " + (index1 + 1) + " - " + (index2 + 1));

    }
}

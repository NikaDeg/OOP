import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("First number: ");
        int first = scanner.nextInt();
        System.out.print("Last number: ");
        int last = scanner.nextInt();

        Thread oddThread  = new Thread(new OddNumbers(first, last));
        Thread evenThread = new Thread(new EvenNumbers(first, last));

        oddThread.start();
        evenThread.start();

        try {
            oddThread.join();
            evenThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Done.");
    }
}
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FibonacciCreation {
    public static void main(String[] args) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("fibonacci.csv"))) {
            long[] fib = new long[60];
            fib[0] = 0;
            fib[1] = 1;

            for (int i = 2; i < 60; i++) {
                fib[i] = fib[i - 1] + fib[i - 2];
            }

            for (int i = 0; i < 60; i++) {
                writer.write(fib[i] + "");
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
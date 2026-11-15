import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        final int size = 100000;
        int[] numbers = new int[size];

        for (int i = 0; i < size; i++)
            numbers[i] = (int)((Math.random() * 10)+1);

        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Our system has " + cores + " processor cores");

        ArrayList<SumCalculation> allSums = new ArrayList<>();
        int portion = size / cores;

        for (int i = 0; i < cores; i++) {
            int start = i * portion;
            int end = start + portion;

            allSums.add(new SumCalculation(numbers, start, end));
        }


        for (SumCalculation s : allSums)
            s.start();

        int total = 0;
        for (SumCalculation s : allSums) {
            try {
                s.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            total += s.getSum();
        }

        System.out.println("Sum: " + total);

    }
}
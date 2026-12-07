import java.util.Arrays;

public class Main {
    public static void main(String[] args){
        int[] numbers ={1, 2, 3, 4, 5, 70, 56, 98, 22};
        double mean = Arrays.stream(numbers)
                        .average()
                        .getAsDouble();
        System.out.println("Mean: " + mean);

        int sum = Arrays.stream(numbers)
                        .filter(n -> n%2 == 0)
                        .map(n -> n * 2)
                        .sum();
        System.out.println("Sum: " + sum);

    }
}


public class Calculator {
    private int value;
    public Calculator(){
        this.value = 0;
    }
    public void reset() {
        value = 0;
    }
// copilot:
    public void add(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Negative numbers are not allowed: " + number);
        }
        value += number;
    }
    public int getValue() {
        return value;
    }
    //copilot:

    public int sum(int a, int b) {
        if (a < 0 || b < 0) {
            throw new IllegalArgumentException("Negative numbers are not allowed: " + a + ", " + b);
        }
        return a + b;
    }

    // comment (by copilot): The main method is used to test the functionality of the Calculator class. It creates an instance of the Calculator, performs some addition operations, and prints the results to the console.
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        calculator.add(5);
        calculator.add(10);
        calculator.add(20);
        System.out.println("Sum after add(): " + calculator.getValue());

        System.out.println("sum method: " + calculator.sum(5, 10));

        calculator.reset();

    }
}

# Calculator

This program is a simple calculator that adds positive integers. It keeps a running total, and it throws an exception if you try to add a negative number.

```java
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
```

## How it works

The class has one field, `value`, which stores the current total. The constructor sets it to 0, and `reset()` sets it back to 0.

`add(int number)` adds a number to the total. If the number is negative, it throws an `IllegalArgumentException` instead. `getValue()` returns the current total.

`sum(int a, int b)` returns the sum of two numbers, and it also throws an exception for negative numbers. Unlike `add`, it does not change the stored total.

The `main` method is only for testing. It adds 5, 10 and 20, prints the total (35), prints the result of `sum(5, 10)` (15), and then resets the calculator.
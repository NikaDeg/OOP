class SumCalculation extends Thread {
    private int[] numbers;
    private int start;
    private int end;
    private int sum;

    SumCalculation(int[] numbers, int start, int end) {
        this.numbers = numbers;
        this.start = start;
        this.end = end;
        this.sum = 0;
    }

    public void run() {
        for (int i = start; i < end; i++)
            sum += numbers[i];
    }

    public int getSum() { return sum; }
}
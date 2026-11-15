class EvenNumbers implements Runnable {
    private int from;
    private int till;

    public EvenNumbers(int from, int till) {
        this.from = from;
        this.till = till;
    }

    public void run() {
        int start = from;
        if (start % 2 != 0)
            start++;

        for (int i = start; i <= till; i += 2)
            System.out.println("Even thread: " + i);
    }
}

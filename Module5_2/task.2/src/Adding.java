public class Adding extends Thread{
    private ArrayListSynchronized list;
    private int amount;

    public Adding(ArrayListSynchronized list, int amount) {
        this.list = list;
        this.amount = amount;
    }

    public void run() {
        for (int i = 0; i < amount; i++) {
            list.add("Line " + i);
        }
    }
}

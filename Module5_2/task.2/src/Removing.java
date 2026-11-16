public class Removing extends Thread {

    private ArrayListSynchronized list;
    private int amount;

    public Removing(ArrayListSynchronized list, int count) {
        this.list = list;
        this.amount = count;
    }

    public void run() {
        for (int i = 0; i < amount; i++) {
            list.remove(0);
        }
    }
}

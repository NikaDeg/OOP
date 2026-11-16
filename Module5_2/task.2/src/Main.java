public class Main {
    public static void main(String[] args) {
        ArrayListSynchronized list = new ArrayListSynchronized();

        Adding add1 = new Adding(list, 1000);
        Adding add2 = new Adding(list, 1000);
        add1.start(); add2.start();
        try {
            add1.join(); add2.join();
        } catch (InterruptedException e) {
        }
        System.out.println("After adding: " + list.size());

        Removing remove1 = new Removing(list, 1000);
        Removing remove2 = new Removing(list, 1000);
        remove1.start(); remove2.start();
        try {
            remove1.join(); remove2.join();
        } catch (InterruptedException e) {
        }
        System.out.println("After removing: " + list.size());
    }
}
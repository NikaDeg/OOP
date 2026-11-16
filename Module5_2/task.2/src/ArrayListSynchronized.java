import java.util.ArrayList;

public class ArrayListSynchronized {
    private ArrayList<String> safeList = new ArrayList<String>();

    public synchronized void add(String element) {
        safeList.add(element);
    }

    public synchronized int size() {
        return safeList.size();
    }

    public synchronized String remove(int index) {
        return safeList.remove(index);
    }
}



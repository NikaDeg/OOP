package model;
import java.util.HashMap;

public class Dictionary {
    private HashMap<String, String> dictionary = new HashMap<String, String>();

    public void addWord(String word, String meaning) {
        dictionary.put(word, meaning);
    }

    public String search(String word) {
        return dictionary.get(word);
    }
}
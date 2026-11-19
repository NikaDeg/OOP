package controller;

import model.Dictionary;
import view.DictionaryView;


public class DictionaryController {
    private Dictionary dictionary = new Dictionary();
    private DictionaryView gui;

    public DictionaryController(DictionaryView gui) {
        this.gui = gui;
        dictionary.addWord("me", "a person");
        dictionary.addWord("hello", "hello world");
        dictionary.addWord("nice", "cool");
    }

    public void search() {
        String word = gui.getWord();

        if (word.isEmpty()) {
            gui.setMeaning("Empty, enter a word");
            return;
        }

        String meaning = dictionary.search(word);

        if (meaning == null) {
            gui.setMeaning("Word not found: " + word);
        } else {
            gui.setMeaning(meaning);
        }
}}
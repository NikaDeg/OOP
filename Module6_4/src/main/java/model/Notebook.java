package model;

import java.util.ArrayList;

public class Notebook {
    private ArrayList<Note> allNotes = new ArrayList<>();

    public void addNote(Note note) {
        allNotes.add(note);
    }

    public ArrayList<Note> getAllNotes() {
        return allNotes;
    }
}
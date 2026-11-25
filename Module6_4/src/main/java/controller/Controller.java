package controller;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import model.Note;
import model.Notebook;

public class Controller {

    @FXML
    private TextField titleField;

    @FXML
    private TextArea noteArea;

    @FXML
    private ListView<String> notesListView;

    private Notebook notebook = new Notebook();

    @FXML
    private void addNote() {
        Note note = new Note(titleField.getText(), noteArea.getText());

        notebook.addNote(note);

        notesListView.getItems().clear();
        for (Note n : notebook.getAllNotes()) {
            notesListView.getItems().add(n.getTitle() + ": " + n.getText());
        }

        titleField.clear();
        noteArea.clear();
    }
}
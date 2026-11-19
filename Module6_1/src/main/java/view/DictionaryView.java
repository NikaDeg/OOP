package view;

import controller.DictionaryController;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.event.EventHandler;
import javafx.scene.layout.FlowPane;
import javafx.geometry.Insets;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class DictionaryView extends Application {

    private TextField wordField = new TextField();
    private TextArea meaningField = new TextArea();
    private DictionaryController controller;

    public void start(Stage stage) {
        Label wordLabel = new Label("Word:");
        Button searchButton = new Button("Search");
        stage.setTitle("Dictionary");
        FlowPane pane = new FlowPane();

        Insets insets = new Insets(10, 10, 10, 10);
        FlowPane.setMargin(wordLabel, insets);
        FlowPane.setMargin(wordField, insets);
        FlowPane.setMargin(searchButton, insets);
        FlowPane.setMargin(meaningField, insets);

        pane.getChildren().add(wordLabel);
        pane.getChildren().add(wordField);
        pane.getChildren().add(searchButton);
        pane.getChildren().add(meaningField);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();

        searchButton.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent event) {
                controller.search();
            }
        });
        stage.show();
    }
    public void init() {
        controller = new DictionaryController(this);
    }
    public String getWord() {
        return wordField.getText();
    }
    public void setMeaning(String meaning) {
        meaningField.setText(meaning);
    }
}
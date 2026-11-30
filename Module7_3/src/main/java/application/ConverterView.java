package application;

import controller.ConverterController;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import entity.ConverterModel;


public class ConverterView extends Application{
    private ComboBox<ConverterModel> fromBox = new ComboBox<>();
    private ComboBox<ConverterModel> toBox = new ComboBox<>();
    private TextField inputField = new TextField();
    private TextField resultField = new TextField();
    private Button convertButton = new Button("Convert");
    private Button addButton = new Button("Add currency");
    private ConverterController controller;


    private TextField newAbbreviation = new TextField();
    private TextField newName = new TextField();
    private TextField newRate= new TextField();
    private Button saveButton = new Button("Save");

    public void init() {
        controller = new ConverterController(this);
    }

    public void start(Stage stage) {
        Label instructions = new Label("""
                1. Choose currency you want to convert from.
                2. Choose currency you want to convert to.
                3. Enter an amount.
                4. Click Convert button to see the result.""");

        Label from = new Label("From:");
        VBox fromColumn = new VBox( from, fromBox);

        Label to = new Label("To:");
        VBox toColumn = new VBox( to, toBox);

        HBox currencyRow = new HBox(fromColumn, toColumn);

        Label currencyFrom = new Label("Enter a number:");
        Label currencyTo = new Label("Converted:");
        resultField.setEditable(false);

        VBox layout = new VBox(10);
        layout.getChildren().addAll(instructions,currencyRow, currencyFrom, inputField, currencyTo, resultField, convertButton, addButton);

        Scene scene = new Scene(layout, 450, 450);
        scene.getStylesheets().add("style.css");
        stage.setScene(scene);
        stage.setTitle("Currency Converter");
        stage.show();

    }

    public Stage createAddStage() {
        newAbbreviation.clear();
        newName.clear();
        newRate.clear();

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));
        layout.getChildren().addAll(
                new Label("Abbreviation:"), newAbbreviation,
                new Label("Name:"), newName,
                new Label("Conversion rate to USD:"), newRate,
                saveButton);

        Scene scene = new Scene(layout, 300, 280);
        scene.getStylesheets().add("style.css");

        Stage newStage = new Stage();
        newStage.setScene(scene);
        newStage.setTitle("Add currency");
        return newStage;
    }

//    @Override
//    public void stop() {
//        MariaDbJpaConnection.terminate();
//    }

    public ComboBox<ConverterModel> getFromBox() { return fromBox; }
    public ComboBox<ConverterModel> getToBox() { return toBox; }
    public TextField getInputField() { return inputField; }
    public Button getConvertButton() { return convertButton; }
    public Button getAddButton() { return addButton; }

    public TextField getNewAbbreviation() { return newAbbreviation; }
    public TextField getNewName() { return newName; }
    public TextField getNewRate() { return newRate; }
    public Button getSaveButton() { return saveButton; }

    public void setResult(String text) { resultField.setText(text); }
}

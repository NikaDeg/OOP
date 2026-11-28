package application;

import controller.ConverterController;
import datasource.MariaDbConnection;
import javafx.application.Application;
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
    private ConverterController controller;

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
        layout.getChildren().addAll(instructions,currencyRow, currencyFrom, inputField, currencyTo, resultField, convertButton);

        Scene scene = new Scene(layout, 450, 400);
        scene.getStylesheets().add("style.css");
        stage.setScene(scene);
        stage.setTitle("Currency Converter");
        stage.show();

    }
    @Override
    public void stop() {
        MariaDbConnection.terminate();
    }

    public ComboBox<ConverterModel> getFromBox() { return fromBox; }
    public ComboBox<ConverterModel> getToBox() { return toBox; }
    public TextField getInputField() { return inputField; }
    public Button getConvertButton() { return convertButton; }

    public void setResult(String text) { resultField.setText(text); }

}

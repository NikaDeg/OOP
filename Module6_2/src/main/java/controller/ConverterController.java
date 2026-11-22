package controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import view.ConverterView;
import model.ConverterModel;

import java.util.ArrayList;

public class ConverterController {
    private ConverterView gui;
    private ArrayList<ConverterModel> currencies = new ArrayList<>();

    public ConverterController(ConverterView gui) {
        this.gui = gui;
        currencies.add(new ConverterModel("USD", "US Dollar", 1.0));
        currencies.add(new ConverterModel("EUR", "Euro", 1.1));
        currencies.add(new ConverterModel("PLN", "Polish Zloty", 0.25));
        currencies.add(new ConverterModel("CZK", "Czech Koruna", 0.045));
        currencies.add(new ConverterModel("SEK", "Swedish Krona", 0.10));

        gui.getFromBox().getItems().addAll(currencies);
        gui.getToBox().getItems().addAll(currencies);

        gui.getConvertButton().setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent event) {
                convert();
            }
        });
    }


    public void convert() {
        ConverterModel from = gui.getFromBox().getValue();
        ConverterModel to = gui.getToBox().getValue();
        String text = gui.getInputField().getText();

        if (from == null || to == null) {
            gui.setResult("Select both currencies");
            return;
        }
        if (text.isEmpty()) {
            gui.setResult("Empty field, enter a number");
            return;
        }

        try {
            double amount = Double.parseDouble(text);

            double inUSD = amount * from.getConversionRateToUSD();
            double result = inUSD / to.getConversionRateToUSD();

            String resultText = String.format("%.2f", result);
            String abbreviation = to.getAbbreviation();
            gui.setResult(resultText + " " + abbreviation);

        } catch (NumberFormatException e) {
            gui.setResult("Enter a number");
        }
    }
}

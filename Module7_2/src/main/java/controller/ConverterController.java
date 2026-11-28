package controller;

import dao.CurrencyDao;
import entity.ConverterModel;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import application.ConverterView;

import java.util.List;

public class ConverterController {
    private ConverterView gui;
    private CurrencyDao currencyDao = new CurrencyDao();

    public ConverterController(ConverterView gui) {
        this.gui = gui;

        List<ConverterModel> currencies = currencyDao.getAllCurrencies();
        if (currencies.isEmpty()) {
            gui.setResult("Error in loading DB");
        }
        else {
            gui.getFromBox().getItems().addAll(currencies);
            gui.getToBox().getItems().addAll(currencies);
        }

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

            double fromRate = currencyDao.getExchangeRate(from.getAbbreviation());
            double toRate = currencyDao.getExchangeRate(to.getAbbreviation());

            if (fromRate == 0 || toRate == 0) {
                gui.setResult("cannot fetch exchange rate");
                return;
            }

            double inUSD = amount * fromRate;
            double result = inUSD / toRate;

            String resultText = String.format("%.2f", result);
            gui.setResult(resultText + " " + to.getAbbreviation());

        } catch (NumberFormatException e) {
            gui.setResult("Enter a number");
        }
    }
}
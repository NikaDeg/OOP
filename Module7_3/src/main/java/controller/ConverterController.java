package controller;

import dao.CurrencyDao;
import entity.ConverterModel;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import application.ConverterView;
import javafx.stage.Stage;
import java.util.List;

public class ConverterController {
    private ConverterView gui;
    private CurrencyDao currencyDao = new CurrencyDao();

    public ConverterController(ConverterView gui) {
        this.gui = gui;
        try {

            List<ConverterModel> currencies = currencyDao.findAll();
            if (currencies.isEmpty()) {
                gui.setResult("Error in loading DB");
            } else {
                gui.getFromBox().getItems().addAll(currencies);
                gui.getToBox().getItems().addAll(currencies);
            }
        } catch (Exception e) {
            gui.setResult("Error in loading DB");
            e.printStackTrace();
        }

        gui.getConvertButton().setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent event) {
                convert();
            }
        });
        gui.getAddButton().setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent event) {
                openAddCurrencyWindow();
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

            ConverterModel fromCurrency = currencyDao.find(from.getAbbreviation());
            ConverterModel toCurrency = currencyDao.find(to.getAbbreviation());

            if (fromCurrency == null || toCurrency == null) {
                gui.setResult("cannot fetch exchange rate");
                return;
            }

            double fromRate = fromCurrency.getConversionRateToUSD();
            double toRate = toCurrency.getConversionRateToUSD();

            double inUSD = amount * fromRate;
            double result = inUSD / toRate;

            String resultText = String.format("%.2f", result);
            gui.setResult(resultText + " " + to.getAbbreviation());

        } catch (NumberFormatException e) {
            gui.setResult("Enter a number");
        } catch (Exception e) {
            gui.setResult("cannot fetch exchange rate");
            e.printStackTrace();
        }

    }
    private void openAddCurrencyWindow() {
        Stage newStage = gui.createAddStage();

        gui.getSaveButton().setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent event) {
                saveCurrency(newStage);
            }
        });

        newStage.showAndWait();
    }

    private void saveCurrency(Stage newStage) {
        String abbreviation = gui.getNewAbbreviation().getText().toUpperCase();
        String name = gui.getNewName().getText();
        String rateText = gui.getNewRate().getText();

        if (abbreviation.length() != 3 || name.isEmpty()) {
            gui.setResult("check abbreviation and name");
            newStage.close();
            return;
        }

        try {
            double rate = Double.parseDouble(rateText);
            if (rate <= 0) {
                gui.setResult("rate must be greater than 0");
                newStage.close();
                return;
            }

            currencyDao.persist(new ConverterModel(abbreviation, name, rate));
            gui.setResult("Currency " + abbreviation + " added");
            newStage.close();

        } catch (NumberFormatException e) {
            gui.setResult("rate must be a number");
            newStage.close();
        } catch (Exception e) {
            gui.setResult("cannot save currency");
            newStage.close();
            e.printStackTrace();
        }
    }
}
package entity;

import jakarta.persistence.*;

@Entity
@Table(name = "currency")

public class ConverterModel {
    @Id
    private String abbreviation;
    private String name;
    private double conversionRateToUSD;

    public ConverterModel(String abbreviation, String name, double conversionRateToUSD) {
        this.abbreviation = abbreviation;
        this.name = name;
        this.conversionRateToUSD = conversionRateToUSD;
    }

    public ConverterModel() {
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public String getName() {
        return name;
    }

    public double getConversionRateToUSD() {
        return conversionRateToUSD;
    }

    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setConversionRateToUSD(double conversionRateToUSD) {
        this.conversionRateToUSD = conversionRateToUSD;
    }

    @Override
    public String toString() {
        return name + ", " + abbreviation;
    }
}

package entity;

public class ConverterModel {
    private String abbreviation;
    private String name;
    private double conversionRateToUSD;

    public ConverterModel(String abbreviation,String name, double conversionRateToUSD){
        this.abbreviation = abbreviation;
        this.name = name;
        this.conversionRateToUSD = conversionRateToUSD;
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

    @Override
    public String toString() {
        return name + ", " + abbreviation;
    }
}

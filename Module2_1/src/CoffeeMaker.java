public class CoffeeMaker {
    private String coffeeType;
    private int coffeeAmount;
    private boolean coffeeMakerOnOff;

    public CoffeeMaker(){
        this.coffeeType = " ";
        this.coffeeAmount = 0;
        this.coffeeMakerOnOff = false;
    }

    public String coffeeTypeSelector(String coffeeType){
        if (coffeeMakerOnOff && coffeeType.equals("normal") || coffeeType.equals("espresso")) {
            this.coffeeType = coffeeType;
        }
        return this.coffeeType;
    }

    public int coffeeAmountSelector(int coffeeAmount){
        if (coffeeMakerOnOff && coffeeAmount >= 10 && coffeeAmount <= 80){
            this.coffeeAmount = coffeeAmount;
        }
        return this.coffeeAmount;
    }
    public void pressOnOff(){
        coffeeMakerOnOff = !coffeeMakerOnOff;
    }

    public boolean isOn() {
        return coffeeMakerOnOff;
    }


}

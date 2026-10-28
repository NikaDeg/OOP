public class CoffeeMakerDriver {
    public static void main(String[] args) {
        CoffeeMaker coffeeMaker = new CoffeeMaker();

        coffeeMaker.pressOnOff();
        if (coffeeMaker.isOn()) {
            System.out.println("Coffee maker is on");
        }
        String type = coffeeMaker.coffeeTypeSelector("espresso");
        System.out.println("Coffee type is: " + type);

        int amount = coffeeMaker.coffeeAmountSelector(50);
        System.out.println("Coffee amount is: " + amount + " ml");

        coffeeMaker.pressOnOff();

        if (!coffeeMaker.isOn()) {
            System.out.println("Coffee maker is off");
        }    }
}

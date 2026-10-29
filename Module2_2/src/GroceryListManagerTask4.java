import java.util.HashMap;
import java.util.Map;

public class GroceryListManagerTask4 {
    private Map<String, Double> groceryList = new HashMap<>();
    private Map<String, String> categorisedGroceryList = new HashMap<>();
    private Map<String, Integer> quantitisedGroceryList = new HashMap<>();

    public void addItem(String item, double cost, String category, int quantity) {
        groceryList.put(item, cost);
        categorisedGroceryList.put(item, category);
        quantitisedGroceryList.put(item, quantity);
    }

    public void updateQuantity(String item, int newQuantity) {
        if (newQuantity >= 0) {
            quantitisedGroceryList.replace(item, newQuantity);
        } else {
            System.out.println("Quantity can not be a negative value. ");
        }

    }

    public void displayAvailableItems() {
        System.out.println("Items that have a positive quantity.");
        for (Map.Entry<String, Integer> entry : quantitisedGroceryList.entrySet()) {
            if (entry.getValue() > 0) {
                String item = entry.getKey();
                int quantity = entry.getValue();
                System.out.println("Item: " + item + ", quantity: " + quantity);
            }
        }
    }

    public double calculateTotalCost(){
        double totalCost = 0;
        for (Map.Entry<String, Double> entry: groceryList.entrySet()){
            double singleCost = entry.getValue();
            String item = entry.getKey();
            int quantity = quantitisedGroceryList.get(item);

            totalCost += singleCost*quantity;
        }
        return  totalCost;
    }

    public void displayByCategory(String category) {

        for (Map.Entry<String, String> entry : categorisedGroceryList.entrySet()) {
            if (entry.getValue().equalsIgnoreCase(category)) {
                String item = entry.getKey();
                double cost = groceryList.get(item);
                System.out.println("Category: " + category + " item: " + item + " cost(s): " + cost);
            }
        }
    }

    public static void main(String[] args) {
        GroceryListManagerTask4 groceryList = new GroceryListManagerTask4();
        groceryList.addItem("Apples", 35.0, "fruits", 2);
        groceryList.addItem("Carrots", 44.0, "veggies", 3);
        groceryList.addItem("Avocado", 50, "veggies", 1);
        groceryList.addItem("Oranges", 30, "fruits", 4);
        groceryList.addItem("Tomatoes", 25, "veggies", 5);

        groceryList.displayAvailableItems();

        groceryList.displayByCategory("veggies");
        groceryList.displayByCategory("fruits");


        double totalCost = groceryList.calculateTotalCost();
        System.out.println("Total cost( with the quantities): " + totalCost);


        groceryList.updateQuantity("Avocado", 0);
        System.out.println("After updated quantity for avocado");
        groceryList.displayAvailableItems();

        totalCost = groceryList.calculateTotalCost();
        System.out.println("Total cost( with the quantities): " + totalCost);



    }
}


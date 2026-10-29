import java.util.HashMap;
import java.util.Map;
public class GroceryListManagerTask3 {
    private Map<String, Double> groceryList = new HashMap<>();
    private Map<String, String> categorisedGroceryList = new HashMap<>();

    public void addItem(String item, double cost, String category) {
        groceryList.put(item, cost);
        categorisedGroceryList.put(item, category);

    }

    public void displayByCategory(String category){

        for (Map.Entry<String, String> entry : categorisedGroceryList.entrySet()){
            if (entry.getValue().equalsIgnoreCase(category)){
                String item = entry.getKey();
                double cost = groceryList.get(item);
                System.out.println("Category: " +category+ " item: " + item + " cost(s): "+cost);
            }

        }
     }

     public static void main(String[] args) {
         GroceryListManagerTask3 groceryList = new GroceryListManagerTask3();
         groceryList.addItem("Apples", 35.0, "fruits");
         groceryList.addItem("Carrots", 44.0, "veggies");
         groceryList.addItem("Avocado", 50, "veggies");

         groceryList.displayByCategory("fruits");
     }
}

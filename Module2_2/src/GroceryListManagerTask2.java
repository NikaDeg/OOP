import java.util.HashMap;
import java.util.Map;

public class GroceryListManagerTask2 {

    private Map<String, Double> groceryList = new HashMap<>();

    public void addItem(String item, double cost) {
        groceryList.put(item, cost);
    }

    public double calculateTotalCost(){
        double totalCost = 0;
        for (Map.Entry<String, Double> entry: groceryList.entrySet()){
            double singleCost = entry.getValue();
            totalCost += singleCost;
        }
        return  totalCost;
    }

    public static void main(String[] args) {
        GroceryListManagerTask2 groceryList = new GroceryListManagerTask2();

        groceryList.addItem("Apples", 35.0);
        groceryList.addItem("Carrots", 44.0);
        groceryList.addItem("Avocado", 50);

        System.out.print("Total cost: ");
        System.out.println(groceryList.calculateTotalCost());
    }


}

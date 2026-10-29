import java.util.ArrayList;

public class GroceryListManager {
    private ArrayList<String> groceryList = new ArrayList<>();

    public void addItem(String item){
        groceryList.add(item);
    }

    public void removeItem(String item){
        groceryList.remove(item);
    }
    public void displayList(){
        for (String item : groceryList){
            System.out.println(item);
        }
    }

    public boolean checkItem(String item){
        if (groceryList.contains(item)){
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args){
        GroceryListManager groceryList = new GroceryListManager();

        groceryList.addItem("Apples");
        groceryList.addItem("Carrots");
        groceryList.addItem("Avocado");

        System.out.println("All items:");
        groceryList.displayList();

        System.out.print("Is avocado in the grocery list? ");
        System.out.println(groceryList.checkItem("Avocado"));

        System.out.println("Removing carrots from the list .. ");
        groceryList.removeItem("Carrots");

        System.out.println("Updated list: ");
        groceryList.displayList();

    }
}


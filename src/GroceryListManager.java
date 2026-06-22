import java.util.ArrayList;
import java.util.HashMap;

public class GroceryListManager {
    private ArrayList<String> groceryList = new ArrayList<>();
    private HashMap<String, Double> itemCosts = new HashMap<>();
    private HashMap<String, String> itemCategories = new HashMap<>();
    private HashMap<String, Integer> itemQuantities = new HashMap<>();

    public void addItem(String item) {
        groceryList.add(item);
    }

    public void removeItem(String item) {
        groceryList.remove(item);
        itemCosts.remove(item);
        itemCategories.remove(item);
        itemQuantities.remove(item);
    }

    public void displayList() {
        System.out.println("Grocery List:");

        for (int i = 0; i < groceryList.size(); i++) {
            System.out.println((i + 1) + ". " + groceryList.get(i));
        }
    }

    public boolean checkItem(String item) {
        return groceryList.contains(item);
    }

    public void addItem(String item, double cost) {
        groceryList.add(item);
        itemCosts.put(item, cost);
    }

    public double calculateTotalCost() {
        double totalCost = 0;

        for (String item : groceryList) {
            double cost = itemCosts.get(item);
            int quantity = itemQuantities.get(item);
            totalCost = totalCost + cost * quantity;
        }

        return totalCost;
    }

    public void addItem(String item, double cost, String category) {
        groceryList.add(item);
        itemCosts.put(item, cost);
        itemCategories.put(item, category);
    }

    public void displayByCategory(String category) {
        System.out.println("Items in category " + category + ":");

        for (String item : groceryList) {
            if (itemCategories.get(item).equals(category)) {
                System.out.println(item);
            }
        }
    }

    public void addItem(String item, double cost, String category, int quantity) {
        groceryList.add(item);
        itemCosts.put(item, cost);
        itemCategories.put(item, category);
        itemQuantities.put(item, quantity);
    }

    public void updateQuantity(String item, int newQuantity) {
        itemQuantities.put(item, newQuantity);
    }

    public void displayAvailableItems() {
        System.out.println("Available items:");

        for (String item : groceryList) {
            int quantity = itemQuantities.get(item);

            if (quantity > 0) {
                System.out.println(item + ": " + quantity);
            }
        }
    }

    public static void main(String[] args) {
        GroceryListManager manager = new GroceryListManager();

        manager.addItem("Apples", 2.50, "Fruits", 3);
        manager.addItem("Milk", 1.20, "Dairy", 2);
        manager.addItem("Bread", 1.80, "Bakery", 1);

        manager.displayList();

        System.out.println();

        System.out.println("Is \"Milk\" in the grocery list? " + manager.checkItem("Milk"));

        System.out.println();

        System.out.println("Removing \"Milk\" from the list...");
        manager.removeItem("Milk");

        System.out.println();

        System.out.println("Updated Grocery List:");
        manager.displayList();

        System.out.println();

        System.out.println("Total cost: " + manager.calculateTotalCost());

        System.out.println();

        manager.displayByCategory("Fruits");

        System.out.println();

        manager.updateQuantity("Apples", 5);
        manager.displayAvailableItems();
    }
}
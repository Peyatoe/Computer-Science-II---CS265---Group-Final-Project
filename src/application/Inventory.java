package application;
import java.util.LinkedList;

public class Inventory {

    // The item list. private = outsiders cannot change it directly.
    // Uses the LinkedList ADT. <> is the diamond operator.
    private LinkedList<Item> inventory;

    // Constructor: creates an empty inventory.
    public Inventory() {
        inventory = new LinkedList<>();
    }

    // addItem: adds a new item after two checks.
    public Item addItem(Item item) {
        // Check 1: the item cannot be null.
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        // Check 2: the item number cannot already exist.
        if (findItem(item.getItemNumber()) != null) {
            throw new IllegalArgumentException("Item number already exists: " + item.getItemNumber());
        }
        // Both checks passed: add the item to the stock.
        inventory.add(item);
        return item;
    }

    // findItem: looks at each item one by one.
    // Returns the matching item, or null if not found.
    public Item findItem(int itemNumber) {
        for (Item it : inventory) {
            if (it.getItemNumber() == itemNumber) {
                return it;
            }
        }
        return null;
    }

    // removeItem: uses findItem first. Removes the item only if it exists.
    // Returns true if removed, false if not found.
    public boolean removeItem(int itemNumber) {
        Item found = findItem(itemNumber);
        if (found == null) {
            return false;
        }
        inventory.remove(found);
        return true;
    }

    // getItemCount: counts the kinds of items (e.g. 3 kinds -> 3).
    public int getItemCount() {
        return inventory.size();
    }

    // getTotalItemsCount: adds up the stock of every item
    // (e.g. 3 kinds x 10 each -> 30).
    public int getTotalItemsCount() {
        int total = 0;
        for (Item it : inventory) {
            total += it.getStock();
        }
        return total;
    }

    // displayInventory: prints every item, or says the inventory is empty.
    public void displayInventory() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        for (Item it : inventory) {
            System.out.println(it);
        }
    }
}

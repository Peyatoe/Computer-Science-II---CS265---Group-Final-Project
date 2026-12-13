package application;
import java.util.LinkedList;

// Group members: Amanda Hou, [add other names here]

import java.util.LinkedList;

/**
 * Inventory (Stock management)
 * Business problem: staff need to add, find, remove, and count products.
 * Two products must not share the same item number.
 * Concepts used: Encapsulation, LinkedList ADT, Exception handling
 */
public class Inventory {

    // The item list. private = outsiders cannot change it directly.
    // Uses the LinkedList ADT. <> is the diamond operator.
    private LinkedList<Item> inventory;

    // Constructor: creates an empty inventory.
    public Inventory() {
        inventory = new LinkedList<>();
    }

    // addItem: adds a new item after two checks.
    public void addItem(Item item) {
        // Check 1: the item cannot be null.
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        // Check 2: the item number cannot already exist.
        if (findItem(item.getItemNum()) != null) {
            throw new IllegalArgumentException("Item number already exists: " + item.getItemNum());
        }
        // Both checks passed: add the item to the stock.
        inventory.add(item);
    }

    // findItem: looks at each item one by one.
    // Returns the matching item, or null if not found.
    public Item findItem(int itemNumber) {
        for (Item it : inventory) {
            if (it.getItemNum() == itemNumber) {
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

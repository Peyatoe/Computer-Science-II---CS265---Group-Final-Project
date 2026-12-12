package application;
import java.util.LinkedList;

public class Inventory {

    private LinkedList<Item> inventory;

    public Inventory() {
        inventory = new LinkedList<>();
    }

    public String addItem(Item item) {
        if (item == null) {
            return "Item cannot be null.";
        }
        if (findItem(item.getItemNumber()) != null) {
            return "Item number already exists: " + item.getItemNumber();
        }
        inventory.add(item);
        return "Added " + item;
    }

    public Item findItem(Integer itemNumber) {
        if (itemNumber == null) {
            return null;
        }

        for (Item it : inventory) {
            if (it.getItemNumber() == itemNumber) {
                return it;
            }
        }
        return null;
    }

    public boolean removeItem(Integer itemNumber) {
        Item found = findItem(itemNumber);
        if (found == null) {
            return false;
        }
        inventory.remove(found);
        return true;
    }

    public int getItemCount() {
        return inventory.size();
    }

    public int getTotalItemsCount() {
        int total = 0;
        for (Item it : inventory) {
            total += it.getStock();
        }
        return total;
    }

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

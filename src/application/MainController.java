package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {
    @FXML
    private Button bookButton;
    @FXML
    private Button electronicButton;
    @FXML
    private Button restockButton;
    @FXML
    private Button proccessButton;
    @FXML
    private Button popButton;

    @FXML
    private TextField nameField;
    @FXML
    private TextField creatorField;
    @FXML
    private TextField idField;
    @FXML
    private TextField stockField;
    @FXML
    private TextField maxField;

    @FXML
    private Label resultLabel;


    private final Inventory inventory = new Inventory();
    private final QueueClass<Item> queue = new QueueClass<>();

    record Info(String name, String creator, Integer id, Integer stock, Integer max) {} //Allows for a list of 2 strings and 3 ints
    public Info getFieldInfo() {
        String name = nameField.getText();
        String creator = creatorField.getText();
        Integer id = Main.strToInt(idField.getText());
        Integer stock = Main.strToInt(stockField.getText());
        Integer max = Main.strToInt(maxField.getText());

        return new Info(name, creator, id, stock, max);
    }

    public void onBookButton(ActionEvent e) {
        //Add book to inventory
        Info info = getFieldInfo();
        resultLabel.setText("Added " +
        inventory.addItem(new Book(info.creator, info.name, info.id, info.stock, info.max)));
    }

    public void onElectronicButton(ActionEvent e) {
        //Add electronic to inventory
        Info info = getFieldInfo();
        resultLabel.setText("Added " + 
        inventory.addItem(new Electronic(info.name, info.creator, info.id, info.stock, info.max)));
    }

    public void onRestockButton(ActionEvent e) {
        //Add a restock request to the stack
        Integer id = getFieldInfo().id;
        Item item = inventory.findItem(id);
        queue.
        item.restock();
        if (inventory.removeItem(id) && queue.enqueue(item)) {
            resultLabel.setText("Restocked and added to queue " + item);
        } else {
            resultLabel.setText("Couldn't find ID#: " + id);
        }
    }

    public void onProccessButton(ActionEvent e) {
        //Proccess the queue
        resultLabel.setText(queue.processQueue());
    }

    public void onPopButton(ActionEvent e) {
        //Pop from inventory
        Integer id = getFieldInfo().id;
        Item  item = inventory.findItem(id);
        if (inventory.removeItem(id) && queue.enqueue(item)){
            resultLabel.setText("Added to queue and removed " + item);
        } else {
            resultLabel.setText("Couldn't find ID#: " + id);
        }
    }
}
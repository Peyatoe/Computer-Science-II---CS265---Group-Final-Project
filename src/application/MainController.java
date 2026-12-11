package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Bounds;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class MainController {
    @FXML
    private GridPane inventoryGrid;

    private int i = 0;

    public void addItem(ActionEvent e) {
        //Add item to inventory
        int col = i % 5; // x
        int row = i / 5; // y

        Button button = new Button();
        button.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        inventoryGrid.add(button, col, row);

        i++;
    }
}
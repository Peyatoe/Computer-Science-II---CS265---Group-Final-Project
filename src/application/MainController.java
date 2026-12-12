package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Bounds;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

public class MainController {
    @FXML
    private Label resultLabel;

    @FXML
    private Button bookButton;
    @FXML
    private Button electronicButton;
    @FXML
    private Button restockButton;
    @FXML
    private Button proccessButton;

    public void onBookButton(ActionEvent e) {
        //Add book to inventory
        resultLabel.setText("Book added");
    }

    public void onElectronicButton(ActionEvent e) {
        //Add electronic to inventory
        resultLabel.setText("Electronic added");
    }

    public void onRestockButton(ActionEvent e) {
        //Add a restock request to the stack
        resultLabel.setText("Restocked");
    }

    public void onProccessButton(ActionEvent e) {
        //Proccess the queue
        resultLabel.setText("Proccessed");
    }
}
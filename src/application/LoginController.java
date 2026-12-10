package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML
    private TextField usernameField;
    @FXML
    private TextField passwordField;

    public void attemptLogin(ActionEvent e) {
        if (usernameField.getCharacters().toString().equals("Admin") && passwordField.getCharacters().toString().equals("1234")) {
            System.out.println("SUCCESS!!! You logged in!");
            Main.goToMainPage();
        } else {
            System.out.println("You don't belong here... do you?");
        }
    }
}

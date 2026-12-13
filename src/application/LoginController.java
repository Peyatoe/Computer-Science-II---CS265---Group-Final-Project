package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML
    private TextField usernameField;
    @FXML
    private TextField passwordField;
    @FXML
    private Label statusLabel;

    private Runnable goToMainPage;
    private final LoginManager manager = new LoginManager();
    private int triesLeft = 4;
    private boolean locked = false;

    public void setGoToMainPage(Runnable goToMainPage) {
        this.goToMainPage = goToMainPage;
    }

    public void attemptLogin(ActionEvent e) {
        if (locked) {
            statusLabel.setText("Locked. Please contact the administrator.");
            return;
        }   

        
        String input = passwordField.getText();

        if (input.isEmpty()) {
            statusLabel.setText("Input cannot be empty.");
            return;
        }

        if (usernameField.getCharacters().toString().equals("Admin") && manager.checkPassword(input)) {
            if (goToMainPage != null) {
                goToMainPage.run();
            }
            return;
        }

        triesLeft--;
        passwordField.clear();

        if (triesLeft > 0) {
            statusLabel.setText("Wrong username or password. You have " + triesLeft + (triesLeft == 1 ? " try" : " tries") + " left.");
        } else {
            locked = true;
            statusLabel.setText("Locked. Please contact the administrator.");
        }
    }
}

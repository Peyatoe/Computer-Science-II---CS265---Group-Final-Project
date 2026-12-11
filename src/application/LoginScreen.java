import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginScreen extends Application {

    private final LoginManager manager = new LoginManager();
    private int triesLeft = 4;
    private boolean locked = false;
    private Stage stage;

    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;

        Label title = new Label("Inventory System Login");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");
        Button loginButton = new Button("Login");
        Label message = new Label();

        loginButton.setOnAction(e -> {

            if (locked) {
                message.setText("Locked. Please contact the administrator.");
                return;
            }

            String input = passwordField.getText();

            if (input.isEmpty()) {
                message.setText("Input cannot be empty.");
                return;
            }

            if (manager.checkPassword(input)) {
                openMainScreen();
                return;
            }

            triesLeft--;
            passwordField.clear();

            if (triesLeft > 0) {
                message.setText("Wrong password. You have " + triesLeft + (triesLeft == 1 ? " try" : " tries") + " left.");
            } else {
                locked = true;
                message.setText("Locked. Please contact the administrator.");
            }
        });

        VBox layout = new VBox(10, title, passwordField, loginButton, message);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));

        stage.setTitle("Login");
        stage.setScene(new Scene(layout, 350, 220));
        stage.show();
    }

    private void openMainScreen() {
        Label welcome = new Label("Welcome! Login successful.");
        VBox mainLayout = new VBox(welcome);
        mainLayout.setAlignment(Pos.CENTER);
        stage.setTitle("Inventory System");
        stage.setScene(new Scene(mainLayout, 400, 250));
    }

    public static void main(String[] args) {
        launch(args);
    }
}

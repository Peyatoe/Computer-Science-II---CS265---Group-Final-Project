package application;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Main extends Application{
    static Scene scene;
    static Parent loginPage;
    static Parent mainPage;

    @Override
    public void start(Stage stage) throws Exception{
        loginPage = FXMLLoader.load(getClass().getResource("/application/Login.fxml"));
        mainPage = FXMLLoader.load(getClass().getResource("/application/Main.fxml"));
        scene = new Scene(loginPage);

        stage.setTitle("Inventory Tracker");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) throws Exception {
        System.out.println("Group Project!!!");

        launch(args);
    }

    public static void goToMainPage() {
        scene.setRoot(mainPage);
    }
}
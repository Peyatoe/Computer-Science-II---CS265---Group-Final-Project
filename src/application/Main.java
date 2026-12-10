package application;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Main extends Application{
    public static final Double WINDOW_WIDTH = 1000d;
    public static final Double WINDOW_HEIGHT = 800d;
    static Scene scene;
    static Parent loginPage;
    static Parent mainPage;

    @Override
    public void start(Stage stage) throws Exception{
        loginPage = FXMLLoader.load(getClass().getResource("/application/Login.fxml"));
        mainPage = FXMLLoader.load(getClass().getResource("/application/Main.fxml"));
        scene = new Scene(loginPage, Color.rgb(50, 0, 0));

        stage.setTitle("Inventory Tracker");
        stage.setResizable(false);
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
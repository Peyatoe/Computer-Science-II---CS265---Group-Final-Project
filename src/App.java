import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application{
    @Override
    public void start(Stage stage) throws Exception{
        //Parent root = FXMLLoader.load(getClass().getResource("null"))
        Parent root = new Group();
        stage.setTitle("Hello World");
        stage.setScene(new Scene(root, 400, 300));
        stage.show();
    }
    public static void main(String[] args) throws Exception {
        System.out.println("Group Project!!!");

        launch(args);
    }
}
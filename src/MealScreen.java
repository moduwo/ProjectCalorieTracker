import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MealScreen {
    public void start(Stage stage) {
        stage.setTitle("Health");

        Label title = new Label("Input amount of calories per meal");

        Scene scene = new Scene(title, 600, 400);
        stage.setScene(scene);
        stage.show();

    }
}

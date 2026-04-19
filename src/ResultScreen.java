import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ResultScreen {
    public void start(Stage stage) {
        stage.setTitle("Health");

        Label title = new Label("Results");
        Scene scene = new Scene(title, 600, 400);
        stage.setScene(scene);
        stage.show();
    }

}

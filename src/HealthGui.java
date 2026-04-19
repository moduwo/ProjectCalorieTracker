import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HealthGui extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("Health");

        Label title = new Label("Welcome to the Calorie Tracker");

        Label calorieLabel = new Label("Enter Calorie Goal:");
        TextField calorieInput = new TextField();
        calorieInput.setPromptText("Enter Calorie goal");

        Label mealLabel = new Label("Meal count for today?:");
        TextField mealInput = new TextField();
        mealInput.setPromptText("Enter Meal Goal");

        HBox inputRow = new HBox(10);
        inputRow.getChildren().addAll(calorieLabel, calorieInput);
        HBox mealRow = new HBox(10);
        mealRow.getChildren().addAll(mealLabel, mealInput);

        VBox root = new VBox(20);
        root.getChildren().addAll(title, inputRow);

        Scene scene = new Scene(root, 500, 500);

        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
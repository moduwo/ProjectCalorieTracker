package edu.unomaha.health;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Pos;

public class LowCal {
    public void start(Stage stage) {
        stage.setTitle("Health");

        Label title = new Label("Low Calorie Food Recommendations");
        title.setMaxWidth(Double.MAX_VALUE);
        title.setAlignment(Pos.CENTER);
        // Label low calorie food recommendations in order
        Label spinach = new Label("Spinach: 7 calories");
        Label cucumber = new Label("Cucumber: 16 calories");
        Label broccoli = new Label("Broccoli: 55 calories");
        Label strawberries=  new Label("Strawberries: 60 calories");
        Label popcorn = new Label("Air-popped popcorn (3 cups): 90 calories");
        Label apples = new Label("Apples: 95 calories");
        Label yogurt = new Label("Greek Yogurt (3/4 cup): 100 calories");
        Label cod = new Label("Cod or White Fish: 110 calories");
        Label turkey = new Label("Turkey: 120 calories");
        Label chicken = new Label("Chicken breast: 140 calories");

        VBox root = new VBox(10);
        root.getChildren().addAll(title, spinach, cucumber,
                broccoli, strawberries, popcorn,
                apples, yogurt, turkey, cod, chicken);
        root.setAlignment(Pos.CENTER);

        // User can calculate again if button is clicked
        Button again = new Button("Calculate again");
        again.setOnAction(e -> {
            // Prompt HealthGui UI when button is clicked
            HealthGui gui = new HealthGui();
            gui.start(stage);
        });
        root.getChildren().add(again);
        again.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 600, 400);
        stage.setScene(scene);
        stage.show();
    }
}

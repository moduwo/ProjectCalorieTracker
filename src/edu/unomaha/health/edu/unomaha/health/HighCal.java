package edu.unomaha.health;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Pos;

public class HighCal {
    public void start(Stage stage) {
        stage.setTitle("Health");

        Label title = new Label("High Calorie Food Recommendations");
        title.setMaxWidth(Double.MAX_VALUE);
        title.setAlignment(Pos.CENTER);
        // Label high calorie food recommendations in order
        Label peanut = new  Label("Peanut Butter (2 tablespoons): 210 calories");
        Label donut = new Label("Donut: 250 calories");
        Label iceCream= new Label("Ice Cream: 300 calories");
        Label nuggets = new Label("Chicken Nuggets (6 pieces): 300 calories");
        Label mac = new Label("Mac and Cheese; 400 calories");
        Label pizza = new Label("Pizza Slice: 350 calories");
        Label fries = new Label("Fries: 500 calories");
        Label burger = new Label("Cheeseburger: 600 calories");
        Label sandwich =  new Label("Sandwich: 700 calories");
        Label pasta =  new Label("Pasta: 800 calories");

        VBox root = new VBox(10);
        root.getChildren().addAll(title, peanut, donut, iceCream,
                nuggets, mac, pizza, burger, fries, sandwich, pasta
        );
        root.setAlignment(Pos.CENTER);

        // User can calculate again if button is clicked
        Button again = new Button("Calculate again");
        again.setOnAction(e -> {
            // Prompt HealthGui UI when button is clicked
            HealthGui healthGui = new HealthGui();
            healthGui.start(stage);
        });
        root.getChildren().add(again);
        again.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 600, 400);
        stage.setScene(scene);
        stage.show();
    }
}
package edu.unomaha.health;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.control.Button;

public class ResultScreen {


    private final int calorieGoal;
    private final int totalCalories;

    public ResultScreen(int calorieGoal, int totalCalories) {
        this.calorieGoal =  calorieGoal;
        this.totalCalories = totalCalories;
    }

    public void start(Stage stage) {
        HealthLogic healthLogic = new HealthLogic();
        FileIO fileIO = new FileIO();
        stage.setTitle("Health");

        VBox root = new VBox(20);

        Label title = new Label("Results");
        title.setMaxWidth(Double.MAX_VALUE);
        title.setAlignment(Pos.CENTER);

        Label totalLabel = new Label("Total Calories: " + totalCalories);

        Label resultLabel;

        // Difference logic in Health Logic
        int diff = healthLogic.calorieDifference(calorieGoal, totalCalories);

        // If user is below the goal
        if (diff > 0) {
            resultLabel = new Label("You are " + (Math.abs(diff)) + " calories" +
                    " below your goal");
            // Button for suggested food recs screen
            Button rec =  new Button("Food recommendations");
            rec.setAlignment(Pos.CENTER);
            rec.setOnAction(e -> {
                HighCal gui = new HighCal();
                gui.start(stage);
            });
            root.getChildren().add(rec);
        }
        // If user is above the goal
        else if (diff < 0) {
            resultLabel = new Label("You are " + (Math.abs(diff)) + " calories" +
                    " above your goal");
            // Button for suggested food recs screen
            Button rec =  new Button("Food recommendations");
            rec.setAlignment(Pos.CENTER);
            rec.setOnAction(e -> {
                LowCal gui = new LowCal();
                gui.start(stage);
            });
            root.getChildren().add(rec);
        }
        // User meets the goal
        else {
            resultLabel = new Label("You meet your goal!!!!");
        }
        // Allow user to calculate again
        Button againButton = new Button("Calculate Again");

        againButton.setOnAction(e -> {
            HealthGui gui = new HealthGui();
            gui.start(stage);
        });

        // Final calorie information is written to a text file
        fileIO.Calories(calorieGoal, totalCalories, diff);

        root.getChildren().addAll(title, totalLabel, resultLabel, againButton);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 600, 400);
        stage.setScene(scene);
        stage.show();
    }

}

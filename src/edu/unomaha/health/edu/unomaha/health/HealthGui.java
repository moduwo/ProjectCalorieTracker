package edu.unomaha.health;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Pos;


public class HealthGui extends Application {
    @Override
    public void start(Stage stage) {

        HealthLogic healthLogic = new HealthLogic();
        stage.setTitle("Health");

        Label title = new Label("Welcome to the Calorie Tracker");

        Label calorieLabel = new Label("Enter Calorie Goal: ");
        TextField calorieInput = new TextField();
        calorieInput.setPromptText("Enter Calorie Goal");
        calorieInput.setMaxWidth(200);

        Label mealLabel = new Label("Enter Meal Count For Today: ");
        TextField mealInput = new TextField();
        mealInput.setPromptText("Enter Meal Count");
        mealInput.setMaxWidth(200);


        Label resultLabel = new Label();

        Button button = new Button("Next");
        button.setOnAction(event -> {
            Integer calorieGoal = healthLogic.ParseInt(calorieInput.getText());
            Integer mealCount = healthLogic.ParseInt(mealInput.getText());

            // If user has empty input
            if (calorieGoal == null || mealCount == null) {
                resultLabel.setText("Invalid Input");
                return;
            }
            // Calorie goal must be positive
            if (!healthLogic.isValidCalories(calorieGoal)) {
                resultLabel.setText("Calorie goal must be positive!");
                return;
            }
            // User enters too many number of meals
            if (!healthLogic.isValidMealCount(mealCount)) {
                resultLabel.setText("Meal count must be between 1 and 10!");
                return;
            }
            // Prompt meal screen to show
            MealScreen mealScreen = new MealScreen(mealCount, calorieGoal);
            mealScreen.start(stage);
                     });
        HBox inputRow = new HBox(10);
        inputRow.getChildren().addAll(calorieLabel, calorieInput);
        inputRow.setAlignment(Pos.CENTER);

        HBox mealRow = new HBox(10);
        mealRow.getChildren().addAll(mealLabel, mealInput);
        mealRow.setAlignment(Pos.CENTER);

        VBox root = new VBox(20);
        root.getChildren().addAll(title, inputRow, mealRow, button, resultLabel);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 600, 400);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
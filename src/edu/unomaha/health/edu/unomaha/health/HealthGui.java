package edu.unomaha.health;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class HealthGui extends Application {
    @Override
    public void start(Stage stage) {

        HealthLogic healthLogic = new HealthLogic();
        stage.setTitle("Health");

        Label title = new Label("Welcome to the Calorie Tracker");

        Label calorieLabel = new Label("Enter Calorie Goal:");
        TextField calorieInput = new TextField();
        calorieInput.setPromptText("Enter Calorie Goal");

        Label mealLabel = new Label("Enter Meal Count For Today");
        TextField mealInput = new TextField();
        mealInput.setPromptText("Enter Meal Count");


        Label resultLabel = new Label();

        Button button = new Button("Next");
        button.setOnAction(event -> {
            if (calorieInput.getText().isEmpty() || mealInput.getText().isEmpty()) {
                resultLabel.setText("Please enter Calorie Goal");
            } else {
                try {
                    int calorieGoal = healthLogic.parseInt(calorieInput.getText());
                    int mealCount = healthLogic.parseInt(mealInput.getText());

                    MealScreen mealScreen = new MealScreen(mealCount);
                    mealScreen.start(stage);
                } catch (NumberFormatException e) {
                    resultLabel.setText("Please enter a valid number");
                }
            }
        });
        HBox inputRow = new HBox(10);
        inputRow.getChildren().addAll(calorieLabel, calorieInput);

        HBox mealRow = new HBox(10);
        mealRow.getChildren().addAll(mealLabel, mealInput);

        VBox root = new VBox(20);
        root.getChildren().addAll(title, inputRow, mealRow, button, resultLabel);

        Scene scene = new Scene(root, 500, 500);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
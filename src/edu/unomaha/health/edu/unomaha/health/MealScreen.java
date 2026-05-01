package edu.unomaha.health;
import javafx.scene.control.Button;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Pos;

import java.util.ArrayList;
import java.util.List;

public class MealScreen {

    private final int mealCount;
    private final int calorieGoal;

    public MealScreen(int mealCount, int calorieGoal) {
        this.mealCount = mealCount;
        this.calorieGoal = calorieGoal;
    }
    public void start(Stage stage) {
        HealthLogic healthLogic = new HealthLogic();
        stage.setTitle("Health");

        Label title = new Label("Input amount of calories per meal");

        VBox root = new VBox(10);
        root.getChildren().add(title);
        root.setAlignment(Pos.CENTER);

        List<TextField> mealFields = new ArrayList<>();

        // Loop through the list to display amount of input boxes for meals
        for (int i = 0; i < mealCount; i++){
            TextField tf = new TextField();
            tf.setPromptText("Meal " + (i + 1) + " calories");
            tf.setMaxWidth(200);
            mealFields.add(tf);
            root.getChildren().add(tf);
        }


        Label resultLabel = new Label();

        // Calculate when button is clicked
        Button button = new Button("Calculate");
        button.setOnAction(event -> {

            List <Integer> meals = new ArrayList<>();
            for (TextField mealField : mealFields) {

                String text = mealField.getText();

                // input cannot be empty
                if (text.isEmpty()){
                    resultLabel.setText("Fields cannot be empty");
                    return;
                }
                Integer calories = healthLogic.ParseInt(mealField.getText());
                // if input is empty or invalid
                if (calories == null || !healthLogic.isValidCalories(calories)) {
                    resultLabel.setText("Invalid input for meal calories");
                    return;
                }
                // add calories to ths list
                meals.add(calories);
            }
            // Calculate total calories in health logic
            int totalCalories = healthLogic.calculateCalories(meals);

            // Prompt result screen
            ResultScreen resultScreen = new ResultScreen(calorieGoal, totalCalories);
            resultScreen.start(stage);

                });



        root.getChildren().addAll(button, resultLabel);


        Scene scene = new Scene(root, 600, 400);
        stage.setScene(scene);
        stage.show();

    }
}

package edu.unomaha.health;
import javafx.scene.control.Button;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class MealScreen {

    private int mealCount;

    public MealScreen(int mealCount) {
        this.mealCount = mealCount;
    }
    public void start(Stage stage) {
        stage.setTitle("Health");

        Label title = new Label("Input amount of calories per meal");

        VBox root = new VBox(10);
        root.getChildren().add(title);

        List<TextField> mealFields = new ArrayList<>();

        for (int i = 0; i < mealCount; i++){
            mealFields.add(new TextField());
            TextField tf = new TextField();
            tf.setPromptText("Meal " + i + " calories");
            root.getChildren().add(tf);
        }

        Button button = new Button("Next");
        button.setOnAction(event -> {
                    ResultScreen resultScreen = new ResultScreen();
                    resultScreen.start(stage);
                });
        root.getChildren().add(button);


        Scene scene = new Scene(root, 600, 400);
        stage.setScene(scene);
        stage.show();

    }
}

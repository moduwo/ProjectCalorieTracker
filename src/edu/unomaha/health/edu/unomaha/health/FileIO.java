package edu.unomaha.health;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileIO {
    public void Calories(int goal, int totalCalories, int diff) {
        // Writes calorie information to file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("Calories.txt", true))) {

            bw.write("Goal: " + goal);
            bw.write("|Total Calories: " + totalCalories);
            bw.write("|Difference: " + diff);
            bw.write("\n");
            bw.newLine();
        }  catch (IOException e) {
            e.printStackTrace();
        }
    }
}

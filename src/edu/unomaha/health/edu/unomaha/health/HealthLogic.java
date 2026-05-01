package edu.unomaha.health;
import java.util.List;

public class HealthLogic {
    // Amount of calories per meal
    public double caloriesEachMeal(int totalCalories, int meal) {
        return (double) totalCalories / meal;
    }

    // Calculate total calories
    public int calculateCalories(List<Integer> meals) {
        int total = 0;
        for (Integer meal : meals) {
            total += meal;
        }
        return total;
    }
    // Meal count must be greater than 0 but cannot exceed 10
    public boolean isValidMealCount(int mealCount) {
        return mealCount > 0 && mealCount <= 10;
    }
    // Calories cannot be negative
    public boolean isValidCalories(int calories) {
        return calories >= 0;
    }
    // Difference between sum of calories and goal
    public int calorieDifference(int totalCalories, int goal) {
        return totalCalories - goal;
    }
    public Integer ParseInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
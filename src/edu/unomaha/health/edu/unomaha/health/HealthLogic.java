package edu.unomaha.health;

public class HealthLogic {
    public int parseInt(String input) {
        return Integer.parseInt(input);
    }
    public int caloriesEachMeal(int totalCalories, int meal) {
        return totalCalories/meal;
    }
}

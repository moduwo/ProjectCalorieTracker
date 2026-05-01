import edu.unomaha.health.HealthLogic;
import java.util.List;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HealthLogicTest {
    HealthLogic healthLogic = new HealthLogic();
    @Test
    public void testHealth() {
        assertEquals(200, healthLogic.ParseInt("200"));
    }
    // Calories per meal is equal
    @Test
    public void testCalories() {
        assertEquals(100, healthLogic.caloriesEachMeal(400, 4));
    }
    // Calories are correct sum
    @Test
    public void testTotalCalories() {
        List<Integer> meals = List.of(200, 300);
        assertEquals(500, healthLogic.calculateCalories(meals));

    }
    //Calories are valid and not negative
    @Test
    public void testValidCalories() {
        assertTrue(healthLogic.isValidCalories(200));
    }
    @Test
    public void testInvalidCalories() {
        assertFalse(healthLogic.isValidCalories(-2));
    }

    // Test the difference between total calories and goal
    @Test
    public void testCalorieDifference() {
        assertEquals(400, healthLogic.calorieDifference(1000, 600));
    }

    // Valid Integer input
    @Test
    public void testParseValid() {
        assertEquals(200, healthLogic.ParseInt("200"));
    }
    // Invalid Integer input
    @Test
    public void testParseInvalid() {
        assertNull(healthLogic.ParseInt("abcde"));
    }

    //Meal count is between 1-10
    @Test
    public void testMealCount() {
        assertTrue(healthLogic.isValidMealCount(1));
    }
    @Test
    public void testInvalidMealCount() {
        assertFalse(healthLogic.isValidMealCount(-1));
        assertFalse(healthLogic.isValidMealCount(11));
    }
}

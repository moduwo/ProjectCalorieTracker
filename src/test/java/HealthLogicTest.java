import edu.unomaha.health.HealthLogic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HealthLogicTest {
    @Test
    public void testHealth() {
        HealthLogic healthLogic = new HealthLogic();
        assertEquals(200, healthLogic.parseInt("200"));
    }
    @Test
    public void testCalories() {
        HealthLogic healthLogic = new HealthLogic();
        assertEquals(100, healthLogic.caloriesEachMeal(400, 4));
    }
}

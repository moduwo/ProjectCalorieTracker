
public class Calculator {
    public static String calculate(int goal, int[] meals) {

        int total = 0;

        for (int c : meals) {
            total += c;
        }

        StringBuilder output = new StringBuilder();

        output.append("Total Calories: ").append(total).append("\n");

        if (total < goal) {
            output.append("You are ").append(goal - total)
                    .append(" calories below your goal.\n");
        } else if (total > goal) {
            output.append("You are ").append(total - goal)
                    .append(" calories above your goal.\n");
        } else {
            output.append("You met your goal!\n");
        }

        return output.toString();
    }
}

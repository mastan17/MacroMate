import java.util.ArrayList;

public class DailyLog {
    String date;
    ArrayList<Food> eaten = new ArrayList<>();

    public DailyLog(String date) {
        this.date = date;
    }

    public void add(Food f) {
        eaten.add(f);
    }

    public int totalCalories() {
        int total = 0;
        for (Food f : eaten) total += f.calories;
        return total;
    }

    public int totalProtein() {
        int total = 0;
        for (Food f : eaten) total += f.protein;
        return total;
    }

    public int totalCarbs() {
        int total = 0;
        for (Food f : eaten) total += f.carbs;
        return total;
    }

    public int totalFat() {
        int total = 0;
        for (Food f : eaten) total += f.fat;
        return total;
    }

    public Goal remaining(Goal goal) {
        return new Goal(goal.calories - totalCalories(), goal.protein - totalProtein(),
                goal.carbs - totalCarbs(), goal.fat - totalFat());
    }
}

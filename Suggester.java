import java.util.ArrayList;
import java.util.List;

public class Suggester {
    static ArrayList<Food> best;
    static int bestScore;

    // lower score = closer to what's left (protein/carbs x4 and fat x9 so it's all in calories)
    static int score(Goal left, List<Food> combo) {
        int cal = 0, p = 0, c = 0, f = 0;
        for (Food food : combo) {
            cal += food.calories;
            p += food.protein;
            c += food.carbs;
            f += food.fat;
        }
        return Math.abs(left.calories - cal) + 4 * Math.abs(left.protein - p)
                + 4 * Math.abs(left.carbs - c) + 9 * Math.abs(left.fat - f);
    }

    static void check(Goal left, List<Food> combo) {
        int s = score(left, combo);
        if (s < bestScore) {
            bestScore = s;
            best = new ArrayList<>(combo);
        }
    }

    // tries every combo of 1 to 3 foods and keeps the closest one
    public static ArrayList<Food> suggest(ArrayList<Food> foods, Goal left) {
        best = new ArrayList<>();
        bestScore = score(left, best);
        int n = foods.size();
        for (int i = 0; i < n; i++) {
            check(left, List.of(foods.get(i)));
            for (int j = i + 1; j < n; j++) {
                check(left, List.of(foods.get(i), foods.get(j)));
                for (int k = j + 1; k < n; k++) {
                    check(left, List.of(foods.get(i), foods.get(j), foods.get(k)));
                }
            }
        }
        return best;
    }
}

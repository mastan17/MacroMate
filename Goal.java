public class Goal {
    int calories;
    int protein;
    int carbs;
    int fat;

    public Goal(int calories, int protein, int carbs, int fat) {
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
    }

    public String toFileLine() {
        return calories + "," + protein + "," + carbs + "," + fat;
    }
}

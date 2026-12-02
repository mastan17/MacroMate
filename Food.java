public class Food {
    String name;
    int calories;
    int protein;
    int carbs;
    int fat;

    public Food(String name, int calories, int protein, int carbs, int fat) {
        this.name = name;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
    }

    public String toFileLine() {
        return name + "," + calories + "," + protein + "," + carbs + "," + fat;
    }

    public String toString() {
        return name + " - " + calories + " cal, " + protein + "p, " + carbs + "c, " + fat + "f";
    }
}

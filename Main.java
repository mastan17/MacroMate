import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Food> foods = FoodStore.loadFoods();
        Goal goal = FoodStore.loadGoal();
        DailyLog log = FoodStore.loadLog(LocalDate.now().toString(), foods);

        System.out.println("Welcome to MacroMate!");
        while (true) {
            System.out.println("\n1. Set daily goals");
            System.out.println("2. Add a food to my list");
            System.out.println("3. View my food list");
            System.out.println("4. Log a food I ate");
            System.out.println("5. View today's progress");
            System.out.println("6. Get a suggestion");
            System.out.println("7. Quit");
            int choice = readInt("Choose an option: ");

            if (choice == 1) {
                goal = new Goal(readInt("Calories: "), readInt("Protein (g): "),
                        readInt("Carbs (g): "), readInt("Fat (g): "));
                FoodStore.saveGoal(goal);
                System.out.println("Goals saved.");
            } else if (choice == 2) {
                System.out.print("Food name: ");
                String name = in.nextLine().trim().replace(",", "");
                foods.add(new Food(name, readInt("Calories: "), readInt("Protein (g): "),
                        readInt("Carbs (g): "), readInt("Fat (g): ")));
                FoodStore.saveFoods(foods);
                System.out.println(name + " added.");
            } else if (choice == 3) {
                printFoods(foods);
            } else if (choice == 4) {
                if (foods.isEmpty()) {
                    System.out.println("Add some foods first.");
                    continue;
                }
                printFoods(foods);
                int num = readInt("Which food number? ");
                if (num < 1 || num > foods.size()) {
                    System.out.println("Invalid number.");
                    continue;
                }
                log.add(foods.get(num - 1));
                FoodStore.saveLog(log);
                System.out.println("Logged " + foods.get(num - 1).name + ".");
            } else if (choice == 5) {
                if (goal == null) {
                    System.out.println("Set your goals first.");
                    continue;
                }
                showProgress(log, goal);
            } else if (choice == 6) {
                if (goal == null || foods.isEmpty()) {
                    System.out.println("You need goals and at least one food first.");
                    continue;
                }
                Goal left = log.remaining(goal);
                if (left.calories <= 0) {
                    System.out.println("You already hit your calories for today.");
                    continue;
                }
                ArrayList<Food> combo = Suggester.suggest(foods, left);
                if (combo.isEmpty()) {
                    System.out.println("Couldn't find a good combo.");
                } else {
                    System.out.println("Try eating:");
                    for (Food f : combo) System.out.println("  " + f);
                }
            } else if (choice == 7) {
                System.out.println("Bye!");
                break;
            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    static void printFoods(ArrayList<Food> foods) {
        if (foods.isEmpty()) {
            System.out.println("Your food list is empty.");
            return;
        }
        for (int i = 0; i < foods.size(); i++) {
            System.out.println((i + 1) + ". " + foods.get(i));
        }
    }

    static void showProgress(DailyLog log, Goal goal) {
        Goal left = log.remaining(goal);
        System.out.println("Eaten today: " + log.eaten.size() + " items");
        System.out.println("Calories: " + log.totalCalories() + " / " + goal.calories + " (" + left.calories + " left)");
        System.out.println("Protein:  " + log.totalProtein() + " / " + goal.protein + " (" + left.protein + " left)");
        System.out.println("Carbs:    " + log.totalCarbs() + " / " + goal.carbs + " (" + left.carbs + " left)");
        System.out.println("Fat:      " + log.totalFat() + " / " + goal.fat + " (" + left.fat + " left)");
    }
}

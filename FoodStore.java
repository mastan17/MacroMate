import java.io.*;
import java.util.ArrayList;

public class FoodStore {
    static final String FOODS_FILE = "foods.txt";
    static final String GOAL_FILE = "goal.txt";
    static final String LOG_FILE = "log.txt";

    public static ArrayList<Food> loadFoods() {
        ArrayList<Food> foods = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FOODS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 5) {
                    foods.add(new Food(p[0], Integer.parseInt(p[1]), Integer.parseInt(p[2]),
                            Integer.parseInt(p[3]), Integer.parseInt(p[4])));
                }
            }
        } catch (IOException e) {
            // no file yet, start with an empty list
        }
        return foods;
    }

    public static void saveFoods(ArrayList<Food> foods) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FOODS_FILE))) {
            for (Food f : foods) pw.println(f.toFileLine());
        } catch (IOException e) {
            System.out.println("Error saving foods.");
        }
    }

    public static Goal loadGoal() {
        try (BufferedReader br = new BufferedReader(new FileReader(GOAL_FILE))) {
            String[] p = br.readLine().split(",");
            return new Goal(Integer.parseInt(p[0]), Integer.parseInt(p[1]),
                    Integer.parseInt(p[2]), Integer.parseInt(p[3]));
        } catch (Exception e) {
            return null;
        }
    }

    public static void saveGoal(Goal goal) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(GOAL_FILE))) {
            pw.println(goal.toFileLine());
        } catch (IOException e) {
            System.out.println("Error saving goal.");
        }
    }

    public static DailyLog loadLog(String today, ArrayList<Food> foods) {
        DailyLog log = new DailyLog(today);
        try (BufferedReader br = new BufferedReader(new FileReader(LOG_FILE))) {
            String date = br.readLine();
            if (date == null || !date.equals(today)) return log;
            String name;
            while ((name = br.readLine()) != null) {
                for (Food f : foods) {
                    if (f.name.equalsIgnoreCase(name)) {
                        log.add(f);
                        break;
                    }
                }
            }
        } catch (IOException e) {
            // no log yet
        }
        return log;
    }

    public static void saveLog(DailyLog log) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(LOG_FILE))) {
            pw.println(log.date);
            for (Food f : log.eaten) pw.println(f.name);
        } catch (IOException e) {
            System.out.println("Error saving log.");
        }
    }
}

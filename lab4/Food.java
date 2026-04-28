public class Food {
    String name;
    int calories;
    FoodType type;

    // constructor
    public Food(String name, int calories, FoodType type) {
        this.name = name;
        this.calories = calories;
        this.type = type;
    }

    // getters
    public String getName() {
        return name;
    }

    public int getCalories() {
        return calories;
    }

    public FoodType getType() {
        return type;
    }
}
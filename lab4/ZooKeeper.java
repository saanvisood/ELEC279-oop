import java.util.ArrayList;

public class ZooKeeper {
    public static void main(String[] args) {
        ArrayList<Animal> zoo = new ArrayList<>();
        zoo.add(new Hippo());
        zoo.add(new Wolf());
        zoo.add(new Lion());
        zoo.add(new Tiger());
        zoo.add(new Dog());
        zoo.add(new Cat());

        ArrayList<Food> foodBag = new ArrayList<>();
        foodBag.add(new Food("Lettuce", 50, FoodType.PLANT));
        foodBag.add(new Food("Steak", 300, FoodType.MEAT));
        foodBag.add(new Food("Kibble", 150, FoodType.MIXED));

        for (int j = 0; j < foodBag.size(); j++) {
            System.out.println("--- FEEDING ROUND: " + foodBag.get(j).getName() + " ---");
            for (int i = 0; i < zoo.size(); i++) {
                zoo.get(i).eat(foodBag.get(j));
            }
        }
    }
}
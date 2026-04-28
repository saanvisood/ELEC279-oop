public class Hippo extends Animal {
    @Override
    public void eat(Food food) {
        if (food.getType() == FoodType.PLANT) {
            System.out.println(this.getClass().getSimpleName() + 
            " eats the " + food.getName() + ". Crunch crunch!");
        }
        else {
            System.out.println("Hippo says Yuck! I only eat Plant");
        }
    }
}
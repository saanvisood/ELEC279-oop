public class Tiger extends Feline {
    @Override
    public void eat(Food food) {
        if (food.getType() == FoodType.PLANT) {
            System.out.println(this.getClass().getSimpleName() + 
            " roars! I refuse the " + food.getName());
        }
        else {
            System.out.println(this.getClass().getSimpleName() + 
            " eats the " + food.getName());
        }
    }
}
public class Wolf extends Canine {
    // public static void main(String[] args) {
    //     play();
    // }
    
    @Override
    public void eat(Food food) {
        if (food.getType() == FoodType.MEAT) {
            System.out.println(this.getClass().getSimpleName() + 
            " tears into the " + food.getName());
        }
        else {
            System.out.println(this.getClass().getSimpleName() + 
            " looks disgusted. Refuses " + food.getName());
        }
    }
}
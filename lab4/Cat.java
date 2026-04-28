public class Cat extends Feline implements Pet {
    @Override
    public void eat(Food food) {
        if (food.getName().equalsIgnoreCase("salmon")) {
            System.out.println(this.getClass().getSimpleName() + 
            " eats the " + food.getName());
            return;
        }
        double catEatsChance = Math.random();
        if (catEatsChance < 0.5) {
            System.out.println(this.getClass().getSimpleName() + 
            " looks at the " + food.getName() + "... and ignores you");
        }
        else {
            System.out.println(this.getClass().getSimpleName() + 
            " eats the " + food.getName());
        }
    }

    @Override
    public void play() {
        System.out.println("Cat chases a laser pointer");
    }

    @Override
    public void beFriendly() {
        System.out.println("Cat is purring");
    }
}
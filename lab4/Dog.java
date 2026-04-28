public class Dog extends Canine implements Pet {
    @Override
    public void eat(Food food) {
        if (food.getName().equalsIgnoreCase("bone")) {
            wagTail();
        }

        System.out.println(this.getClass().getSimpleName() + 
        " eats the " + food.getName());
    }

    private void wagTail() {
        System.out.println("Wagging Tail");
    }

    @Override
    public void play() {
        System.out.println("Dog fetches a ball");
    }
    
    @Override
    public void beFriendly() {
        System.out.println("Dog is nuzzling");
    }
}
public class Dog extends Animals {
    public static void main(String[] args) {
        Dog max = new Dog();
        System.out.println(max.setFood());
    }

    public String setFood() {
        return (super.setFood() + " " + "and Kibble.");
    }
}
public class Animals {
    public static void main(String[] args) {
        Animals max = new Animals();
        System.out.println(max.setFood());
    }
    private String food;

    private final String setFood() {
        return "Water";
    }
}
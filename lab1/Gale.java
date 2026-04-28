public class Gale {
	public static void main(String args[]) {
		boolean isDefender = true;
		dodgeDefender();
		run(3);
	}

	public static void dodgeDefender() {
		System.out.println("Doing a zigzag maneuver.");
	}

	public static void run(int steps) {
		for (int i = 1; i <= steps; i++) {
			System.out.println("Step " + i);
		}
	}
}
public class Player {

	public static void main (String args[]) {
		int[][] pitchGrid = new int[10][10];

			Player p1 = new Player();
			p1.number = 89;
			p1.x = 9;
			p1.y = 9;

			Player p2 = new Player();
			p2.number = 50;
			p2.x = 0;
			p2.y = 0;

			p1.moveLeft();
			p1.moveUp();
			p1.moveLeft();
			p1.moveRight();


			p2.moveRight();
			p2.moveUp();
			p2.moveRight();
			p2.moveLeft();

			pitchGrid[p1.x][p1.y] = p1.number;
			pitchGrid[p2.x][p2.y] = p2.number;

			printGrid(pitchGrid);

		}


		public int number;
		public int x;
		public int y;

		public void moveRight() {
			if (this.y < 9) {
				this.y = this.y + 1;
			}
			else {
				System.out.println("Invalid move");
			}
		}

		public void moveLeft() {
			if (this.y > 0) {
				this.y = this.y - 1;
			}
			else {
				System.out.println("Invalid move");
			}
		}

		public void moveUp() {
			if (this.x > 0) {
				this.x = this.x - 1;
			}
			else {
				System.out.println("Invalid move");
			}
		}

		public static void printGrid(int[][] grid) {
			for (int i = 0; i < grid.length; i++) {
				for (int j = 0; j < grid[i].length; j++) {
					System.out.printf("%3d ", grid[i][j]);
				}
				System.out.println();
			}
		}
}
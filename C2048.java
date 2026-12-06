import java.util.Random;

public class C2048 {
	int[][] value = new int[4][4];
	Random random = new Random();

	public C2048() {
		init();
	}

	public void init() {
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				value[i][j] = 0;
			}
		}
		spawnNumber();
		spawnNumber();
	}

	public void spawnNumber() {
		int emptyCount = 0;
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				if (value[i][j] == 0) {
					emptyCount++;
				}
			}
		}

		if (emptyCount == 0) {
			return;
		}

		int r, c;
		do {
			r = random.nextInt(4);
			c = random.nextInt(4);
		} while (value[r][c] != 0);

		value[r][c] = (random.nextInt(2) + 1) * 2;
	}

	private int[][] copyBoard() {
		int[][] temp = new int[4][4];
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				temp[i][j] = value[i][j];
			}
		}
		return temp;
	}

	private boolean isChanged(int[][] before) {
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				if (before[i][j] != value[i][j]) {
					return true;
				}
			}
		}
		return false;
	}

	public void left() {
		int[][] before = copyBoard();

		for (int i = 0; i < 4; i++) {
			int[] temp = new int[4];
			int idx = 0;

			for (int j = 0; j < 4; j++) {
				if (value[i][j] != 0) {
					temp[idx++] = value[i][j];
				}
			}

			for (int j = 0; j < 3; j++) {
				if (temp[j] != 0 && temp[j] == temp[j + 1]) {
					temp[j] *= 2;
					temp[j + 1] = 0;
				}
			}

			int[] result = new int[4];
			idx = 0;
			for (int j = 0; j < 4; j++) {
				if (temp[j] != 0) {
					result[idx++] = temp[j];
				}
			}

			value[i] = result;
		}

		if (isChanged(before)) {
			spawnNumber();
		}
		display();
	}

	public void right() {
		int[][] before = copyBoard();

		for (int i = 0; i < 4; i++) {
			int[] temp = new int[4];
			int idx = 3;

			for (int j = 3; j >= 0; j--) {
				if (value[i][j] != 0) {
					temp[idx--] = value[i][j];
				}
			}

			for (int j = 3; j > 0; j--) {
				if (temp[j] != 0 && temp[j] == temp[j - 1]) {
					temp[j] *= 2;
					temp[j - 1] = 0;
				}
			}

			int[] result = new int[4];
			idx = 3;
			for (int j = 3; j >= 0; j--) {
				if (temp[j] != 0) {
					result[idx--] = temp[j];
				}
			}

			value[i] = result;
		}

		if (isChanged(before)) {
			spawnNumber();
		}
		display();
	}

	public void up() {
		int[][] before = copyBoard();

		for (int j = 0; j < 4; j++) {
			int[] temp = new int[4];
			int idx = 0;

			for (int i = 0; i < 4; i++) {
				if (value[i][j] != 0) {
					temp[idx++] = value[i][j];
				}
			}

			for (int i = 0; i < 3; i++) {
				if (temp[i] != 0 && temp[i] == temp[i + 1]) {
					temp[i] *= 2;
					temp[i + 1] = 0;
				}
			}

			int[] result = new int[4];
			idx = 0;
			for (int i = 0; i < 4; i++) {
				if (temp[i] != 0) {
					result[idx++] = temp[i];
				}
			}

			for (int i = 0; i < 4; i++) {
				value[i][j] = result[i];
			}
		}

		if (isChanged(before)) {
			spawnNumber();
		}
		display();
	}

	public void down() {
		int[][] before = copyBoard();

		for (int j = 0; j < 4; j++) {
			int[] temp = new int[4];
			int idx = 3;

			for (int i = 3; i >= 0; i--) {
				if (value[i][j] != 0) {
					temp[idx--] = value[i][j];
				}
			}

			for (int i = 3; i > 0; i--) {
				if (temp[i] != 0 && temp[i] == temp[i - 1]) {
					temp[i] *= 2;
					temp[i - 1] = 0;
				}
			}

			int[] result = new int[4];
			idx = 3;
			for (int i = 3; i >= 0; i--) {
				if (temp[i] != 0) {
					result[idx--] = temp[i];
				}
			}

			for (int i = 0; i < 4; i++) {
				value[i][j] = result[i];
			}
		}

		if (isChanged(before)) {
			spawnNumber();
		}
		display();
	}

	public boolean isGameOver() {
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				if (value[i][j] == 0) {
					return false;
				}
				if (j < 3 && value[i][j] == value[i][j + 1]) {
					return false;
				}
				if (i < 3 && value[i][j] == value[i + 1][j]) {
					return false;
				}
			}
		}
		return true;
	}

	public void display() {
		System.out.println("---------------------");
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				System.out.printf("%4d ", value[i][j]);
			}
			System.out.println();
		}
		System.out.println("---------------------");
	}
}
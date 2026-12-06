import java.util.Scanner;

public class C2048Player {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		C2048 game = new C2048();

		game.display();

		while (true) {
			if (game.isGameOver()) {
				System.out.println("더 이상 이동할 수 없습니다. 게임 종료!");
				break;
			}

			System.out.print("이동 (1:왼쪽, 2:오른쪽, 3:위, 4:아래, 0:종료) : ");
			String input = sc.next();

			if (input.equals("1")) {
				game.left();
			} else if (input.equals("2")) {
				game.right();
			} else if (input.equals("3")) {
				game.up();
			} else if (input.equals("4")) {
				game.down();
			} else if (input.equals("0")) {
				System.out.println("게임을 종료합니다.");
				break;
			} else {
				System.out.println("잘못된 입력입니다. 다시 입력해주세요.");
			}
		}

		sc.close();
	}
}
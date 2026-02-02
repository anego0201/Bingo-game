import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// 現在の日付と時間を表示
		System.out.println(new java.util.Date());

		//ビンゴカードとcheckx配列を作成します。
		int[][] bingoCard = generateRandomCard();
		boolean[][] checkx = new boolean[5][5];
		Scanner sc = new Scanner(System.in);

		//ゲームループ（終了まで）。
		while (true) {
			System.out.println("--------------------");
			System.out.println("----ビンゴゲーム----");
			System.out.println("--------------------");
			printCard(bingoCard, checkx);

			//System.out.println("");
			//printxState(checkx);

			//入力数字を聞く
			System.out.println(" ");
			System.out.print("ビンゴの数字を入力してください(1〜25の数字を入力してください): ");
			int userInput = sc.nextInt();

			System.out.println(" ");
			System.out.println("あなたが選んだ数字は " + userInput + " です。");

			// 入力の範囲チェック
			//1から25まで以外に入力したらERRORが出ます。
			if (userInput < 1 || userInput > 25) {
				System.out.println("ERROR!! 1〜25の数字を入力してください！");
				continue;
			}

			// マーク処理
			int result = markInput(bingoCard, checkx, userInput);
			if (result == 0) {
				System.out.println("その数字はカードに選ばれています。別の数字を入力してください。");
			}

			// 勝利チェック
			if (checkWin(checkx)) {
				printCard(bingoCard, checkx);
				break;
			}

		}
		System.out.println("ゲーム終了、おめでとうございます！");

	}

	// ランダムなビンゴカードを生成
	public static int[][] generateRandomCard() {
		List<Integer> numbers = new ArrayList<>();
		for (int i = 1; i <= 25; i++)
			numbers.add(i);
		Collections.shuffle(numbers);

		int[][] card = new int[5][5];
		int index = 0;
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {
				card[i][j] = numbers.get(index++);
			}
		}
		return card;
	}

	/**
	 * @return 	1	→ 新しいマーク番号。
	 * 			0 	→ 番号はすでに存在しますが、入力されました。
	 * 			-1 	→ カードに存在していません。
	 */
	public static int markInput(int[][] bingoCard, boolean[][] checkx, int userInput) {
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {
				if (bingoCard[i][j] == userInput) {
					if (checkx[i][j] == true) {
						return 0;
					} else {
						checkx[i][j] = true;
						return 1;
					}
				}
			}
		}
		return -1;
	}

	// ビンゴカードを表示
	public static void printCard(int[][] bingoCard, boolean[][] checkx) {
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {
				if (checkx[i][j] == true) {
					System.out.print(" x |");
				} else {
					System.out.printf("%2d |", bingoCard[i][j]);
				}
			}
			System.out.println();
		}
	}

	//i と j の位置での正誤をチェックするため (Debug only function)
	public static void printxState(boolean[][] checkx) {
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {
				if (checkx[i][j] == false) {
					System.out.print(" F |");
				} else {
					System.out.print(" T |");
				}

			}
			System.out.println("");
		}
	}

	//勝利条件チェック。
	//checkxっいのは5×5の配列。
	//各行で、win = trueを設定します。
	//各列をループ（j = 0 → 4）します。
	//選択されていないセル（false）が見つかった場合、win = falseを設定します。
	//列のループが終了したとき、winがtrueのままであれば、ビンゴです。（行全体が選択されていることを意味します）。

	public static boolean checkWin(boolean[][] checkx) {
		// 横列
		for (int i = 0; i < 5; i++) {
			boolean win = true;
			for (int j = 0; j < 5; j++) {
				if (checkx[i][j] == false)
					win = false;
			}
			if (win) {
				System.out.println("------");
				System.out.println("BINGO!!! あなたの勝ちです！横列で");
				System.out.println("------");
				return true;
			}
		}

		// 縦列
		for (int j = 0; j < 5; j++) {
			boolean win = true;
			for (int i = 0; i < 5; i++) {
				if (checkx[i][j] == false)
					win = false;
			}
			if (win) {
				System.out.println("------");
				System.out.println("BINGO!!! あなたの勝ちです！縦列で");
				System.out.println("------");
				return true;
			}
		}

		// 斜め（左上から右下）
		boolean leftDiagonal = true;
		for (int i = 0; i < 5; i++) {
			if (checkx[i][i] == false)
				leftDiagonal = false;
		}
		if (leftDiagonal) {
			System.out.println("------");
			System.out.println("BINGO!!! あなたの勝ちです！左からの斜線で。");
			System.out.println("------");
			return true;
		}

		// 斜め（右上から左下）
		boolean rightDiagonal = true;
		for (int i = 0; i < 5; i++) {
			if (checkx[i][4 - i] == false)
				rightDiagonal = false;
		}
		if (rightDiagonal) {
			System.out.println("------");
			System.out.println("BINGO!!! あなたの勝ちです！右からの斜線で。");
			System.out.println("------");
			return true;
		}

		return false;
	}
}

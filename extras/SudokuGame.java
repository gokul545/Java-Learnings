package extras;

import java.util.Scanner;

public class SudokuGame {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] board = {
            {1, 0, 3, 4},
            {3, 4, 0, 2},
            {0, 1, 4, 3},
            {4, 3, 2, 0}
        };

        while (true) {

            // Display board
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    System.out.print(board[i][j] + " ");
                }
                System.out.println();
            }

            System.out.print("Enter row (1-4): ");
            int row = sc.nextInt();

            System.out.print("Enter column (1-4): ");
            int col = sc.nextInt();

            System.out.print("Enter number (1-4): ");
            int num = sc.nextInt();

            if (row < 1 || row > 4 ||
                col < 1 || col > 4 ||
                num < 1 || num > 4) {

                System.out.println("Invalid input!");
                continue;
            }

            row--;
            col--;

            if (board[row][col] != 0) {
                System.out.println("Cell is already filled!");
                continue;
            }

            boolean valid = true;

            // Check row
            for (int j = 0; j < 4; j++) {
                if (board[row][j] == num) {
                    valid = false;
                }
            }

            // Check column
            for (int i = 0; i < 4; i++) {
                if (board[i][col] == num) {
                    valid = false;
                }
            }

            if (valid) {
                board[row][col] = num;
                System.out.println("Number placed!");
            } else {
                System.out.println("Invalid move!");
            }

            // Check completion
            boolean complete = true;

            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        complete = false;
                    }
                }
            }

            if (complete) {
                System.out.println("Game completed!");
                break;
            }
        }

        sc.close();
    }
}

package extras;



import java.util.Scanner;

public class SudokuGame2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] board = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        while (true) {

            // Display Sudoku board
            System.out.println("\n----- SUDOKU -----");

            for (int i = 0; i < 9; i++) {

                if (i % 3 == 0 && i != 0) {
                    System.out.println("------+-------+------");
                }

                for (int j = 0; j < 9; j++) {

                    if (j % 3 == 0 && j != 0) {
                        System.out.print("| ");
                    }

                    if (board[i][j] == 0) {
                        System.out.print(". ");
                    } else {
                        System.out.print(board[i][j] + " ");
                    }
                }

                System.out.println();
            }

            System.out.print("Enter row (1-9): ");
            int row = sc.nextInt();

            System.out.print("Enter column (1-9): ");
            int col = sc.nextInt();

            System.out.print("Enter number (1-9): ");
            int num = sc.nextInt();

            // Validate input
            if (row < 1 || row > 9 ||
                col < 1 || col > 9 ||
                num < 1 || num > 9) {

                System.out.println("Invalid input!");
                continue;
            }

            row--;
            col--;

            // Check whether cell is already filled
            if (board[row][col] != 0) {
                System.out.println("Cell is already filled!");
                continue;
            }

            boolean valid = true;

            // Check row
            for (int j = 0; j < 9; j++) {
                if (board[row][j] == num) {
                    valid = false;
                    break;
                }
            }

            // Check column
            for (int i = 0; i < 9; i++) {
                if (board[i][col] == num) {
                    valid = false;
                    break;
                }
            }

            // Check 3x3 subgrid
            int startRow = (row / 3) * 3;
            int startCol = (col / 3) * 3;

            for (int i = startRow; i < startRow + 3; i++) {
                for (int j = startCol; j < startCol + 3; j++) {

                    if (board[i][j] == num) {
                        valid = false;
                        break;
                    }
                }

                if (!valid) {
                    break;
                }
            }

            // Place number if valid
            if (valid) {
                board[row][col] = num;
                System.out.println("Number placed!");
            } else {
                System.out.println("Invalid move!");
            }

            // Check whether board is complete
            boolean complete = true;

            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    if (board[i][j] == 0) {
                        complete = false;
                        break;
                    }
                }

                if (!complete) {
                    break;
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

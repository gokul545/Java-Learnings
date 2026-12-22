package extras;

import java.util.Scanner;
import java.util.Random;

public class TreasureHunt {

    public static void main(String args[]) {

        char arr[][] = {
                { '-', '-', '-' },
                { '-', '-', '-' },
                { '-', '-', '-' }
        };

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        Scanner sc = new Scanner(System.in);

        Random random = new Random();

        int treasureRow = random.nextInt(3);
        int treasureColumn = random.nextInt(3);

        while (true) {

            System.out.println("Enter the treasure row: ");
            int row = sc.nextInt() - 1;

            System.out.println("Enter the treasure column: ");
            int column = sc.nextInt() - 1;

            if (row >= 0 && row < 3 && column >= 0 && column < 3) {

                if (row == treasureRow && column == treasureColumn) {

                    arr[row][column] = 'T';

                    System.out.println("Treasure found!!!");
                    break;

                } else {

                    System.out.println("Treasure not found! Try again");
                }

            } else {

                System.out.println("Enter a valid row and column.");
            }
        }

        System.out.println("Your treasure is here!!");

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
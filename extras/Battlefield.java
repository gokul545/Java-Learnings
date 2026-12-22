package extras;


public class Battlefield {
    public static void main(String[] args) {

        int[][] battlefield = {
            {0, 0, 0, 0, 0},
            {0, 1, 1, 0, 0},
            {0, 0, 2, 1, 0},
            {0, 0, 1, 0, 0},
            {0, 0, 0, 0, 0}
        };

        int playerRow = -1;
        int playerCol = -1;
        int enemies = 0;

        // Step 1: Find the player's position
        for (int i = 0; i < battlefield.length; i++) {
            for (int j = 0; j < battlefield[i].length; j++) {

                if (battlefield[i][j] == 2) {
                    playerRow = i;
                    playerCol = j;
                }
            }
        }

        // Step 2: Check the 8 surrounding cells
                  // 2-1 = 1                2+1 = 3
        for (int i = playerRow - 1; i <= playerRow + 1; i++) {
            for (int j = playerCol - 1; j <= playerCol + 1; j++) {
            	         //3                 5
                // Check array boundaries
                if (i >= 0 && i < battlefield.length
                        && j >= 0 && j < battlefield[i].length) {

                    // Do not count the player itself
                    if (battlefield[i][j] == 1) {
                        enemies++;
                    }
                }
            }
        }

        // Step 3: Display the result
        System.out.println("Player Position: Row "
                + (playerRow + 1) + ", Column " + (playerCol + 1));

        System.out.println("Enemies Around Player: " + enemies);
    }
}

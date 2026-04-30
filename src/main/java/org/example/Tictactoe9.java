package org.example;

/**
 * TicTacToe
 * UC8 controls the continuous game loop and alternates
 * turns until the game ends.
 */
public class Tictactoe9 {

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    /**
     * Entry point of the program.
     * Demonstrates a continuous game loop.
     */
    public static void main(String[] args) {

        while (!gameOver) {

            if (isHumanTurn) {
                System.out.println("Human's Turn");
                // Here you would call human move logic
            } else {
                System.out.println("Computer's Turn");
                // Here you would call computer move logic
            }

            // Toggle turn
            isHumanTurn = !isHumanTurn;

            // Temporary stopping condition (for demo)
            // In real case, gameOver becomes true when win/draw occurs
            gameOver = checkGameOver();
        }

        System.out.println("Game Over!");
    }

    /**
     * Dummy method to stop loop (for demonstration)
     */
    static boolean checkGameOver() {
        // For now, just stop after few cycles (simulate end)
        return false; // Replace with real win/draw logic in next UC
    }
}

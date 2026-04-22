package org.example;

/**
 * TicTacToe
 * UC5 validates whether a move is inside the board boundaries
 * and whether the selected cell is empty.
 */
public class Tictactoe6 {

    // Sample 3x3 board
    static char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
    };

    /**
     * Entry point of the program.
     * Tests the validation logic.
     */
    public static void main(String[] args) {

        // Example test
        System.out.println(isValidMove(1, 1)); // true
    }

    /**
     * Checks if the given row and column are within bounds
     * and if the cell is empty.
     */
    static boolean isValidMove(int row, int col) {

        // Check boundaries (0 to 2)
        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
            return false;
        }

        // Check if cell is empty
        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }
}

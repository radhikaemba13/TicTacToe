package org.example;

/**
 * TicTacToe
 * UC6 places a player's symbol on the board at the given position.
 * This use case focuses on updating game state.
 */
public class Tictactoe7 {

    static char[][] board = new char[3][3];

    /**
     * Entry point of the program.
     * Places a sample move and prints the updated cell.
     */
    public static void main(String[] args) {

        // Initialize board with empty cells
        initializeBoard();

        // Place move
        placeMove(0, 0, 'X');

        // Print updated value
        System.out.println(board[0][0]);
    }

    /**
     * Initializes the board with '-'
     */
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    /**
     * Updates the board by placing the given symbol
     */
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}
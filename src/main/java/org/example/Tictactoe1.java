package org.example;

public class Tictactoe1 {

    // 3x3 board
    static char[][] board = new char[3][3];

    // Entry point of the program
    public static void main(String[] args) {
        initializeBoard();
        printBoard();
    }

    // Initializes the board with '-' (empty positions)
    static void initializeBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }
    }

    // Prints the Tic-Tac-Toe board
    static void printBoard() {
        System.out.println("-------------");
        for (int row = 0; row < 3; row++) {
            System.out.print("| ");
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }
}


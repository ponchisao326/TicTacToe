package com.victorgponce;

import java.util.Arrays;

/**
 * Class representing the Tic-Tac-Toe board.
 */
public class Board {
    private final String[][] board = new String[3][3];

    public Board() {
        reset();
    }

    /**
     * Resets the board to its initial empty state.
     */
    public void reset() {
        for (String[] row : board) {
            Arrays.fill(row, "-");
        }
    }

    /**
     * Checks if the board is full (no empty cells).
     *
     * @return true if the board is full, false otherwise.
     */
    public boolean isFull() {
        for (String[] row : board) {
            for (String cell : row) {
                if (cell.equals("-")) return false;
            }
        }
        return true;
    }

    /**
     * Inserts a move on the board.
     *
     * @param row    The row (1-3) where the move is to be placed.
     * @param col    The column (1-3) where the move is to be placed.
     * @param symbol The symbol ("X" or "O") to place on the board.
     * @return true if the move was successful, false if the cell is already occupied or out of bounds.
     */
    public boolean insertMove(int row, int col, String symbol) {
        row--;
        col--;
        if (row < 0 || row >= 3 || col < 0 || col >= 3) return false;
        if (!board[row][col].equals("-")) return false;
        board[row][col] = symbol;
        return true;
    }

    /**
     * Prints the current state of the board to the console.
     */
    public void print() {
        for (String[] row : board) {
            for (String cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }

    /**
     * Checks if a player has won the game.
     *
     * @param symbol The symbol ("X" or "O") to check for a win.
     * @return true if the player with the given symbol has won, false otherwise.
     */
    public boolean checkWin(String symbol) {
        // Rows and columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0].equals(symbol) && board[i][1].equals(symbol) && board[i][2].equals(symbol)) ||
                    (board[0][i].equals(symbol) && board[1][i].equals(symbol) && board[2][i].equals(symbol))) {
                return true;
            }
        }
        // Diagonals
        return (board[0][0].equals(symbol) && board[1][1].equals(symbol) && board[2][2].equals(symbol)) ||
                (board[0][2].equals(symbol) && board[1][1].equals(symbol) && board[2][0].equals(symbol));
    }

    /**
     * Returns a copy of the current board state.
     *
     * @return A 2D array representing the current state of the board.
     */
    public String[][] getStateCopy() {
        String[][] copy = new String[3][3];
        for (int i = 0; i < 3; i++) {
            copy[i] = Arrays.copyOf(board[i], 3);
        }
        return copy;
    }

    /**
     * Checks if a specific cell is empty.
     *
     * @param row The row (0-2) of the cell to check.
     * @param col The column (0-2) of the cell to check.
     * @return true if the cell is empty, false otherwise.
     */
    public boolean isCellEmpty(int row, int col) {
        return board[row][col].equals("-");
    }
}
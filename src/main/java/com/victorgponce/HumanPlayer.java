package com.victorgponce;

import java.util.Scanner;

/**
 * Class representing a human player in the Tic-Tac-Toe game.
 */
public class HumanPlayer implements Player {
    private final String symbol;
    private final String name;
    private final Scanner scanner;

    public HumanPlayer(String symbol, String name, Scanner scanner) {
        this.symbol = symbol;
        this.name = name;
        this.scanner = scanner;
    }

    @Override
    public boolean makeMove(Board board) {
        System.out.print(name + " (" + symbol + "), enter your move (row and column): ");
        int row = scanner.nextInt();
        int col = scanner.nextInt();
        boolean success = board.insertMove(row, col, symbol);
        if (!success) {
            System.out.println("Invalid move, try again.");
        }
        return success;
    }

    @Override
    public String getSymbol() {
        return symbol;
    }

    @Override
    public String getName() {
        return name;
    }
}
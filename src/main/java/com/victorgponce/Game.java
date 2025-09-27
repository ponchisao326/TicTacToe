package com.victorgponce;

import java.util.Scanner;

/**
 * Class representing the Tic-Tac-Toe game.
 */
public class Game {
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("Welcome to Tic-Tac-Toe!");
            System.out.println("Select Game Mode:");
            System.out.println("1. Human vs AI");
            System.out.println("2. Human vs Human");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            int choice = scanner.nextInt();
            if (choice == 1) {
                playGame(new HumanPlayer("X", "Player 1", scanner),
                        new AIPlayer("O", "X", "AI"));
            } else if (choice == 2) {
                playGame(new HumanPlayer("X", "Player 1", scanner),
                        new HumanPlayer("O", "Player 2", scanner));
            } else if (choice == 3) {
                System.out.println("Bye!");
                break;
            } else {
                System.out.println("Invalid option, try again.");
            }
        }
    }

    /**
     * Plays a game between two players.
     *
     * @param player1 The first player.
     * @param player2 The second player.
     */
    private void playGame(Player player1, Player player2) {
        Board board = new Board();
        Player[] players = {player1, player2};
        int moves = 0;
        int turn = 0;
        board.print();

        while (moves < 9) {
            Player current = players[turn % 2];
            boolean moved = current.makeMove(board);
            if (!moved) continue;
            moves++;
            board.print();
            if (board.checkWin(current.getSymbol())) {
                System.out.println(current.getName() + " (" + current.getSymbol() + ") wins!");
                return;
            }
            turn++;
        }
        System.out.println("It's a draw!");
    }
}
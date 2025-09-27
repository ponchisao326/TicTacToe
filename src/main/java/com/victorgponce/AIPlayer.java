package com.victorgponce;

/**
 * Class representing an AI player in the Tic-Tac-Toe game.
 * Uses the Minimax algorithm to determine the best move.
 */
public class AIPlayer implements Player {
    private final String symbol;
    private final String opponentSymbol;
    private final String name;

    public AIPlayer(String symbol, String opponentSymbol, String name) {
        this.symbol = symbol;
        this.opponentSymbol = opponentSymbol;
        this.name = name;
    }

    @Override
    public boolean makeMove(Board board) {
        int[] move = getBestMove(board);
        board.insertMove(move[0] + 1, move[1] + 1, symbol); // +1 for user-style input
        System.out.println(name + " (" + symbol + ") moved at (" + (move[0] + 1) + ", " + (move[1] + 1) + ")");
        return true;
    }

    @Override
    public String getSymbol() {
        return symbol;
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * Uses the Minimax algorithm to determine the best move for the AI.
     *
     * @param board The current game board.
     * @return An array with the row and column of the best move.
     */
    private int[] getBestMove(Board board) {
        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = new int[]{0, 0};
        String[][] state = board.getStateCopy();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (state[i][j].equals("-")) {
                    state[i][j] = symbol;
                    int score = minimax(state, 0, false);
                    state[i][j] = "-";
                    if (score > bestScore) {
                        bestScore = score;
                        bestMove[0] = i;
                        bestMove[1] = j;
                    }
                }
            }
        }
        return bestMove;
    }

    /**
     * Minimax algorithm to evaluate the best score for a given board state.
     *
     * @param state The current board state.
     * @param depth The current depth in the game tree.
     * @param isMax True if the current move is for the maximizing player (AI), false otherwise.
     * @return The best score for the current board state.
     */
    private int minimax(String[][] state, int depth, boolean isMax) {
        Board virtualBoard = new Board();
        for (int i = 0; i < 3; i++)
            System.arraycopy(state[i], 0, virtualBoard.getStateCopy()[i], 0, 3);

        if (hasWon(state, symbol)) return 10 - depth;
        if (hasWon(state, opponentSymbol)) return depth - 10;
        if (isFull(state)) return 0;

        if (isMax) {
            int bestScore = Integer.MIN_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (state[i][j].equals("-")) {
                        state[i][j] = symbol;
                        int score = minimax(state, depth + 1, false);
                        state[i][j] = "-";
                        bestScore = Math.max(score, bestScore);
                    }
                }
            }
            return bestScore;
        } else {
            int bestScore = Integer.MAX_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (state[i][j].equals("-")) {
                        state[i][j] = opponentSymbol;
                        int score = minimax(state, depth + 1, true);
                        state[i][j] = "-";
                        bestScore = Math.min(score, bestScore);
                    }
                }
            }
            return bestScore;
        }
    }

    /**
     * Checks if the board is full.
     * @param state The current board state.
     * @return true if the board is full, false otherwise.
     */
    private boolean isFull(String[][] state) {
        for (String[] row : state)
            for (String cell : row)
                if (cell.equals("-")) return false;
        return true;
    }

    /**
     * Checks if a player has won the game.
     * @param state The current board state.
     * @param player The symbol of the player to check ("X" or "O").
     * @return true if the player has won, false otherwise.
     */
    private boolean hasWon(String[][] state, String player) {
        // Rows, columns, diagonals
        for (int i = 0; i < 3; i++)
            if ((state[i][0].equals(player) && state[i][1].equals(player) && state[i][2].equals(player)) ||
                    (state[0][i].equals(player) && state[1][i].equals(player) && state[2][i].equals(player)))
                return true;
        if ((state[0][0].equals(player) && state[1][1].equals(player) && state[2][2].equals(player)) ||
                (state[0][2].equals(player) && state[1][1].equals(player) && state[2][0].equals(player)))
            return true;
        return false;
    }
}
package com.victorgponce;

public interface Player {
    /**
     * Realiza un movimiento en el tablero.
     * @param board El tablero actual.
     * @return true si el movimiento fue exitoso, false si debe intentar de nuevo.
     */
    boolean makeMove(Board board);
    String getSymbol();
    String getName();
}
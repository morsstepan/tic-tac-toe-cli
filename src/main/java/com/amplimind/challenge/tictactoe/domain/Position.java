package com.amplimind.challenge.tictactoe.domain;

/**
 * Represents a position on the Tic-Tac-Toe board.
 * 0-based coordinates (0-2 for both row and column).
 */
public record Position(int row, int col) {
    public Position {
        if (row < 0 || row > 2) {
            throw new IllegalArgumentException("Row must be 0-2, got: " + row);
        }
        if (col < 0 || col > 2) {
            throw new IllegalArgumentException("Column must be 0-2, got: " + col);
        }
    }
}



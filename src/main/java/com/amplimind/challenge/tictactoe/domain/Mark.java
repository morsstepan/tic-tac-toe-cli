package com.amplimind.challenge.tictactoe.domain;

/**
 * Represents a mark on the Tic Tac Toe board: X, O, or EMPTY.
 */
public enum Mark {
    X('X'),
    O('O'),
    EMPTY(' ');

    private final char symbol;

    Mark(final char symbol) {
        this.symbol = symbol;
    }

    public char symbol() {
        return symbol;
    }

    public boolean isEmpty() {
        return this == EMPTY;
    }
}

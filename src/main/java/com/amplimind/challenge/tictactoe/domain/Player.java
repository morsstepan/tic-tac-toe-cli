package com.amplimind.challenge.tictactoe.domain;

/**
 * Player (mark) on the Tic Tac Toe board: X, O, or EMPTY.
 */
public enum Player {
    X('X'),
    O('O'),
    EMPTY(' ');

    private final char mark;

    Player(final char mark) {
        this.mark = mark;
    }

    public char mark() {
        return mark;
    }

    public boolean isEmpty() {
        return this == EMPTY;
    }

    public Player opponent() {
        if (this == X) {
            return O;
        }
        if (this == O) {
            return X;
        }
        return EMPTY;
    }
}

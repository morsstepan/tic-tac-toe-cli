package com.morsstepan.challenge.tictactoe.domain;

/**
 * Mark (player) on the Tic Tac Toe board: X, O, or EMPTY.
 */
public enum Mark {
    X('X'),
    O('O'),
    EMPTY(' ');

    private final char mark;

    Mark(final char mark) {
        this.mark = mark;
    }

    public char mark() {
        return mark;
    }

    public boolean isEmpty() {
        return this == EMPTY;
    }

    public Mark opponent() {
        if (this == X) {
            return O;
        }
        if (this == O) {
            return X;
        }
        return EMPTY;
    }
}

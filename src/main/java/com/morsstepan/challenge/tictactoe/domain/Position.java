package com.morsstepan.challenge.tictactoe.domain;

import com.morsstepan.challenge.tictactoe.exception.InvalidInputException;

/**
 * Position on the Tic-Tac-Toe board.
 */
public record Position(int row, int col) {
    public Position {
        if (row < 0 || row > 2) {
            throw new InvalidInputException("Row must be 0-2, got: " + row);
        }
        if (col < 0 || col > 2) {
            throw new InvalidInputException("Column must be 0-2, got: " + col);
        }
    }
}



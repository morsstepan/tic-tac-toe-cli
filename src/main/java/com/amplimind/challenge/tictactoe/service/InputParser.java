package com.amplimind.challenge.tictactoe.service;

import com.amplimind.challenge.tictactoe.domain.Position;

/**
 * Parses user input like "2:2" into a Position.
 */
public final class InputParser {
    private static final String DELIMITER = ":";

    private final InputValidator validator;

    public InputParser() {
        this.validator = new InputValidator();
    }

    public InputParser(final InputValidator validator) {
        this.validator = validator;
    }

    /**
     * Parses user input in format "Row:Column" to a Position object.
     *
     * @param input the user input string coordinates in [1..3]:[1..3] format
     * @return Position object with coordinates in 0-based format
     */
    public Position parsePosition(final String input) {
        validator.validateNotEmpty(input);

        final String[] parts = input.trim().split(DELIMITER);
        validator.validateFormat(parts);

        final int rawRow = validator.validateNumeric(parts[0]);
        final int rawCol = validator.validateNumeric(parts[1]);

        validator.validateRange(rawRow, rawCol);

        return new Position(rawRow - 1, rawCol - 1);
    }
}

package com.amplimind.challenge.tictactoe.service;

import com.amplimind.challenge.tictactoe.exception.InvalidInputException;

/**
 * Validates user input for board position.
 */
public final class InputValidator {

    private static final int MIN_POSITION = 1;
    private static final int MAX_POSITION = 3;
    private static final String DELIMITER = ":";

    /**
     * Validates that input is not empty.
     *
     * @param input the user input
     * @throws InvalidInputException if input is null or blank
     */
    public void validateNotEmpty(final String input) {
        if (input == null || input.isBlank()) {
            throw new InvalidInputException("Input cannot be empty");
        }
    }

    /**
     * Validates that input contains exactly one delimiter and splits into 2 parts.
     *
     * @param parts the split input parts
     * @throws InvalidInputException if format is invalid
     */
    public void validateFormat(final String[] parts) {
        if (parts.length != 2) {
            throw new InvalidInputException("Invalid format. Use Row:Column (e.g. 2:2)");
        }
    }

    /**
     * Validates that row and column are within valid range (1-3).
     *
     * @param row the row value (1-based)
     * @param col the column value (1-based)
     * @throws InvalidInputException if values are out of range
     */
    public void validateRange(final int row, final int col) {
        if (row < MIN_POSITION || row > MAX_POSITION ||
            col < MIN_POSITION || col > MAX_POSITION) {
            throw new InvalidInputException(
                String.format(
                    "Row and Column must be between %d and %d. You entered: %d:%d",
                    MIN_POSITION, MAX_POSITION, row, col
                )
            );
        }
    }

    /**
     * Validates that a string can be parsed as an integer.
     *
     * @param value the string value to validate
     * @return the parsed integer
     * @throws InvalidInputException if value is not a valid integer
     */
    public int validateNumeric(final String value) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(
                "Row and Column must be numbers (e.g. 2:2)",
                ex
            );
        }
    }
}


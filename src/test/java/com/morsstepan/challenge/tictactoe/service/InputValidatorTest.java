package com.morsstepan.challenge.tictactoe.service;

import com.morsstepan.challenge.tictactoe.exception.InvalidInputException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for InputValidator - validates individual aspects of user input.
 */
class InputValidatorTest {

    private final InputValidator validator = new InputValidator();

    @Test
    void validateNotEmpty_shouldThrowOnNull() {
        assertThrows(InvalidInputException.class, () -> validator.validateNotEmpty(null));
    }

    @ParameterizedTest
    @ValueSource(strings = { "", "   ", "\t", "\n" })
    void validateNotEmpty_shouldThrowOnBlank(String input) {
        assertThrows(InvalidInputException.class, () -> validator.validateNotEmpty(input));
    }

    @Test
    void validateNotEmpty_shouldPassOnValidInput() {
        assertDoesNotThrow(() -> validator.validateNotEmpty("1:1"));
    }

    @Test
    void validateFormat_shouldPassOnValidFormat() {
        String[] parts = { "1", "1" };
        assertDoesNotThrow(() -> validator.validateFormat(parts));
    }

    @ParameterizedTest
    @ValueSource(ints = { 0, 1, 3, 4 })
    void validateFormat_shouldThrowOnInvalidPartCount(int partCount) {
        String[] parts = new String[partCount];
        assertThrows(InvalidInputException.class, () -> validator.validateFormat(parts));
    }

    @ParameterizedTest
    @CsvSource({
            "1, 1",
            "1, 3",
            "3, 1",
            "3, 3",
            "2, 2"
    })
    void validateRange_shouldPassOnValidRange(int row, int col) {
        assertDoesNotThrow(() -> validator.validateRange(row, col));
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1", // row below range
            "4, 1", // row above range
            "1, 0", // col below range
            "1, 4", // col above range
            "-1, -1", // both negative
            "4, 4" // both above range
    })
    void validateRange_shouldThrowOnOutOfRange(int row, int col) {
        assertThrows(InvalidInputException.class, () -> validator.validateRange(row, col));
    }

    @Test
    void validateRange_shouldThrowWithGenericMessage() {
        InvalidInputException exception = assertThrows(
                InvalidInputException.class,
                () -> validator.validateRange(4, 5));
        assertEquals("The inserted field is not valid. Try again:", exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = { "1", "2", "3", "10", "100" })
    void validateNumeric_shouldParseValidNumbers(String value) {
        int result = validator.validateNumeric(value);
        assertEquals(Integer.parseInt(value), result);
    }

    @Test
    void validateNumeric_shouldTrimWhitespace() {
        int result = validator.validateNumeric("  2  ");
        assertEquals(2, result);
    }

    @ParameterizedTest
    @ValueSource(strings = { "abc", "1.5", "1a", "a1", "1:1" })
    void validateNumeric_shouldThrowOnNonNumeric(String value) {
        assertThrows(InvalidInputException.class, () -> validator.validateNumeric(value));
    }

    @Test
    void validateNumeric_shouldThrowWithHelpfulMessage() {
        InvalidInputException exception = assertThrows(
                InvalidInputException.class,
                () -> validator.validateNumeric("abc"));
        assertTrue(exception.getMessage().contains("numbers"));
    }
}

package com.amplimind.challenge.tictactoe.service;

import com.amplimind.challenge.tictactoe.domain.Position;
import com.amplimind.challenge.tictactoe.exception.InvalidInputException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for InputParser - parses and converts user input to Position.
 */
class InputParserTest {

    private final InputParser parser = new InputParser();

    @Test
    void parsePosition_shouldConvert1BasedTo0Based() {
        Position pos = parser.parsePosition("1:1");

        assertEquals(0, pos.row());
        assertEquals(0, pos.col());
    }

    @ParameterizedTest
    @CsvSource({
        "1:1, 0, 0",  // top-left
        "1:2, 0, 1",  // top-center
        "1:3, 0, 2",  // top-right
        "2:1, 1, 0",  // middle-left
        "2:2, 1, 1",  // center
        "2:3, 1, 2",  // middle-right
        "3:1, 2, 0",  // bottom-left
        "3:2, 2, 1",  // bottom-center
        "3:3, 2, 2"   // bottom-right
    })
    void parsePosition_shouldConvertAllValidPositions(String input, int expectedRow, int expectedCol) {
        Position pos = parser.parsePosition(input);

        assertEquals(expectedRow, pos.row());
        assertEquals(expectedCol, pos.col());
    }

    @Test
    void parsePosition_shouldTrimWhitespace() {
        Position pos = parser.parsePosition("  2 : 2  ");

        assertEquals(1, pos.row());
        assertEquals(1, pos.col());
    }

    @Test
    void parsePosition_shouldThrowOnNullInput() {
        assertThrows(InvalidInputException.class, () -> parser.parsePosition(null));
    }

    @Test
    void parsePosition_shouldThrowOnEmptyInput() {
        assertThrows(InvalidInputException.class, () -> parser.parsePosition(""));
    }

    @Test
    void parsePosition_shouldThrowOnInvalidFormat() {
        assertThrows(InvalidInputException.class, () -> parser.parsePosition("1-1"));
    }

    @Test
    void parsePosition_shouldThrowOnMissingDelimiter() {
        assertThrows(InvalidInputException.class, () -> parser.parsePosition("11"));
    }

    @Test
    void parsePosition_shouldThrowOnNonNumericInput() {
        assertThrows(InvalidInputException.class, () -> parser.parsePosition("a:b"));
    }

    @Test
    void parsePosition_shouldThrowOnOutOfBoundsInput() {
        assertThrows(InvalidInputException.class, () -> parser.parsePosition("4:3"));
    }

    @Test
    void parsePosition_shouldUseInjectedValidator() {
        InputValidator mockValidator = new InputValidator();
        InputParser parserWithValidator = new InputParser(mockValidator);

        Position pos = parserWithValidator.parsePosition("2:2");

        assertEquals(1, pos.row());
        assertEquals(1, pos.col());
    }

    @Test
    void parsePosition_shouldReturnPositionObject() {
        Position pos = parser.parsePosition("1:1");

        assertNotNull(pos);
        assertTrue(pos instanceof Position);
    }
}


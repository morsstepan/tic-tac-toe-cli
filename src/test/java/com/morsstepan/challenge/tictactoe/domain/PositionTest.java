package com.morsstepan.challenge.tictactoe.domain;

import com.morsstepan.challenge.tictactoe.exception.InvalidInputException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PositionTest {

    @ParameterizedTest
    @CsvSource({
            "0, 0",
            "0, 1",
            "0, 2",
            "1, 0",
            "1, 1",
            "1, 2",
            "2, 0",
            "2, 1",
            "2, 2"
    })
    void constructor_shouldAcceptAllValidCoordinates(int row, int col) {
        assertDoesNotThrow(() -> new Position(row, col),
                "Should accept valid position: (" + row + "," + col + ")");
    }

    @Test
    void constructor_shouldReturnValidPosition() {
        final Position position = new Position(1, 1);

        assertEquals(1, position.row());
        assertEquals(1, position.col());
    }

    @Test
    void constructor_shouldThrowWhenRowNegative() {
        assertThrows(InvalidInputException.class, () -> new Position(-1, 0));
    }

    @Test
    void constructor_shouldThrowWhenRowTooHigh() {
        assertThrows(InvalidInputException.class, () -> new Position(3, 0));
    }

    @Test
    void constructor_shouldThrowWhenColNegative() {
        assertThrows(InvalidInputException.class, () -> new Position(0, -1));
    }

    @Test
    void constructor_shouldThrowWhenColTooHigh() {
        assertThrows(InvalidInputException.class, () -> new Position(0, 3));
    }

    @Test
    void constructor_shouldThrowWhenBothOutOfBounds() {
        assertThrows(InvalidInputException.class, () -> new Position(5, 5));
    }

    @Test
    void positionEquality_shouldCompareBothCoordinates() {
        final Position position1 = new Position(0, 0);
        final Position position2 = new Position(0, 0);
        final Position position3 = new Position(0, 1);

        assertEquals(position1, position2, "Same coordinates should be equal");
        assertNotEquals(position1, position3, "Different coordinates should not be equal");
    }

    @Test
    void positionToString_shouldBeReadable() {
        final Position position = new Position(1, 1);

        final String str = position.toString();
        assertTrue(str.contains("1"), "Should include row coordinate");
    }
}

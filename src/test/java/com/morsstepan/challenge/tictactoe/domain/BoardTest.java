package com.morsstepan.challenge.tictactoe.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class BoardTest {

    @Test
    void newBoard_shouldContainNineEmptyCells() {
        final Board board = new Board();
        assertEquals(9, board.emptyCells());
    }

    @Test
    void newBoard_shouldBe3x3() {
        final Board board = new Board();
        assertEquals(3, board.getRows());
        assertEquals(3, board.getCols());
    }

    @Test
    void emptyBoard_shouldReturnBlankForEveryCell() {
        final Board board = new Board();
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                assertEquals(Mark.EMPTY, board.getCell(r, c));
            }
        }
    }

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
    void setCell_shouldPlaceMarkAtAllPositions(int row, int col) {
        final Board board = new Board();

        board.setCell(row, col, Mark.X);

        assertEquals(Mark.X, board.getCell(row, col),
            "Should place X at position (" + row + "," + col + ")");
        assertEquals(8, board.emptyCells(),
            "Should have 8 empty cells after placing 1 mark");
    }

    @ParameterizedTest
    @CsvSource({
        "0, 0, X",
        "0, 1, O",
        "0, 2, X",
        "1, 0, O",
        "1, 1, X",
        "1, 2, O",
        "2, 0, X",
        "2, 1, O",
        "2, 2, X"
    })
    void setCell_shouldPlaceCorrectMarkAtPosition(int row, int col, Mark mark) {
        final Board board = new Board();

        board.setCell(row, col, mark);

        assertEquals(mark, board.getCell(row, col));
    }

    @ParameterizedTest
    @CsvSource({
        "0, 0",
        "1, 1",
        "2, 2"
    })
    void isCellEmpty_shouldReturnTrueForEmptyCells(int row, int col) {
        final Board board = new Board();

        assertTrue(board.isCellEmpty(row, col),
            "Cell (" + row + "," + col + ") should be empty");
    }

    @ParameterizedTest
    @CsvSource({
        "0, 0",
        "1, 1",
        "2, 2"
    })
    void isCellEmpty_shouldReturnFalseAfterPlacingMark(int row, int col) {
        final Board board = new Board();
        board.setCell(row, col, Mark.X);

        assertFalse(board.isCellEmpty(row, col),
            "Cell (" + row + "," + col + ") should not be empty after placing mark");
    }
}

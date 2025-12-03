package com.morsstepan.challenge.tictactoe.ui;

import com.morsstepan.challenge.tictactoe.domain.Board;
import com.morsstepan.challenge.tictactoe.domain.Mark;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConsoleBoardBuilderTest {

    @Test
    void buildsEmptyBoardWithProperFormatting() {
        final Board board = new Board();
        final ConsoleBoardBuilder builder = new ConsoleBoardBuilder();

        final String builded = builder.build(board);

        final String expected = "   |   |   " + System.lineSeparator() +
                "-----------" + System.lineSeparator() +
                "   |   |   " + System.lineSeparator() +
                "-----------" + System.lineSeparator() +
                "   |   |   " + System.lineSeparator();

        assertEquals(expected, builded);
    }

    @Test
    void buildsFullBoardCorrectly() {
        final Board board = new Board();
        board.setCell(0, 0, Mark.X);
        board.setCell(0, 1, Mark.O);
        board.setCell(0, 2, Mark.X);
        board.setCell(1, 0, Mark.O);
        board.setCell(1, 1, Mark.X);
        board.setCell(1, 2, Mark.O);
        board.setCell(2, 0, Mark.X);
        board.setCell(2, 1, Mark.O);
        board.setCell(2, 2, Mark.X);
        final ConsoleBoardBuilder builder = new ConsoleBoardBuilder();

        final String builded = builder.build(board);

        final String expected = " X | O | X " + System.lineSeparator() +
                "-----------" + System.lineSeparator() +
                " O | X | O " + System.lineSeparator() +
                "-----------" + System.lineSeparator() +
                " X | O | X " + System.lineSeparator();

        assertEquals(expected, builded);
    }

    @ParameterizedTest
    @ValueSource(ints = { 1, 2, 3, 4, 5, 6 })
    void shouldFormatBoardConsistentlyWithVaryingMarks(int markCount) {
        final Board board = new Board();
        Mark mark = Mark.X;
        for (int i = 0; i < markCount; i++) {
            board.setCell(i / 3, i % 3, mark);
            mark = (mark == Mark.X) ? Mark.O : Mark.X;
        }
        final ConsoleBoardBuilder builder = new ConsoleBoardBuilder();

        final String rendered = builder.build(board);

        assertTrue(rendered.contains("-----------"), "Should contain row separators");
        assertTrue(rendered.contains("|"), "Should contain column separators");

        final String[] lines = rendered.split(System.lineSeparator());
        assertEquals(5, lines.length, "Should have exactly 5 lines");

        assertEquals("-----------", lines[1], "Line 2 should be separator");
        assertEquals("-----------", lines[3], "Line 4 should be separator");

        int markTotal = 0;
        for (char c : rendered.toCharArray()) {
            if (c == 'X' || c == 'O') {
                markTotal++;
            }
        }
        assertEquals(markCount, markTotal, "Should display exactly " + markCount + " marks");
    }

    @Test
    void shouldMaintainConsistentCellSpacing() {
        final Board board = new Board();
        board.setCell(0, 0, Mark.X);
        board.setCell(0, 1, Mark.O);
        board.setCell(0, 2, Mark.X);
        final ConsoleBoardBuilder builder = new ConsoleBoardBuilder();

        final String rendered = builder.build(board);
        final String[] lines = rendered.split(System.lineSeparator());
        final String firstRow = lines[0];

        assertEquals(11, firstRow.length(), "First row should have consistent length");

        int separatorCount = 0;
        for (char c : firstRow.toCharArray()) {
            if (c == '|') {
                separatorCount++;
            }
        }
        assertEquals(2, separatorCount, "Each row should have exactly 2 column separators");
    }
}

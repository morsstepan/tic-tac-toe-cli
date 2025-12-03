package com.morsstepan.challenge.tictactoe.ui;

import com.morsstepan.challenge.tictactoe.domain.Board;
import com.morsstepan.challenge.tictactoe.domain.Mark;
import com.morsstepan.challenge.tictactoe.service.StatsTracker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConsoleUITest {

    private ConsoleUI ui;
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        ui = new ConsoleUI();
        outputStream = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void displayBoard_shouldPrintEmptyBoard() {
        final Board board = new Board();

        ui.displayBoard(board);

        final String output = outputStream.toString();
        assertTrue(output.contains("   |   |   "), "Should display empty cells");
        assertTrue(output.contains("-----------"), "Should display row separators");
        assertTrue(output.startsWith(System.lineSeparator()), "Should start with newline");
        assertTrue(output.endsWith(System.lineSeparator()), "Should end with newline");

        // Exactly 2 separators
        int separatorCount = 0;
        for (String line : output.split(System.lineSeparator())) {
            if (line.contains("-----------")) {
                separatorCount++;
            }
        }
        assertEquals(2, separatorCount, "Should have exactly 2 row separators");
    }

    @Test
    void displayBoard_fullBoard_shouldShowAllMarks() {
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

        ui.displayBoard(board);

        final String output = outputStream.toString();
        int xCount = 0;
        int oCount = 0;

        for (char c : output.toCharArray()) {
            if (c == 'X') {
                xCount++;
            }
            if (c == 'O') {
                oCount++;
            }
        }

        assertEquals(5, xCount, "Should display 5 X marks");
        assertEquals(4, oCount, "Should display 4 O marks");
    }

    @ParameterizedTest
    @ValueSource(ints = { 1, 2, 3, 4, 5 })
    void displayBoard_shouldDisplayMultipleMarks(int markCount) {
        final Board board = new Board();
        Mark mark = Mark.X;
        for (int i = 0; i < markCount; i++) {
            int row = i / 3;
            int col = i % 3;
            board.setCell(row, col, mark);
            mark = (mark == Mark.X) ? Mark.O : Mark.X;
        }

        ui.displayBoard(board);

        final String output = outputStream.toString();
        int totalMarks = 0;
        for (char c : output.toCharArray()) {
            if (c == 'X' || c == 'O') {
                totalMarks++;
            }
        }
        assertEquals(markCount, totalMarks, "Should display " + markCount + " marks");
    }

    @Test
    void displayBoard_shouldFormatMarkWithSpaces() {
        final Board board = new Board();
        board.setCell(1, 1, Mark.X);

        ui.displayBoard(board);

        final String output = outputStream.toString();
        assertTrue(output.contains(" X "), "Should format mark with spaces around it");
    }

    @Test
    void displayWinner_shouldShowWinnerMessage() {
        ui.displayWinner(Mark.X);

        final String output = outputStream.toString();
        assertTrue(output.contains("X won"), "Should display winner message");
    }

    @Test
    void displayWinner_shouldWorkForBothMarks() {
        ui.displayWinner(Mark.X);
        outputStream.reset();
        ui.displayWinner(Mark.O);

        final String output = outputStream.toString();
        assertTrue(output.contains("O won"), "Should display O as winner");
    }

    @Test
    void displayDraw_shouldShowDrawMessage() {
        ui.displayDraw();

        final String output = outputStream.toString();
        assertTrue(output.contains("It is a draw."), "Should display draw message");
    }

    @Test
    void displayError_shouldPrefixWithErrorIndicator() {
        ui.displayError("Test error");

        final String output = outputStream.toString();
        assertTrue(output.contains("Error!"), "Should prefix with Error!");
        assertTrue(output.contains("Test error"), "Should include error message");
    }

    @Test
    void displayPrompt_shouldPromptForInputForX() {
        ui.displayPrompt(Mark.X);

        final String output = outputStream.toString();
        assertTrue(output.contains("X: Please enter the position of your mark"), "Should prompt for position");
        assertTrue(output.contains("Row:Column"), "Should show expected format");
    }

    @Test
    void displayPrompt_shouldPromptForInput() {
        ui.displayPrompt(Mark.X);

        final String output = outputStream.toString();
        assertTrue(output.contains("X:"), "Should show current player");
        assertTrue(output.contains("enter the position"), "Should prompt for position");
        assertTrue(output.contains("Row:Column"), "Should show expected format");
    }

    @Test
    void displayStats_shouldShowBothWinCounts() {
        final StatsTracker stats = new StatsTracker();
        stats.recordWin(Mark.X);
        stats.recordWin(Mark.X);
        stats.recordWin(Mark.O);

        ui.displayStats(stats);

        final String output = outputStream.toString();
        assertTrue(output.contains("Stats"), "Should show stats header");
        assertTrue(output.contains("X wins: 2"), "Should show X wins");
        assertTrue(output.contains("O wins: 1"), "Should show O wins");
        assertTrue(output.contains("Press enter"), "Should prompt to continue");
    }

    @Test
    void displayStats_shouldWorkWithZeroWins() {
        final StatsTracker stats = new StatsTracker();

        ui.displayStats(stats);

        final String output = outputStream.toString();
        assertTrue(output.contains("X wins: 0"), "Should show 0 X wins");
        assertTrue(output.contains("O wins: 0"), "Should show 0 O wins");
    }

    @Test
    void clearScreen_shouldNotThrowException() {
        assertDoesNotThrow(() -> ui.clearScreen(),
                "clearScreen should handle all platforms gracefully");
    }
}

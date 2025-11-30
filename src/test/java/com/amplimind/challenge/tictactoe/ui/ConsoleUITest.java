package com.amplimind.challenge.tictactoe.ui;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Mark;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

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
        board.setCell(0, 0, 'X');
        board.setCell(0, 1, 'O');
        board.setCell(0, 2, 'X');
        board.setCell(1, 0, 'O');
        board.setCell(1, 1, 'X');
        board.setCell(1, 2, 'O');
        board.setCell(2, 0, 'X');
        board.setCell(2, 1, 'O');
        board.setCell(2, 2, 'X');

        ui.displayBoard(board);

        final String output = outputStream.toString();
        int xCount = 0;
        int oCount = 0;

        for (char c : output.toCharArray()) {
            if (c == 'X')
                xCount++;
            if (c == 'O')
                oCount++;
        }

        assertEquals(5, xCount, "Should display 5 X marks");
        assertEquals(4, oCount, "Should display 4 O marks");
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5})
    void displayBoard_shouldDisplayMultipleMarks(int markCount) {
        final Board board = new Board();
        char mark = 'X';
        for (int i = 0; i < markCount; i++) {
            int row = i / 3;
            int col = i % 3;
            board.setCell(row, col, mark);
            mark = (mark == 'X') ? 'O' : 'X';
        }

        ui.displayBoard(board);

        final String output = outputStream.toString();
        int totalMarks = 0;
        for (char c : output.toCharArray()) {
            if (c == 'X' || c == 'O')
                totalMarks++;
        }
        assertEquals(markCount, totalMarks, "Should display " + markCount + " marks");
    }

    @Test
    void displayBoard_shouldFormatMarkWithSpaces() {
        final Board board = new Board();
        board.setCell(1, 1, 'X');

        ui.displayBoard(board);

        final String output = outputStream.toString();
        assertTrue(output.contains(" X "), "Should format mark with spaces around it");
    }

    @Test
    void displayWinner_shouldShowWinnerMessage() {
        ui.displayWinner(Mark.X);

        final String output = outputStream.toString();
        assertTrue(output.contains("X won"), "Should display winner message");
        assertTrue(output.contains("Press enter"), "Should prompt for new round");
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
        assertTrue(output.contains("Draw"), "Should display draw message");
        assertTrue(output.contains("Press enter"), "Should prompt for new round");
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
    void displayPrompt_shouldPromptForInputForO() {
        ui.displayPrompt(Mark.O);

        final String output = outputStream.toString();
        assertTrue(output.contains("O: Please enter the position of your mark"), "Should prompt for position");
        assertTrue(output.contains("Row:Column"), "Should show expected format");
    }
}




package com.morsstepan.challenge.tictactoe.service;

import com.morsstepan.challenge.tictactoe.domain.Board;
import com.morsstepan.challenge.tictactoe.domain.Mark;
import com.morsstepan.challenge.tictactoe.game.GameLoop;
import com.morsstepan.challenge.tictactoe.ui.ConsoleUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameLoopIntegrationTest {

    private Board board;
    private ConsoleUI ui;
    private InputParser inputParser;
    private GameService gameService;
    private WinChecker winChecker;
    private StatsTracker statsTracker;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        board = new Board();
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        ui = new ConsoleUI();
        inputParser = new InputParser();
        gameService = new GameService();
        winChecker = new WinChecker();
        statsTracker = new StatsTracker();
    }

    @Test
    void shouldPlayFullGameXWins() {
        // X: 1:1, 1:2, 1:3
        // O: 2:1, 2:2
        final String input = "1:1\n2:1\n1:2\n2:2\n1:3\n";
        final Scanner scanner = new Scanner(input);

        final GameLoop gameLoop = new GameLoop(
            board, ui, inputParser, gameService, winChecker, statsTracker, scanner, Mark.X);

        final Mark loser = gameLoop.playRound();

        assertEquals(Mark.O, loser, "O should be the loser");
        assertEquals(1, statsTracker.getXWins());
        assertEquals(0, statsTracker.getOWins());
        assertTrue(winChecker.hasWon(board, Mark.X));
    }

    @Test
    void shouldPlayFullGameOWins() {
        // X: 1:1, 1:2, 2:3
        // O: 3:1, 3:2, 3:3
        final String input = "1:1\n3:1\n1:2\n3:2\n2:3\n3:3\n";
        final Scanner scanner = new Scanner(input);

        final GameLoop gameLoop = new GameLoop(
            board, ui, inputParser, gameService, winChecker, statsTracker, scanner, Mark.X);

        final Mark loser = gameLoop.playRound();

        assertEquals(Mark.X, loser, "X should be the loser");
        assertEquals(0, statsTracker.getXWins());
        assertEquals(1, statsTracker.getOWins());
        assertTrue(winChecker.hasWon(board, Mark.O));
    }

    @Test
    void shouldHandleDraw() {
        // Draw
        // X O X
        // X O X
        // O X O
        // 1:1 (X), 1:2 (O), 1:3 (X)
        // 2:1 (O), 2:3 (X), 2:2 (O)
        // 3:2 (X), 3:1 (O), 3:3 (X)

        final String input = "1:1\n1:2\n1:3\n2:2\n2:1\n2:3\n3:2\n3:1\n3:3\n";
        final Scanner scanner = new Scanner(input);

        final GameLoop gameLoop = new GameLoop(
            board, ui, inputParser, gameService, winChecker, statsTracker, scanner, Mark.X);

        final Mark loser = gameLoop.playRound();

        assertEquals(Mark.EMPTY, loser, "Should return EMPTY enum for draw");
        assertEquals(0, statsTracker.getXWins());
        assertEquals(0, statsTracker.getOWins());
        assertTrue(board.isFull());
    }

    @Test
    void shouldHandleInvalidInputAndContinue() {
        final String input = "24fds:invalid\n4:4\n1:1\n1:2\ne\n";
        final Scanner scanner = new Scanner(input);

        final GameLoop gameLoop = new GameLoop(
            board, ui, inputParser, gameService, winChecker, statsTracker, scanner, Mark.X);

        final Mark loser = gameLoop.playRound();

        assertEquals(Mark.EMPTY, loser);
        assertTrue(gameLoop.shouldExit());
        assertEquals(Mark.X, board.getCell(0, 0));
        assertEquals(Mark.O, board.getCell(0, 1));
    }

    @Test
    void shouldHandleOccupiedCellAndContinue() {
        // X plays 1:1
        // O tries 1:1 (occupied), then plays 1:2
        // X plays 2:1
        // O plays 2:2
        // X plays 3:1 (wins)
        final String input = "1:1\n1:1\n1:2\n2:1\n2:2\n3:1\n";
        final Scanner scanner = new Scanner(input);

        final GameLoop gameLoop = new GameLoop(
            board, ui, inputParser, gameService, winChecker, statsTracker, scanner, Mark.X);

        final Mark loser = gameLoop.playRound();

        assertEquals(Mark.O, loser, "O should be the loser");
        assertTrue(winChecker.hasWon(board, Mark.X));

        final String output = outputStream.toString();
        assertTrue(output.contains("The inserted field is not valid"), "Should show error for occupied cell");
    }

    @Test
    void shouldShowStatsAndContinue() {
        final String input = "p\n1:1\ne\n";
        final Scanner scanner = new Scanner(input);

        final GameLoop gameLoop = new GameLoop(
            board, ui, inputParser, gameService, winChecker, statsTracker, scanner, Mark.X);

        gameLoop.playRound();

        final String output = outputStream.toString();
        assertTrue(output.contains("Stats:"), "Output should contain stats");
        assertEquals(Mark.X, board.getCell(0, 0));
    }
}

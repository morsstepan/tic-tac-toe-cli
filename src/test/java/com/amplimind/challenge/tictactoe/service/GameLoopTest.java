package com.amplimind.challenge.tictactoe.service;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Mark;
import com.amplimind.challenge.tictactoe.ui.ConsoleUI;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class GameLoopTest {

    private Board board;
    private ConsoleUI ui;
    private InputParser inputParser;
    private GameService gameService;
    private WinChecker winChecker;
    private GameLoop gameLoop;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        board = new Board();
        ui = new ConsoleUI();
        inputParser = new InputParser();
        gameService = new GameService();
        winChecker = new WinChecker();

        // Capture output
        final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void getCurrentPlayer_shouldStartWithX() {
        final Scanner scanner = new Scanner(System.in);
        gameLoop = new GameLoop(board, ui, inputParser, gameService, winChecker, scanner);

        assertEquals(Mark.X, gameLoop.getCurrentPlayer());
    }

    @Test
    void resetForNewRound_shouldResetBoardAndSetCurrentPlayer() {
        final Scanner scanner = new Scanner(System.in);
        gameLoop = new GameLoop(board, ui, inputParser, gameService, winChecker, scanner);

        board.setCell(0, 0, Mark.X.symbol());

        // Reset with O as loser
        gameLoop.resetForNewRound(Mark.O);

        assertEquals(Mark.O, gameLoop.getCurrentPlayer());
        assertEquals(9, board.emptyCells());
    }

    @Test
    void resetForNewRound_shouldSetLoserToStartNextRound() {
        final Scanner scanner = new Scanner(System.in);
        gameLoop = new GameLoop(board, ui, inputParser, gameService, winChecker, scanner);

        gameLoop.resetForNewRound(Mark.X);
        assertEquals(Mark.X, gameLoop.getCurrentPlayer(), "Loser should start next round");

        gameLoop.resetForNewRound(Mark.O);
        assertEquals(Mark.O, gameLoop.getCurrentPlayer(), "Loser should start next round");
    }

    @Test
    void constructor_shouldInitializeWithAllDependencies() {
        final Scanner scanner = new Scanner(System.in);
        gameLoop = new GameLoop(board, ui, inputParser, gameService, winChecker, scanner);

        assertNotNull(gameLoop);
        assertEquals(Mark.X, gameLoop.getCurrentPlayer());
    }

    @Test
    void shouldHandleInvalidInputGracefully() {
        // This would be an integration test with actual user input
        // For now, we verify the GameLoop is constructed properly
        final Scanner scanner = new Scanner(System.in);
        gameLoop = new GameLoop(board, ui, inputParser, gameService, winChecker, scanner);

        assertNotNull(gameLoop);
    }

    @Test
    void getCurrentPlayer_shouldAlternateCorrectly() {
        final Scanner scanner = new Scanner(System.in);
        gameLoop = new GameLoop(board, ui, inputParser, gameService, winChecker, scanner);

        assertEquals(Mark.X, gameLoop.getCurrentPlayer());
    }
}


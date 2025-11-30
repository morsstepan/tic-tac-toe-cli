package com.amplimind.challenge.tictactoe.service;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Mark;
import com.amplimind.challenge.tictactoe.ui.ConsoleUI;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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

    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        board = new Board();
        ui = new ConsoleUI();
        inputParser = new InputParser();
        gameService = new GameService();
        winChecker = new WinChecker();
        originalOut = System.out;

        final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    private GameLoop newGameLoop(Scanner scanner, Mark startingPlayer) {
        return new GameLoop(board, ui, inputParser, gameService, winChecker, scanner, startingPlayer);
    }

    @Test
    void constructor_shouldInitializeWithStartingPlayer_X() {
        final Scanner scanner = new Scanner(System.in);
        final GameLoop gameLoop = newGameLoop(scanner, Mark.X);

        assertNotNull(gameLoop);
        assertEquals(Mark.X, gameLoop.getCurrentPlayer(), "Starting player should be X");
    }

    @Test
    void constructor_shouldInitializeWithStartingPlayer_O() {
        final Scanner scanner = new Scanner(System.in);
        final GameLoop gameLoop = newGameLoop(scanner, Mark.O);

        assertNotNull(gameLoop);
        assertEquals(Mark.O, gameLoop.getCurrentPlayer(), "Starting player should be O");
    }

    @Test
    void constructor_shouldAcceptCustomScanner() {
        final Scanner scanner = new Scanner(System.in);
        final GameLoop gameLoop = newGameLoop(scanner, Mark.X);

        assertNotNull(gameLoop, "GameLoop should be constructed with all dependencies");
        assertEquals(Mark.X, gameLoop.getCurrentPlayer());
    }
}

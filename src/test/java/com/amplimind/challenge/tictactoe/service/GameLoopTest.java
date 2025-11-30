package com.amplimind.challenge.tictactoe.service;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Player;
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
    private StatsTracker statsTracker;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        board = new Board();
        ui = new ConsoleUI();
        inputParser = new InputParser();
        gameService = new GameService();
        winChecker = new WinChecker();
        statsTracker = new StatsTracker();
        originalOut = System.out;

        final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    private GameLoop newGameLoop(final Scanner scanner, final Player startingPlayer) {
        return new GameLoop(board, ui, inputParser, gameService, winChecker, statsTracker, scanner, startingPlayer);
    }

    @Test
    void constructor_shouldInitializeWithStartingPlayer_X() {
        final Scanner scanner = new Scanner(System.in);
        final GameLoop gameLoop = newGameLoop(scanner, Player.X);

        assertNotNull(gameLoop);
        assertEquals(Player.X, gameLoop.getCurrentPlayer(), "Starting player should be X");
    }

    @Test
    void constructor_shouldInitializeWithStartingPlayer_O() {
        final Scanner scanner = new Scanner(System.in);
        final GameLoop gameLoop = newGameLoop(scanner, Player.O);

        assertNotNull(gameLoop);
        assertEquals(Player.O, gameLoop.getCurrentPlayer(), "Starting player should be O");
    }

    @Test
    void constructor_shouldAcceptCustomScanner() {
        final Scanner scanner = new Scanner(System.in);
        final GameLoop gameLoop = newGameLoop(scanner, Player.X);

        assertNotNull(gameLoop, "GameLoop should be constructed with all dependencies");
        assertEquals(Player.X, gameLoop.getCurrentPlayer());
    }
}

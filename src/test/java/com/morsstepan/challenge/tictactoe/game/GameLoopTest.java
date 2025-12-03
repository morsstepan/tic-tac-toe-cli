package com.morsstepan.challenge.tictactoe.game;

import com.morsstepan.challenge.tictactoe.domain.Board;
import com.morsstepan.challenge.tictactoe.domain.Mark;
import com.morsstepan.challenge.tictactoe.service.GameService;
import com.morsstepan.challenge.tictactoe.service.InputParser;
import com.morsstepan.challenge.tictactoe.service.StatsTracker;
import com.morsstepan.challenge.tictactoe.service.WinChecker;
import com.morsstepan.challenge.tictactoe.ui.ConsoleUI;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

    private GameLoop newGameLoop(final Scanner scanner) {
        return new GameLoop(board, ui, inputParser, gameService, winChecker, statsTracker, scanner, Mark.X);
    }

    @Test
    void constructor_shouldAcceptCustomScanner() {
        final Scanner scanner = new Scanner(System.in);
        final GameLoop gameLoop = newGameLoop(scanner);

        assertNotNull(gameLoop, "GameLoop should be constructed with all dependencies");
    }

    @Test
    void shouldExit_shouldReturnFalseInitially() {
        final Scanner scanner = new Scanner(System.in);
        final GameLoop gameLoop = newGameLoop(scanner);

        assertFalse(gameLoop.shouldExit(), "shouldExit should be false initially");
    }

    @Test
    void playRound_shouldSetShouldExitTrue_whenUserEntersE() {
        final Scanner scanner = new Scanner("e\n");
        final GameLoop gameLoop = newGameLoop(scanner);

        gameLoop.playRound();

        assertTrue(gameLoop.shouldExit(), "shouldExit should be true after entering 'e'");
    }
}

package com.morsstepan.challenge.tictactoe.game;

import com.morsstepan.challenge.tictactoe.domain.Board;
import com.morsstepan.challenge.tictactoe.service.GameService;
import com.morsstepan.challenge.tictactoe.service.InputParser;
import com.morsstepan.challenge.tictactoe.service.StatsTracker;
import com.morsstepan.challenge.tictactoe.service.WinChecker;
import com.morsstepan.challenge.tictactoe.ui.ConsoleUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertTrue;

class GameRunnerTest {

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
    void shouldRunAndExitImmediately() {
        final String input = "e\n";
        final Scanner scanner = new Scanner(input);

        final GameRunner runner = new GameRunner(
            board, ui, inputParser, gameService, winChecker, statsTracker, scanner);

        runner.run();

        String output = outputStream.toString();
        assertTrue(output.contains("Welcome to Tic-Tac-Toe CLI"));
        assertTrue(output.contains("Thanks for playing!"));
    }

    @Test
    void shouldPlayOneRoundAndExit() {
        final String input = "1:1\n2:1\n1:2\n2:2\n1:3\ne\n";
        final Scanner scanner = new Scanner(input);

        final GameRunner runner = new GameRunner(
            board, ui, inputParser, gameService, winChecker, statsTracker, scanner);

        runner.run();

        String output = outputStream.toString();
        assertTrue(output.contains("X won"));
        assertTrue(output.contains("Thanks for playing!"));
    }

    @Test
    void shouldPlayTwoRounds() {
        final String input = "1:1\n2:1\n1:2\n2:2\n1:3\n\ne\n";
        final Scanner scanner = new Scanner(input);

        final GameRunner runner = new GameRunner(
            board, ui, inputParser, gameService, winChecker, statsTracker, scanner);

        runner.run();

        final String output = outputStream.toString();
        assertTrue(output.contains("X won"));
        assertTrue(output.contains("Starting the new round..."));
    }

    @Test
    void shouldShowStatsAndThenExit() {
        final String input = "1:1\n2:1\n1:2\n2:2\n1:3\np\ne\n";
        final Scanner scanner = new Scanner(input);

        final GameRunner runner = new GameRunner(
            board, ui, inputParser, gameService, winChecker, statsTracker, scanner);

        runner.run();

        final String output = outputStream.toString();
        assertTrue(output.contains("X won"));
        assertTrue(output.contains("X wins: 1"));
        assertTrue(output.contains("O wins: 0"));
        assertTrue(output.contains("Thanks for playing!"));
    }

    @Test
    void shouldPlayOneRoundAndNotContinue() {
        final String input = "1:1\n2:1\n1:2\n2:2\n1:3\ne\n";
        final Scanner scanner = new Scanner(input);

        final GameRunner runner = new GameRunner(
            board, ui, inputParser, gameService, winChecker, statsTracker, scanner);

        runner.run();

        final String output = outputStream.toString();
        assertTrue(output.contains("X won"));
        assertTrue(output.contains("Thanks for playing!"));
    }
}

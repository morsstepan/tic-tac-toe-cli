package com.morsstepan.challenge.tictactoe.game;

import com.morsstepan.challenge.tictactoe.domain.Board;
import com.morsstepan.challenge.tictactoe.domain.Mark;
import com.morsstepan.challenge.tictactoe.service.GameService;
import com.morsstepan.challenge.tictactoe.service.InputParser;
import com.morsstepan.challenge.tictactoe.service.StatsTracker;
import com.morsstepan.challenge.tictactoe.service.WinChecker;
import com.morsstepan.challenge.tictactoe.ui.ConsoleUI;

import java.util.Scanner;

/* *
 * The main runner that manages multiple rounds of the game.
 */
public class GameRunner {

    private final Board board;
    private final ConsoleUI ui;
    private final InputParser inputParser;
    private final GameService gameService;
    private final WinChecker winChecker;
    private final StatsTracker statsTracker;
    private final Scanner scanner;

    public GameRunner(Board board,
            ConsoleUI ui,
            InputParser inputParser,
            GameService gameService,
            WinChecker winChecker,
            StatsTracker statsTracker,
            Scanner scanner) {
        this.board = board;
        this.ui = ui;
        this.inputParser = inputParser;
        this.gameService = gameService;
        this.winChecker = winChecker;
        this.statsTracker = statsTracker;
        this.scanner = scanner;
    }

    public void run() {
        ui.displayMessage("Welcome to Tic-Tac-Toe CLI");
        ui.displayMessage("(Press 'p' anytime to see stats, 'e' to exit)");

        Mark nextStarter = Mark.X;
        boolean continueGame = true;

        while (continueGame) {
            final GameLoop gameLoop = new GameLoop(
                    board, ui, inputParser, gameService, winChecker, statsTracker, scanner, nextStarter);

            final Mark loser = gameLoop.playRound();

            if (gameLoop.shouldExit()) {
                break;
            }

            continueGame = promptForNextRound();

            if (continueGame) {
                board.reset();
                nextStarter = (loser != Mark.EMPTY) ? loser : Mark.X;
            }
        }

        ui.displayMessage("Thanks for playing!");
    }

    /**
     * Prompts user to press Enter to continue or allows special commands.
     * Returns true if user wants to play again, false to exit.
     */
    private boolean promptForNextRound() {
        while (true) {
            ui.displayMessage("Press enter to start a new round (or 'p' for stats, 'e' to exit): ");
            final String input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("p")) {
                ui.displayStats(statsTracker);
                continue;
            }

            return !input.equals("e");
        }
    }
}

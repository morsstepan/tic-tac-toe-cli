package com.morsstepan.challenge.tictactoe.game;

import com.morsstepan.challenge.tictactoe.domain.Board;
import com.morsstepan.challenge.tictactoe.domain.Mark;
import com.morsstepan.challenge.tictactoe.domain.Position;
import com.morsstepan.challenge.tictactoe.exception.InvalidInputException;
import com.morsstepan.challenge.tictactoe.service.GameService;
import com.morsstepan.challenge.tictactoe.service.InputParser;
import com.morsstepan.challenge.tictactoe.service.StatsTracker;
import com.morsstepan.challenge.tictactoe.service.WinChecker;
import com.morsstepan.challenge.tictactoe.ui.ConsoleUI;

import java.util.Scanner;

/**
 * The main loop for a single round of game.
 */
public class GameLoop {
    private final Board board;
    private final ConsoleUI ui;
    private final InputParser inputParser;
    private final GameService gameService;
    private final WinChecker winChecker;
    private final StatsTracker statsTracker;
    private final Scanner scanner;

    private Mark currentMark;
    private boolean shouldExit = false;

    public GameLoop(
        final Board board,
        final ConsoleUI ui,
        final InputParser inputParser,
        final GameService gameService,
        final WinChecker winChecker,
        final StatsTracker statsTracker,
        final Scanner scanner,
        final Mark startingMark) {
        this.board = board;
        this.ui = ui;
        this.inputParser = inputParser;
        this.gameService = gameService;
        this.winChecker = winChecker;
        this.statsTracker = statsTracker;
        this.scanner = scanner;
        this.currentMark = startingMark;
    }

    /**
     * Plays a single round of the game until someone wins or it's a draw.
     */
    public Mark playRound() {
        ui.clearScreen();
        ui.displayMessage("Starting the new round...");
        ui.displayBoard(board);

        while (true) {
            final Mark moveMark = getPlayerMove();

            if (shouldExit) {
                return Mark.EMPTY;
            }

            if (winChecker.hasWon(board, moveMark)) {
                ui.displayBoard(board);
                ui.displayWinner(moveMark);
                statsTracker.recordWin(moveMark);
                return moveMark.opponent();
            }

            if (board.isFull()) {
                ui.displayBoard(board);
                ui.displayDraw();
                return Mark.EMPTY;
            }

            currentMark = currentMark.opponent();
        }
    }

    public boolean shouldExit() {
        return shouldExit;
    }

    /**
     * Gets a valid move from the current player, retrying on invalid input.
     */
    private Mark getPlayerMove() {
        while (true) {
            ui.displayMessage(currentMark.mark() + "'s turn");
            ui.displayPrompt(currentMark);

            try {
                final String userInput = scanner.nextLine().trim().toLowerCase();

                if (userInput.equals("p")) {
                    ui.displayStats(statsTracker);
                    continue;
                }

                if (userInput.equals("e")) {
                    shouldExit = true;
                    return Mark.EMPTY;
                }

                final Position position = inputParser.parsePosition(userInput);
                gameService.placeMark(board, position, currentMark);
                ui.clearScreen();
                ui.displayBoard(board);
                return currentMark;

            } catch (InvalidInputException e) {
                ui.displayError(e.getMessage());
            }
        }
    }
}

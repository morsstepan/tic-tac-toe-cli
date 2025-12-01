package com.amplimind.challenge.tictactoe.game;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Player;
import com.amplimind.challenge.tictactoe.domain.Position;
import com.amplimind.challenge.tictactoe.exception.InvalidInputException;
import com.amplimind.challenge.tictactoe.service.GameService;
import com.amplimind.challenge.tictactoe.service.InputParser;
import com.amplimind.challenge.tictactoe.service.StatsTracker;
import com.amplimind.challenge.tictactoe.service.WinChecker;
import com.amplimind.challenge.tictactoe.ui.ConsoleUI;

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

    private Player currentPlayer;
    private boolean shouldExit = false;

    public GameLoop(
        final Board board,
        final ConsoleUI ui,
        final InputParser inputParser,
        final GameService gameService,
        final WinChecker winChecker,
        final StatsTracker statsTracker,
        final Scanner scanner,
        final Player startingPlayer) {
        this.board = board;
        this.ui = ui;
        this.inputParser = inputParser;
        this.gameService = gameService;
        this.winChecker = winChecker;
        this.statsTracker = statsTracker;
        this.scanner = scanner;
        this.currentPlayer = startingPlayer;
    }

    /**
     * Plays a single round of the game until someone wins or it's a draw.
     */
    public Player playRound() {
        ui.clearScreen();
        ui.displayMessage("Starting the new round...");
        ui.displayBoard(board);

        while (true) {
            final Player movePlayer = getPlayerMove();

            if (shouldExit) {
                return Player.EMPTY;
            }

            if (winChecker.hasWon(board, movePlayer)) {
                ui.displayBoard(board);
                ui.displayWinner(movePlayer);
                statsTracker.recordWin(movePlayer);
                return movePlayer.opponent();
            }

            if (board.isFull()) {
                ui.displayBoard(board);
                ui.displayDraw();
                return Player.EMPTY;
            }

            currentPlayer = currentPlayer.opponent();
        }
    }

    public boolean shouldExit() {
        return shouldExit;
    }

    /**
     * Gets a valid move from the current player, retrying on invalid input.
     */
    private Player getPlayerMove() {
        while (true) {
            ui.displayMessage(currentPlayer.mark() + "'s turn");
            ui.displayPrompt(currentPlayer);

            try {
                final String userInput = scanner.nextLine().trim().toLowerCase();

                if (userInput.equals("p")) {
                    ui.displayStats(statsTracker);
                    continue;
                }

                if (userInput.equals("e")) {
                    shouldExit = true;
                    return Player.EMPTY;
                }

                final Position position = inputParser.parsePosition(userInput);
                gameService.placeMark(board, position, currentPlayer);
                ui.clearScreen();
                ui.displayBoard(board);
                return currentPlayer;

            } catch (InvalidInputException e) {
                ui.displayError(e.getMessage());
            }
        }
    }
}

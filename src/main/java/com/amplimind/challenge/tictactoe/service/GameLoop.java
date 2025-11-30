package com.amplimind.challenge.tictactoe.service;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Player;
import com.amplimind.challenge.tictactoe.domain.Position;
import com.amplimind.challenge.tictactoe.exception.InvalidInputException;
import com.amplimind.challenge.tictactoe.ui.ConsoleUI;

import java.util.Scanner;

public class GameLoop {

    private final Board board;
    private final ConsoleUI ui;
    private final InputParser inputParser;
    private final GameService gameService;
    private final WinChecker winChecker;
    private final StatsTracker statsTracker;
    private final Scanner scanner;

    private Player currentPlayer;

    public GameLoop(Board board,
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
     * Runs a single round of the game until someone wins or it's a draw.
     * Returns the Mark of the player who lost (for next round starting preference).
     * For a draw, returns null.
     */
    public Player playRound() {
        ui.clearScreen();
        ui.displayMessage("Starting new round!");
        ui.displayBoard(board);

        while (true) {
            final Player movePlayer = getPlayerMove();

            if (winChecker.hasWon(board, movePlayer)) {
                ui.displayBoard(board);
                ui.displayWinner(movePlayer);
                statsTracker.recordWin(movePlayer);
                waitForNewRound();
                // loser is the opposite mark
                return movePlayer == Player.X ? Player.O : Player.X;
            }

            if (board.isFull()) {
                ui.displayBoard(board);
                ui.displayDraw();
                waitForNewRound();
                // draw – no loser
                return null;
            }

            currentPlayer = (currentPlayer == Player.X) ? Player.O : Player.X;
        }
    }

    private void waitForNewRound() {
        System.out.print("Press enter to start a new round...");
        scanner.nextLine();
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Gets a valid move from the current player, retrying on invalid input.
     * Handles special commands: "p" for stats, "e" for exit.
     * Returns the Mark that was placed.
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

                // Normal move
                final Position position = inputParser.parsePosition(userInput);
                gameService.placeMark(board, position, currentPlayer);
                ui.clearScreen();
                ui.displayBoard(board);
                return currentPlayer;

            } catch (InvalidInputException | IllegalArgumentException e) {
                ui.displayError(e.getMessage());
            }
        }
    }
}

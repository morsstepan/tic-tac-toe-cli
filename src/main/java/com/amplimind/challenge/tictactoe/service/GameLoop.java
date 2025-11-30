package com.amplimind.challenge.tictactoe.service;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Mark;
import com.amplimind.challenge.tictactoe.domain.Position;
import com.amplimind.challenge.tictactoe.exception.InvalidInputException;
import com.amplimind.challenge.tictactoe.ui.ConsoleUI;

import java.util.Scanner;

/**
 * Manages the game loop: turn management, input handling, win checking.
 * Handles alternating between X and O players.
 */
public class GameLoop {

    private final Board board;
    private final ConsoleUI ui;
    private final InputParser inputParser;
    private final GameService gameService;
    private final WinChecker winChecker;
    private final Scanner scanner;

    private Mark currentPlayer;

    public GameLoop(Board board, ConsoleUI ui, InputParser inputParser,
                    GameService gameService, WinChecker winChecker, Scanner scanner) {
        this.board = board;
        this.ui = ui;
        this.inputParser = inputParser;
        this.gameService = gameService;
        this.winChecker = winChecker;
        this.scanner = scanner;
        this.currentPlayer = Mark.X;
    }

    /**
     * Runs a single round of the game until someone wins or it's a draw.
     */
    public void playRound() {
        ui.displayMessage("Starting new round!");
        ui.displayBoard(board);

        while (true) {
            final Mark moveMark = getPlayerMove();

            if (winChecker.hasWon(board, moveMark)) {
                ui.displayBoard(board);
                ui.displayMessage(moveMark.symbol() + " wins!");
                return;
            }

            if (board.isFull()) {
                ui.displayBoard(board);
                ui.displayMessage("It's a draw!");
                return;
            }

            currentPlayer = currentPlayer == Mark.X ? Mark.O : Mark.X;
        }
    }

    /**
     * Resets the game state for a new round.
     * Keeps the winner starting preference for the next round.
     *
     * @param loser the Mark of the player who lost the previous round
     */
    public void resetForNewRound(final Mark loser) {
        board.reset();
        currentPlayer = loser;
    }

    public Mark getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Gets a valid move from the current player, retrying on invalid input.
     * Returns the Mark that was placed.
     */
    private Mark getPlayerMove() {
        while (true) {
            ui.displayMessage(currentPlayer.symbol() + "'s turn");
            ui.displayPrompt();

            try {
                final String userInput = scanner.nextLine();
                final Position position = inputParser.parsePosition(userInput);
                gameService.placeMark(board, position, currentPlayer);
                ui.displayBoard(board);
                return currentPlayer;
            } catch (InvalidInputException | IllegalArgumentException e) {
                ui.displayError(e.getMessage());
                // Loop continues to retry
            }
        }
    }
}


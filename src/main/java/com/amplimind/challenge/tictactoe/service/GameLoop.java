package com.amplimind.challenge.tictactoe.service;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Mark;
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
    private final Scanner scanner;

    private Mark currentPlayer;

    public GameLoop(Board board,
        ConsoleUI ui,
        InputParser inputParser,
        GameService gameService,
        WinChecker winChecker,
        Scanner scanner,
        Mark startingPlayer) {
        this.board = board;
        this.ui = ui;
        this.inputParser = inputParser;
        this.gameService = gameService;
        this.winChecker = winChecker;
        this.scanner = scanner;
        this.currentPlayer = startingPlayer;
    }

    /**
     * Runs a single round of the game until someone wins or it's a draw.
     * Returns the Mark of the player who lost (for next round starting preference).
     * For a draw, returns null.
     */
    public Mark playRound() {
        ui.clearScreen();
        ui.displayMessage("Starting new round!");
        ui.displayBoard(board);

        while (true) {
            final Mark moveMark = getPlayerMove();

            if (winChecker.hasWon(board, moveMark)) {
                ui.displayBoard(board);
                ui.displayWinner(moveMark);
                waitForNewRound();
                // loser is the opposite mark
                return moveMark == Mark.X ? Mark.O : Mark.X;
            }

            if (board.isFull()) {
                ui.displayBoard(board);
                ui.displayDraw();
                waitForNewRound();
                // draw – no loser
                return null;
            }

            currentPlayer = (currentPlayer == Mark.X) ? Mark.O : Mark.X;
        }
    }

    private void waitForNewRound() {
        System.out.print("Press enter to start a new round...");
        scanner.nextLine();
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
            ui.displayPrompt(currentPlayer);

            try {
                final String userInput = scanner.nextLine();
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

package com.amplimind.challenge.tictactoe.ui;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Mark;

/**
 * Handles all console output for the Tic-Tac-Toe game.
 */
public class ConsoleUI {

    private final ConsoleBoardBuilder boardRenderer;

    public ConsoleUI() {
        this.boardRenderer = new ConsoleBoardBuilder();
    }

    /**
     * Displays the current state of the game board.
     *
     * @param board the Tic-Tac-Toe board to display
     */
    public void displayBoard(Board board) {
        System.out.println();
        System.out.print(boardRenderer.build(board));
        System.out.println();
    }

    public void displayMessage(final String message) {
        System.out.println(message);
    }

    /**
     * Displays the input prompt for user move.
     */
    public void displayPrompt(final Mark currentPlayer) {
        System.out.print(currentPlayer.symbol() + ": Please enter the position of your mark (Row:Column): ");
    }

    /**
     * Displays an error message.
     *
     * @param message the error message
     */
    public void displayError(String message) {
        System.out.println("Error! " + message);
    }

    /**
     * Displays the winner message.
     *
     * @param mark the winning mark (X or O)
     */
    public void displayWinner(final Mark mark) {
        System.out.println(mark.symbol() + " won. Press enter to start a new round");
    }

    /**
     * Displays the draw message.
     */
    public void displayDraw() {
        System.out.println("Draw! Press enter to start a new round");
    }

    public void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}


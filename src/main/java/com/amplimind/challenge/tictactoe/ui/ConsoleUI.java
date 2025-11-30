package com.amplimind.challenge.tictactoe.ui;

import com.amplimind.challenge.tictactoe.domain.Board;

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
    public void displayPrompt() {
        System.out.print("Enter position (Row:Column, e.g., 1:1): ");
    }

    /**
     * Displays an error message.
     *
     * @param message the error message
     */
    public void displayError(String message) {
        System.out.println("Error! " + message);
    }
}


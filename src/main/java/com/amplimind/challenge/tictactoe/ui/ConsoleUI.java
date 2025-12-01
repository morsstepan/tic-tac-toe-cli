package com.amplimind.challenge.tictactoe.ui;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Player;
import com.amplimind.challenge.tictactoe.service.StatsTracker;

/**
 * Console output for the Tic-Tac-Toe game.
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
    public void displayBoard(final Board board) {
        System.out.println();
        System.out.print(boardRenderer.build(board));
        System.out.println();
    }

    public void displayMessage(final String message) {
        System.out.println(message);
    }

    public void displayPrompt(final Player currentPlayer) {
        System.out.print(currentPlayer.mark() + ": Please enter the position of your mark (Row:Column): ");
    }

    public void displayError(final String message) {
        System.out.println("Error! " + message);
    }

    public void displayWinner(final Player player) {
        System.out.println(player.mark() + " won.");
    }

    public void displayDraw() {
        System.out.println("It is a draw.");
    }

    /**
     * Displays game statistics.
     *
     * @param stats the StatsTracker containing game statistics
     */
    public void displayStats(final StatsTracker stats) {
        System.out.println("Stats:");
        System.out.println("X wins: " + stats.getXWins());
        System.out.println("O wins: " + stats.getOWins());
        System.out.println("Press enter to remain…");
    }

    /**
     * Clears the console screen that supports ANSI escape codes. (macOS, Linux)
     */
    public void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}


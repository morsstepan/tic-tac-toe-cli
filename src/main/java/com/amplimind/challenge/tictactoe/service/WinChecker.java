package com.amplimind.challenge.tictactoe.service;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Player;

/**
 * Checks win conditions: 3 in a row (horizontal, vertical, diagonal).
 */
public class WinChecker {

    /**
     * Checks if the given mark has won the game.
     * Wins are: 3 in a row horizontally, vertically, or diagonally.
     *
     * @param board the game board
     * @param player the mark to check (X or O)
     * @return true if mark has won, false otherwise
     */
    public boolean hasWon(final Board board, final Player player) {
        return checkHorizontal(board, player) ||
            checkVertical(board, player) ||
            checkDiagonal(board, player);
    }

    /**
     * Checks horizontal wins (all three cells in a row have the mark).
     */
    private boolean checkHorizontal(final Board board, final Player player) {
        for (int row = 0; row < board.getRows(); row++) {
            if (board.getCell(row, 0) == player.mark() &&
                board.getCell(row, 1) == player.mark() &&
                board.getCell(row, 2) == player.mark()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks vertical wins (all three cells in a column have the mark).
     */
    private boolean checkVertical(final Board board, final Player player) {
        for (int col = 0; col < board.getCols(); col++) {
            if (board.getCell(0, col) == player.mark() &&
                board.getCell(1, col) == player.mark() &&
                board.getCell(2, col) == player.mark()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks diagonal wins (both diagonals have the mark).
     */
    private boolean checkDiagonal(final Board board, final Player player) {
        // Top-left to bottom-right diagonal
        if (board.getCell(0, 0) == player.mark() &&
            board.getCell(1, 1) == player.mark() &&
            board.getCell(2, 2) == player.mark()) {
            return true;
        }

        // Top-right to bottom-left diagonal
        return board.getCell(0, 2) == player.mark() &&
            board.getCell(1, 1) == player.mark() &&
            board.getCell(2, 0) == player.mark();
    }
}


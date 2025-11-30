package com.amplimind.challenge.tictactoe.service;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WinCheckerTest {

    private WinChecker winChecker;
    private Board board;

    @BeforeEach
    void setUp() {
        winChecker = new WinChecker();
        board = new Board();
    }

    // Horizontal wins
    @Test
    void hasWon_shouldDetectTopRowWinForX() {
        board.setCell(0, 0, Player.X.mark());
        board.setCell(0, 1, Player.X.mark());
        board.setCell(0, 2, Player.X.mark());

        assertTrue(winChecker.hasWon(board, Player.X));
    }

    @Test
    void hasWon_shouldDetectMiddleRowWinForX() {
        board.setCell(1, 0, Player.X.mark());
        board.setCell(1, 1, Player.X.mark());
        board.setCell(1, 2, Player.X.mark());

        assertTrue(winChecker.hasWon(board, Player.X));
    }

    @Test
    void hasWon_shouldDetectBottomRowWinForX() {
        board.setCell(2, 0, Player.X.mark());
        board.setCell(2, 1, Player.X.mark());
        board.setCell(2, 2, Player.X.mark());

        assertTrue(winChecker.hasWon(board, Player.X));
    }

    @Test
    void hasWon_shouldDetectHorizontalWinForO() {
        board.setCell(1, 0, Player.O.mark());
        board.setCell(1, 1, Player.O.mark());
        board.setCell(1, 2, Player.O.mark());

        assertTrue(winChecker.hasWon(board, Player.O));
    }

    // Vertical wins
    @Test
    void hasWon_shouldDetectLeftColumnWinForX() {
        board.setCell(0, 0, Player.X.mark());
        board.setCell(1, 0, Player.X.mark());
        board.setCell(2, 0, Player.X.mark());

        assertTrue(winChecker.hasWon(board, Player.X));
    }

    @Test
    void hasWon_shouldDetectMiddleColumnWinForX() {
        board.setCell(0, 1, Player.X.mark());
        board.setCell(1, 1, Player.X.mark());
        board.setCell(2, 1, Player.X.mark());

        assertTrue(winChecker.hasWon(board, Player.X));
    }

    @Test
    void hasWon_shouldDetectRightColumnWinForX() {
        board.setCell(0, 2, Player.X.mark());
        board.setCell(1, 2, Player.X.mark());
        board.setCell(2, 2, Player.X.mark());

        assertTrue(winChecker.hasWon(board, Player.X));
    }

    @Test
    void hasWon_shouldDetectVerticalWinForO() {
        board.setCell(0, 1, Player.O.mark());
        board.setCell(1, 1, Player.O.mark());
        board.setCell(2, 1, Player.O.mark());

        assertTrue(winChecker.hasWon(board, Player.O));
    }

    // Diagonal wins
    @Test
    void hasWon_shouldDetectTopLeftToBottomRightDiagonalWinForX() {
        board.setCell(0, 0, Player.X.mark());
        board.setCell(1, 1, Player.X.mark());
        board.setCell(2, 2, Player.X.mark());

        assertTrue(winChecker.hasWon(board, Player.X));
    }

    @Test
    void hasWon_shouldDetectTopRightToBottomLeftDiagonalWinForX() {
        board.setCell(0, 2, Player.X.mark());
        board.setCell(1, 1, Player.X.mark());
        board.setCell(2, 0, Player.X.mark());

        assertTrue(winChecker.hasWon(board, Player.X));
    }

    @Test
    void hasWon_shouldDetectDiagonalWinForO() {
        board.setCell(0, 0, Player.O.mark());
        board.setCell(1, 1, Player.O.mark());
        board.setCell(2, 2, Player.O.mark());

        assertTrue(winChecker.hasWon(board, Player.O));
    }

    // No win scenarios
    @Test
    void hasWon_shouldReturnFalseForEmptyBoard() {
        assertFalse(winChecker.hasWon(board, Player.X));
        assertFalse(winChecker.hasWon(board, Player.O));
    }

    @Test
    void hasWon_shouldReturnFalseForIncompleteRow() {
        board.setCell(0, 0, Player.X.mark());
        board.setCell(0, 1, Player.X.mark());
        // Missing (0, 2)

        assertFalse(winChecker.hasWon(board, Player.X));
    }

    @Test
    void hasWon_shouldReturnFalseForMixedMarksInRow() {
        board.setCell(0, 0, Player.X.mark());
        board.setCell(0, 1, Player.O.mark());
        board.setCell(0, 2, Player.X.mark());

        assertFalse(winChecker.hasWon(board, Player.X));
        assertFalse(winChecker.hasWon(board, Player.O));
    }

    @Test
    void hasWon_shouldReturnFalseWhenOnePlayerWinsButCheckingOther() {
        board.setCell(0, 0, Player.X.mark());
        board.setCell(0, 1, Player.X.mark());
        board.setCell(0, 2, Player.X.mark());

        assertTrue(winChecker.hasWon(board, Player.X));
        assertFalse(winChecker.hasWon(board, Player.O));
    }

    @Test
    void hasWon_shouldWorkWithPartialBoard() {
        board.setCell(0, 0, Player.X.mark());
        board.setCell(0, 1, Player.X.mark());
        board.setCell(0, 2, Player.X.mark());
        board.setCell(1, 0, Player.O.mark());
        board.setCell(1, 1, Player.O.mark());

        assertTrue(winChecker.hasWon(board, Player.X));
        assertFalse(winChecker.hasWon(board, Player.O));
    }
}


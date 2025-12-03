package com.morsstepan.challenge.tictactoe.service;

import com.morsstepan.challenge.tictactoe.domain.Board;
import com.morsstepan.challenge.tictactoe.domain.Mark;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
        board.setCell(0, 0, Mark.X);
        board.setCell(0, 1, Mark.X);
        board.setCell(0, 2, Mark.X);

        assertTrue(winChecker.hasWon(board, Mark.X));
    }

    @Test
    void hasWon_shouldDetectMiddleRowWinForX() {
        board.setCell(1, 0, Mark.X);
        board.setCell(1, 1, Mark.X);
        board.setCell(1, 2, Mark.X);

        assertTrue(winChecker.hasWon(board, Mark.X));
    }

    @Test
    void hasWon_shouldDetectBottomRowWinForX() {
        board.setCell(2, 0, Mark.X);
        board.setCell(2, 1, Mark.X);
        board.setCell(2, 2, Mark.X);

        assertTrue(winChecker.hasWon(board, Mark.X));
    }

    @Test
    void hasWon_shouldDetectHorizontalWinForO() {
        board.setCell(1, 0, Mark.O);
        board.setCell(1, 1, Mark.O);
        board.setCell(1, 2, Mark.O);

        assertTrue(winChecker.hasWon(board, Mark.O));
    }

    // Vertical wins
    @Test
    void hasWon_shouldDetectLeftColumnWinForX() {
        board.setCell(0, 0, Mark.X);
        board.setCell(1, 0, Mark.X);
        board.setCell(2, 0, Mark.X);

        assertTrue(winChecker.hasWon(board, Mark.X));
    }

    @Test
    void hasWon_shouldDetectMiddleColumnWinForX() {
        board.setCell(0, 1, Mark.X);
        board.setCell(1, 1, Mark.X);
        board.setCell(2, 1, Mark.X);

        assertTrue(winChecker.hasWon(board, Mark.X));
    }

    @Test
    void hasWon_shouldDetectRightColumnWinForX() {
        board.setCell(0, 2, Mark.X);
        board.setCell(1, 2, Mark.X);
        board.setCell(2, 2, Mark.X);

        assertTrue(winChecker.hasWon(board, Mark.X));
    }

    @Test
    void hasWon_shouldDetectVerticalWinForO() {
        board.setCell(0, 1, Mark.O);
        board.setCell(1, 1, Mark.O);
        board.setCell(2, 1, Mark.O);

        assertTrue(winChecker.hasWon(board, Mark.O));
    }

    // Diagonal wins
    @Test
    void hasWon_shouldDetectTopLeftToBottomRightDiagonalWinForX() {
        board.setCell(0, 0, Mark.X);
        board.setCell(1, 1, Mark.X);
        board.setCell(2, 2, Mark.X);

        assertTrue(winChecker.hasWon(board, Mark.X));
    }

    @Test
    void hasWon_shouldDetectTopRightToBottomLeftDiagonalWinForX() {
        board.setCell(0, 2, Mark.X);
        board.setCell(1, 1, Mark.X);
        board.setCell(2, 0, Mark.X);

        assertTrue(winChecker.hasWon(board, Mark.X));
    }

    @Test
    void hasWon_shouldDetectDiagonalWinForO() {
        board.setCell(0, 0, Mark.O);
        board.setCell(1, 1, Mark.O);
        board.setCell(2, 2, Mark.O);

        assertTrue(winChecker.hasWon(board, Mark.O));
    }

    // No win scenarios
    @Test
    void hasWon_shouldReturnFalseForEmptyBoard() {
        assertFalse(winChecker.hasWon(board, Mark.X));
        assertFalse(winChecker.hasWon(board, Mark.O));
    }

    @Test
    void hasWon_shouldReturnFalseForIncompleteRow() {
        board.setCell(0, 0, Mark.X);
        board.setCell(0, 1, Mark.X);

        assertFalse(winChecker.hasWon(board, Mark.X));
    }

    @Test
    void hasWon_shouldReturnFalseForMixedMarksInRow() {
        board.setCell(0, 0, Mark.X);
        board.setCell(0, 1, Mark.O);
        board.setCell(0, 2, Mark.X);

        assertFalse(winChecker.hasWon(board, Mark.X));
        assertFalse(winChecker.hasWon(board, Mark.O));
    }

    @Test
    void hasWon_shouldReturnFalseWhenOnePlayerWinsButCheckingOther() {
        board.setCell(0, 0, Mark.X);
        board.setCell(0, 1, Mark.X);
        board.setCell(0, 2, Mark.X);

        assertTrue(winChecker.hasWon(board, Mark.X));
        assertFalse(winChecker.hasWon(board, Mark.O));
    }

    @Test
    void hasWon_shouldWorkWithPartialBoard() {
        board.setCell(0, 0, Mark.X);
        board.setCell(0, 1, Mark.X);
        board.setCell(0, 2, Mark.X);
        board.setCell(1, 0, Mark.O);
        board.setCell(1, 1, Mark.O);

        assertTrue(winChecker.hasWon(board, Mark.X));
        assertFalse(winChecker.hasWon(board, Mark.O));
    }
}

package com.amplimind.challenge.tictactoe.domain;

/**
 * Represents the Tic-Tac-Toe game board of fixed 3x3 size.
 */
public class Board {
    private static final int ROWS_SIZE = 3;
    private static final int COLS_SIZE = 3;

    private final char[][] grid = new char[ROWS_SIZE][COLS_SIZE];

    public Board() {
        for (int r = 0; r < ROWS_SIZE; r++) {
            for (int c = 0; c < COLS_SIZE; c++) {
                grid[r][c] = ' ';
            }
        }
    }

    public int getRows() {
        return ROWS_SIZE;
    }

    public int getCols() {
        return COLS_SIZE;
    }

    public char getCell(final int row, final int col) {
        return grid[row][col];
    }

    public void setCell(final int row, final int col, final char mark) {
        grid[row][col] = mark;
    }

    public int emptyCells() {
        int count = 0;
        for (char[] row : grid) {
            for (char cell : row) {
                if (cell == ' ')
                    count++;
            }
        }
        return count;
    }

    public void reset() {
        for (int r = 0; r < ROWS_SIZE; r++) {
            for (int c = 0; c < COLS_SIZE; c++) {
                grid[r][c] = ' ';
            }
        }
    }

    public boolean isCellEmpty(final int row, final int col) {
        return grid[row][col] == ' ';
    }

    public boolean isFull() {
        return emptyCells() == 0;
    }
}

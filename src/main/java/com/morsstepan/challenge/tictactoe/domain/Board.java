package com.morsstepan.challenge.tictactoe.domain;

/**
 * Tic-Tac-Toe game board of fixed 3x3 size.
 */
public class Board {
    private static final int ROWS_SIZE = 3;
    private static final int COLS_SIZE = 3;

    private final Mark[][] grid = new Mark[ROWS_SIZE][COLS_SIZE];

    public Board() {
        reset();
    }

    public int getRows() {
        return ROWS_SIZE;
    }

    public int getCols() {
        return COLS_SIZE;
    }

    public Mark getCell(final int row, final int col) {
        return grid[row][col];
    }

    public void setCell(final int row, final int col, final Mark mark) {
        grid[row][col] = mark;
    }

    public int emptyCells() {
        int count = 0;
        for (Mark[] row : grid) {
            for (Mark cell : row) {
                if (cell.isEmpty()) {
                    count++;
                }
            }
        }
        return count;
    }

    public void reset() {
        for (int r = 0; r < ROWS_SIZE; r++) {
            for (int c = 0; c < COLS_SIZE; c++) {
                grid[r][c] = Mark.EMPTY;
            }
        }
    }

    public boolean isCellEmpty(final int row, final int col) {
        return grid[row][col].isEmpty();
    }

    public boolean isFull() {
        return emptyCells() == 0;
    }
}

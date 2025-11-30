package com.amplimind.challenge.tictactoe.ui;

import com.amplimind.challenge.tictactoe.domain.Board;

/**
 * Builds a textual representation of the Tic-Tac-Toe board for console display.
 *
 * Example *1, empty board:
 *
 *    |   |
 * -----------
 *    |   |
 * -----------
 *    |   |
 *
 * Example *2, grid with one Mark
 *    |   |
 * -----------
 *    | X |
 * -----------
 *    |   |
 */
public final class ConsoleBoardBuilder {

    private static final String ROW_SEPARATOR = "-----------";
    private static final String COL_SEPARATOR = "|";
    private static final String CELL_EMPTY = " ";

    /*
     * Builds the string representation of the board.
     * @param board the Tic-Tac-Toe board
     * @return the string representation of the board
     */
    public String build(final Board board) {
        final StringBuilder sb = new StringBuilder();

        for (int r = 0; r < board.getRows(); r++) {
            appendRow(sb, board, r);
            if (r < board.getRows() - 1) {
                sb.append(ROW_SEPARATOR).append(System.lineSeparator());
            }
        }

        return sb.toString();
    }

    /* * Appends a single row of the board to the StringBuilder.
     * @param sb the StringBuilder to append to
     * @param board the Tic-Tac-Toe board
     * @param row the row index to append
     */
    private void appendRow(StringBuilder sb, Board board, int row) {
        for (int c = 0; c < board.getCols(); c++) {
            sb.append(CELL_EMPTY);
            sb.append(board.getCell(row, c));
            sb.append(CELL_EMPTY);

            if (c < board.getCols() - 1) {
                sb.append(COL_SEPARATOR);
            }
        }
        sb.append(System.lineSeparator());
    }
}

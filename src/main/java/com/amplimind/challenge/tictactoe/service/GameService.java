package com.amplimind.challenge.tictactoe.service;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Player;
import com.amplimind.challenge.tictactoe.domain.Position;
import com.amplimind.challenge.tictactoe.exception.InvalidInputException;

/**
 * Encapsulates game operations on the Board.
 */
public class GameService {

    public void placeMark(final Board board, final Position position, final Player player) {
        if (board == null) {
            throw new IllegalArgumentException("Board must not be null");
        }
        if (!board.isCellEmpty(position.row(), position.col())) {
            throw new InvalidInputException("The inserted field is not valid. Try again:");
        }

        board.setCell(position.row(), position.col(), player.mark());
    }
}

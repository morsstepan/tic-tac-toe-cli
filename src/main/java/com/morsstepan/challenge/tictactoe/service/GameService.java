package com.morsstepan.challenge.tictactoe.service;

import com.morsstepan.challenge.tictactoe.domain.Board;
import com.morsstepan.challenge.tictactoe.domain.Mark;
import com.morsstepan.challenge.tictactoe.domain.Position;
import com.morsstepan.challenge.tictactoe.exception.InvalidInputException;

/**
 * Service for game operations on the Board.
 */
public class GameService {

    public void placeMark(final Board board, final Position position, final Mark mark) {
        if (board == null) {
            throw new IllegalArgumentException("Board must not be null");
        }
        if (!board.isCellEmpty(position.row(), position.col())) {
            throw new InvalidInputException("The inserted field is not valid. Try again:");
        }

        board.setCell(position.row(), position.col(), mark);
    }
}

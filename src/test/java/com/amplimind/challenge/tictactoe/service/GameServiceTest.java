package com.amplimind.challenge.tictactoe.service;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Player;
import com.amplimind.challenge.tictactoe.domain.Position;
import com.amplimind.challenge.tictactoe.exception.InvalidInputException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for GameService - orchestrates game operations.
 */
class GameServiceTest {

    private final GameService gameService = new GameService();
    private final Board board = new Board();

    @Test
    void placeMark_shouldPlaceXMarkAtPosition() {
        final Position position = new Position(0, 0);

        gameService.placeMark(board, position, Player.X);

        assertEquals('X', board.getCell(0, 0));
    }

    @Test
    void placeMark_shouldPlaceOMarkAtPosition() {
        final Position position = new Position(1, 1);

        gameService.placeMark(board, position, Player.O);

        assertEquals('O', board.getCell(1, 1));
    }

    @ParameterizedTest
    @CsvSource({
        "0, 0, X",
        "0, 1, O",
        "0, 2, X",
        "1, 0, O",
        "1, 1, X",
        "1, 2, O",
        "2, 0, X",
        "2, 1, O",
        "2, 2, X"
    })
    void placeMark_shouldPlaceMarkAtAllPositions(int row, int col, String markStr) {
        final Position position = new Position(row, col);
        final Player player = Player.valueOf(markStr);

        gameService.placeMark(board, position, player);

        assertEquals(player.mark(), board.getCell(row, col));
    }

    @Test
    void placeMark_shouldThrowWhenBoardIsNull() {
        final Position pos = new Position(0, 0);

        assertThrows(IllegalArgumentException.class,
            () -> gameService.placeMark(null, pos, Player.X));
    }

    @ParameterizedTest
    @ValueSource(strings = {"X", "O"})
    void placeMark_shouldAcceptValidMarks(final String markStr) {
        final Position position = new Position(0, 0);
        final Player player = Player.valueOf(markStr);

        assertDoesNotThrow(() -> gameService.placeMark(board, position, player),
            "Should accept valid mark: " + player);
    }

    @Test
    void placeMark_shouldThrowWhenCellOccupied() {
        final Position position = new Position(0, 0);
        board.setCell(0, 0, Player.X.mark());

        assertThrows(InvalidInputException.class,
            () -> gameService.placeMark(board, position, Player.O));
    }

    @Test
    void placeMark_shouldThrowWhenCellOccupied_withHelpfulMessage() {
        final Position position = new Position(1, 1);
        board.setCell(1, 1, Player.X.mark());

        final InvalidInputException exception = assertThrows(
            InvalidInputException.class,
            () -> gameService.placeMark(board, position, Player.O)
        );
        assertTrue(exception.getMessage().contains("The inserted field is not valid. Try again"));
    }

    @Test
    void placeMark_shouldDecrementEmptyCellCount() {
        final Position position = new Position(0, 0);
        final int emptyCellsBefore = board.emptyCells();

        gameService.placeMark(board, position, Player.X);

        assertEquals(emptyCellsBefore - 1, board.emptyCells());
    }

    @Test
    void placeMark_shouldAllowMultipleMarksInDifferentPositions() {
        final Position position1 = new Position(0, 0);
        final Position position2 = new Position(1, 1);
        final Position position3 = new Position(2, 2);

        gameService.placeMark(board, position1, Player.X);
        gameService.placeMark(board, position2, Player.O);
        gameService.placeMark(board, position3, Player.X);

        assertEquals(Player.X.mark(), board.getCell(0, 0));
        assertEquals(Player.O.mark(), board.getCell(1, 1));
        assertEquals(Player.X.mark(), board.getCell(2, 2));
        assertEquals(6, board.emptyCells());
    }
}




package com.amplimind.challenge.tictactoe.exception;

/**
 * Base exception for all game-related errors.
 */
public class GameException extends RuntimeException {
    public GameException(String message) {
        super(message);
    }

    public GameException(String message, Throwable cause) {
        super(message, cause);
    }
}


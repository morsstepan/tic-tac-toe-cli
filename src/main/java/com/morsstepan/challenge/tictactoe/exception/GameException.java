package com.morsstepan.challenge.tictactoe.exception;

public class GameException extends RuntimeException {
    public GameException(final String message) {
        super(message);
    }

    public GameException(final String message, final Throwable cause) {
        super(message, cause);
    }
}


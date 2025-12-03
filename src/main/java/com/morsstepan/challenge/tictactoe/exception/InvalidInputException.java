package com.morsstepan.challenge.tictactoe.exception;

public class InvalidInputException extends GameException {
    public InvalidInputException(final String message) {
        super(message);
    }

    public InvalidInputException(final String message, final Throwable cause) {
        super(message, cause);
    }
}


package com.amplimind.challenge.tictactoe.exception;

/**
 * Thrown when user input is invalid (format, range, type, etc).
 */
public class InvalidInputException extends RuntimeException {
    public InvalidInputException(String message) {
        super(message);
    }

    public InvalidInputException(String message, Throwable cause) {
        super(message, cause);
    }
}


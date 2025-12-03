package com.morsstepan.challenge.tictactoe;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

class AppTest {

    @Test
    void shouldRunAndExit() {
        final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
        System.setIn(new java.io.ByteArrayInputStream("e\n".getBytes()));

        App.main(new String[]{});

        String output = outputStream.toString();
        assertTrue(output.contains("Welcome to Tic-Tac-Toe CLI"));
        assertTrue(output.contains("Thanks for playing!"));
    }
}


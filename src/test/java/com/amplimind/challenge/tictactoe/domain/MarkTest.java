package com.amplimind.challenge.tictactoe.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MarkTest {

    @Test
    void isEmpty() {
        assertTrue(Mark.EMPTY.isEmpty());
        assertFalse(Mark.X.isEmpty());
        assertFalse(Mark.O.isEmpty());
    }

    @Test
    void opponent() {
        assertEquals(Mark.O, Mark.X.opponent());
        assertEquals(Mark.X, Mark.O.opponent());
        assertEquals(Mark.EMPTY, Mark.EMPTY.opponent());
    }
}


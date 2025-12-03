package com.morsstepan.challenge.tictactoe.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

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


package com.amplimind.challenge.tictactoe.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    @Test
    void isEmpty() {
        assertTrue(Player.EMPTY.isEmpty());
        assertFalse(Player.X.isEmpty());
        assertFalse(Player.O.isEmpty());
    }

    @Test
    void opponent() {
        assertEquals(Player.O, Player.X.opponent());
        assertEquals(Player.X, Player.O.opponent());
        assertEquals(Player.EMPTY, Player.EMPTY.opponent());
    }
}


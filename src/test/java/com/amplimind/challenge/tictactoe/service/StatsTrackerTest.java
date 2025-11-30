package com.amplimind.challenge.tictactoe.service;

import com.amplimind.challenge.tictactoe.domain.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for StatsTracker - verifies win tracking functionality.
 */
class StatsTrackerTest {

    private StatsTracker statsTracker;

    @BeforeEach
    void setUp() {
        statsTracker = new StatsTracker();
    }

    @Test
    void newStatsTracker_shouldStartWithZeroWins() {
        assertEquals(0, statsTracker.getXWins());
        assertEquals(0, statsTracker.getOWins());
    }

    @Test
    void recordWin_shouldIncrementXWins() {
        statsTracker.recordWin(Player.X);

        assertEquals(1, statsTracker.getXWins());
        assertEquals(0, statsTracker.getOWins());
    }

    @Test
    void recordWin_shouldIncrementOWins() {
        statsTracker.recordWin(Player.O);

        assertEquals(0, statsTracker.getXWins());
        assertEquals(1, statsTracker.getOWins());
    }

    @Test
    void recordWin_shouldIncrementMultipleXWins() {
        statsTracker.recordWin(Player.X);
        statsTracker.recordWin(Player.X);
        statsTracker.recordWin(Player.X);

        assertEquals(3, statsTracker.getXWins());
    }

    @Test
    void recordWin_shouldIncrementMultipleOWins() {
        statsTracker.recordWin(Player.O);
        statsTracker.recordWin(Player.O);

        assertEquals(2, statsTracker.getOWins());
    }

    @Test
    void recordWin_shouldTrackBothPlayers() {
        statsTracker.recordWin(Player.X);
        statsTracker.recordWin(Player.O);
        statsTracker.recordWin(Player.X);
        statsTracker.recordWin(Player.O);
        statsTracker.recordWin(Player.X);

        assertEquals(3, statsTracker.getXWins());
        assertEquals(2, statsTracker.getOWins());
    }

    @Test
    void recordWin_shouldIgnoreEmptyMark() {
        statsTracker.recordWin(Player.EMPTY);

        assertEquals(0, statsTracker.getXWins());
        assertEquals(0, statsTracker.getOWins());
    }

    @Test
    void reset_shouldResetAllStats() {
        statsTracker.recordWin(Player.X);
        statsTracker.recordWin(Player.O);
        statsTracker.recordWin(Player.X);

        statsTracker.reset();

        assertEquals(0, statsTracker.getXWins());
        assertEquals(0, statsTracker.getOWins());
    }

    @Test
    void getTotalGamesWithWinner_shouldReturnSumOfWins() {
        statsTracker.recordWin(Player.X);
        statsTracker.recordWin(Player.O);
        statsTracker.recordWin(Player.X);

        assertEquals(3, statsTracker.getTotalGamesWithWinner());
    }

    @Test
    void getTotalGamesWithWinner_shouldReturnZeroInitially() {
        assertEquals(0, statsTracker.getTotalGamesWithWinner());
    }

    @Test
    void recordWin_shouldHandleLargeNumbers() {
        for (int i = 0; i < 100; i++) {
            statsTracker.recordWin(Player.X);
        }
        for (int i = 0; i < 50; i++) {
            statsTracker.recordWin(Player.O);
        }

        assertEquals(100, statsTracker.getXWins());
        assertEquals(50, statsTracker.getOWins());
        assertEquals(150, statsTracker.getTotalGamesWithWinner());
    }
}


package com.morsstepan.challenge.tictactoe.service;

import com.morsstepan.challenge.tictactoe.domain.Mark;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
        statsTracker.recordWin(Mark.X);

        assertEquals(1, statsTracker.getXWins());
        assertEquals(0, statsTracker.getOWins());
    }

    @Test
    void recordWin_shouldIncrementOWins() {
        statsTracker.recordWin(Mark.O);

        assertEquals(0, statsTracker.getXWins());
        assertEquals(1, statsTracker.getOWins());
    }

    @Test
    void recordWin_shouldIncrementMultipleXWins() {
        statsTracker.recordWin(Mark.X);
        statsTracker.recordWin(Mark.X);
        statsTracker.recordWin(Mark.X);

        assertEquals(3, statsTracker.getXWins());
    }

    @Test
    void recordWin_shouldIncrementMultipleOWins() {
        statsTracker.recordWin(Mark.O);
        statsTracker.recordWin(Mark.O);

        assertEquals(2, statsTracker.getOWins());
    }

    @Test
    void recordWin_shouldTrackBothPlayers() {
        statsTracker.recordWin(Mark.X);
        statsTracker.recordWin(Mark.O);
        statsTracker.recordWin(Mark.X);
        statsTracker.recordWin(Mark.O);
        statsTracker.recordWin(Mark.X);

        assertEquals(3, statsTracker.getXWins());
        assertEquals(2, statsTracker.getOWins());
    }

    @Test
    void recordWin_shouldIgnoreEmptyMark() {
        statsTracker.recordWin(Mark.EMPTY);

        assertEquals(0, statsTracker.getXWins());
        assertEquals(0, statsTracker.getOWins());
    }

    @Test
    void reset_shouldResetAllStats() {
        statsTracker.recordWin(Mark.X);
        statsTracker.recordWin(Mark.O);
        statsTracker.recordWin(Mark.X);

        statsTracker.reset();

        assertEquals(0, statsTracker.getXWins());
        assertEquals(0, statsTracker.getOWins());
    }

    @Test
    void getTotalGamesWithWinner_shouldReturnSumOfWins() {
        statsTracker.recordWin(Mark.X);
        statsTracker.recordWin(Mark.O);
        statsTracker.recordWin(Mark.X);

        assertEquals(3, statsTracker.getTotalGamesWithWinner());
    }

    @Test
    void getTotalGamesWithWinner_shouldReturnZeroInitially() {
        assertEquals(0, statsTracker.getTotalGamesWithWinner());
    }

    @Test
    void recordWin_shouldHandleLargeNumbers() {
        for (int i = 0; i < 100; i++) {
            statsTracker.recordWin(Mark.X);
        }
        for (int i = 0; i < 50; i++) {
            statsTracker.recordWin(Mark.O);
        }

        assertEquals(100, statsTracker.getXWins());
        assertEquals(50, statsTracker.getOWins());
        assertEquals(150, statsTracker.getTotalGamesWithWinner());
    }
}

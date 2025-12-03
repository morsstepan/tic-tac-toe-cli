package com.morsstepan.challenge.tictactoe.service;

import com.morsstepan.challenge.tictactoe.domain.Mark;

/**
 * Tracks game statistics
 */
public class StatsTracker {

    private int xWins;
    private int oWins;

    public StatsTracker() {
        this.xWins = 0;
        this.oWins = 0;
    }

    /**
     * Records a win for the given mark.
     *
     * @param winner the winning mark (X or O)
     */
    public void recordWin(final Mark winner) {
        if (winner == Mark.X) {
            xWins++;
        } else if (winner == Mark.O) {
            oWins++;
        }
    }

    /**
     * Gets the number of wins for X.
     *
     * @return X wins count
     */
    public int getXWins() {
        return xWins;
    }

    /**
     * Gets the number of wins for O.
     *
     * @return O wins count
     */
    public int getOWins() {
        return oWins;
    }

    /**
     * Resets all statistics to zero.
     */
    public void reset() {
        xWins = 0;
        oWins = 0;
    }

    /**
     * Gets total number of games played (excluding draws).
     *
     * @return total games with a winner
     */
    public int getTotalGamesWithWinner() {
        return xWins + oWins;
    }
}


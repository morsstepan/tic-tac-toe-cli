package com.amplimind.challenge.tictactoe;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.game.GameRunner;
import com.amplimind.challenge.tictactoe.service.GameService;
import com.amplimind.challenge.tictactoe.service.InputParser;
import com.amplimind.challenge.tictactoe.service.StatsTracker;
import com.amplimind.challenge.tictactoe.service.WinChecker;
import com.amplimind.challenge.tictactoe.ui.ConsoleUI;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        final Board board = new Board();
        final ConsoleUI ui = new ConsoleUI();
        final InputParser inputParser = new InputParser();
        final GameService gameService = new GameService();
        final WinChecker winChecker = new WinChecker();
        final StatsTracker statsTracker = new StatsTracker();
        final Scanner scanner = new Scanner(System.in);

        final GameRunner gameRunner = new GameRunner(
            board, ui, inputParser, gameService, winChecker, statsTracker, scanner);

        gameRunner.run();
    }
}

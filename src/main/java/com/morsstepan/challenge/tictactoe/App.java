package com.morsstepan.challenge.tictactoe;

import com.morsstepan.challenge.tictactoe.domain.Board;
import com.morsstepan.challenge.tictactoe.game.GameRunner;
import com.morsstepan.challenge.tictactoe.service.GameService;
import com.morsstepan.challenge.tictactoe.service.InputParser;
import com.morsstepan.challenge.tictactoe.service.StatsTracker;
import com.morsstepan.challenge.tictactoe.service.WinChecker;
import com.morsstepan.challenge.tictactoe.ui.ConsoleUI;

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

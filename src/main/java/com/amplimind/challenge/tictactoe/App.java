package com.amplimind.challenge.tictactoe;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Player;
import com.amplimind.challenge.tictactoe.service.GameLoop;
import com.amplimind.challenge.tictactoe.service.GameService;
import com.amplimind.challenge.tictactoe.service.InputParser;
import com.amplimind.challenge.tictactoe.service.StatsTracker;
import com.amplimind.challenge.tictactoe.service.WinChecker;
import com.amplimind.challenge.tictactoe.ui.ConsoleUI;

import java.util.Scanner;

public class App {

    private final Board board;
    private final ConsoleUI ui;
    private final InputParser inputParser;
    private final GameService gameService;
    private final WinChecker winChecker;
    private final StatsTracker statsTracker;
    private final Scanner scanner;

    public App() {
        this.board = new Board();
        this.ui = new ConsoleUI();
        this.inputParser = new InputParser();
        this.gameService = new GameService();
        this.winChecker = new WinChecker();
        this.statsTracker = new StatsTracker();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        new App().run();
    }

    private void run() {
        ui.displayMessage("=== Welcome to Tic-Tac-Toe! ===");
        ui.displayMessage("(Press 'p' anytime to see stats, 'e' to exit)");

        boolean playAgain = true;
        Player nextStarter = Player.X;

        while (playAgain) {
            final GameLoop gameLoop = new GameLoop(
                board, ui, inputParser, gameService, winChecker, statsTracker, scanner, nextStarter
            );

            final Player loser = gameLoop.playRound();

            ui.displayMessage("");
            ui.displayMessage("Do you want to play again? (yes/no): ");
            final String response = scanner.nextLine().trim().toLowerCase();
            playAgain = response.startsWith("y");

            if (playAgain) {
                board.reset();
                nextStarter = (loser != null) ? loser : Player.X;
            }
        }
    }
}

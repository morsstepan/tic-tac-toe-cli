package com.amplimind.challenge.tictactoe;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.service.GameLoop;
import com.amplimind.challenge.tictactoe.service.GameService;
import com.amplimind.challenge.tictactoe.service.InputParser;
import com.amplimind.challenge.tictactoe.service.WinChecker;
import com.amplimind.challenge.tictactoe.ui.ConsoleUI;

import java.util.Scanner;

public class App {

    private final Board board;
    private final ConsoleUI ui;
    private final InputParser inputParser;
    private final GameService gameService;
    private final WinChecker winChecker;
    private final Scanner scanner;

    public App() {
        this.board = new Board();
        this.ui = new ConsoleUI();
        this.inputParser = new InputParser();
        this.gameService = new GameService();
        this.winChecker = new WinChecker();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        final App app = new App();
        app.run();
    }

    private void run() {
        ui.displayMessage("=== Welcome to Tic-Tac-Toe! ===");

        final GameLoop gameLoop = new GameLoop(board, ui, inputParser, gameService, winChecker, scanner);
        gameLoop.playRound();

        ui.displayMessage("Thanks for playing!");
        scanner.close();
    }
}


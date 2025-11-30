package com.amplimind.challenge.tictactoe;

import com.amplimind.challenge.tictactoe.domain.Board;
import com.amplimind.challenge.tictactoe.domain.Mark;
import com.amplimind.challenge.tictactoe.domain.Position;
import com.amplimind.challenge.tictactoe.exception.InvalidInputException;
import com.amplimind.challenge.tictactoe.service.GameService;
import com.amplimind.challenge.tictactoe.service.InputParser;
import com.amplimind.challenge.tictactoe.ui.ConsoleUI;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        final Board board = new Board();
        final ConsoleUI ui = new ConsoleUI();
        final InputParser parser = new InputParser();
        final GameService gameService = new GameService();
        final Mark current = Mark.X;

        ui.displayMessage("Welcome to Tic-Tac-Toe!");
        ui.displayBoard(board);

        try (Scanner scanner = new Scanner(System.in)) {
            boolean placed = false;

            while (!placed) {
                ui.displayPrompt();

                if (!scanner.hasNextLine()) {
                    ui.displayError("No input detected. Exiting.");
                    return;
                }

                String input = scanner.nextLine();

                try {
                    final Position position = parser.parsePosition(input);
                    gameService.placeMark(board, position, current);
                    ui.displayBoard(board);
                    placed = true;
                } catch (InvalidInputException ex) {
                    ui.displayError(ex.getMessage());
                }
            }
        }
    }
}

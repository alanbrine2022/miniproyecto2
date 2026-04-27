package model.game;

import model.sudoku.ISudoku;
import model.validator.IValidator;

public class Game implements IGame {

    private final ISudoku sudoku;
    private final IValidator validator;

    public Game(ISudoku sudoku, IValidator validator) {
        this.sudoku = sudoku;
        this.validator = validator;
    }

    @Override
    public void newGame() {
        sudoku.generateNewGame();
    }

    @Override
    public void setValue(int row, int col, int value) {
        sudoku.setValue(row, col, value);
    }

    @Override
    public int getValue(int row, int col) {
        return sudoku.getValue(row, col);
    }

    @Override
    public boolean isFixed(int row, int col) {
        return sudoku.isFixed(row, col);
    }

    @Override
    public boolean isValidMove(int row, int col, int value) {
        return validator.validateMove(row, col, value);
    }

    @Override
    public boolean checkWin() {
        return sudoku.isSolved();
    }

    @Override
    public int getHint(int row, int col) {
        return sudoku.getHint(row, col);
    }

    @Override
    public int[][] getSolution() {
        return sudoku.getSolution();
    }

    @Override
    public void showSolution() {
        System.out.println("=== SOLUCION ===");
        int[][] sol = sudoku.getSolution();
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print(sol[i][j] + " ");
            }
            System.out.println();
        }
    }
}

package model.validator;

import model.sudoku.ISudoku;

public class Validator implements IValidator {

    private final ISudoku sudoku;

    public Validator(ISudoku sudoku) {
        this.sudoku = sudoku;
    }

    @Override
    public boolean validateMove(int row, int col, int value) {
        return sudoku.isValidMove(row, col, value);
    }
}
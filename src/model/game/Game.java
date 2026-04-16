package model.game;

import model.sudoku.Sudoku;
import model.validator.Validator;

public class Game implements IGame{
    private Sudoku sudoku;
    private Validator validator;

    public Game(){
        sudoku = new Sudoku();
        validator = new Validator();
    }

    @Override
    public void startNewGame(){
        sudoku = new Sudoku();

        sudoku.fillBorad();
        sudoku.removeNumbers(20);
    }

    @Override
    public boolean insertValue(int row, int col, int value){
        if(validator.isValid(sudoku.getBoard(), row, col, value)){
            sudoku.setValue(row, col, value);
            return true;
        }
        return false;
    }

    @Override
    public int[][] getBoard(){
        return sudoku.getBoard();
    }
}

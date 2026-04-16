package model.sudoku;

public interface ISudoku {
    int getValue(int row, int col);
    void setValue(int row, int col, int value);
    int[][] getBoard();
}
package model.sudoku;

public interface ISudoku {
    void generateNewGame();
    void setValue(int row, int col, int value);
    int getValue(int row, int col);
    boolean isFixed(int row, int col);
    boolean isValidMove(int row, int col, int value);
    boolean isSolved();
    int getHint(int row, int col);
    int[][] getSolution();
}
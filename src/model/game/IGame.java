package model.game;

public interface IGame {
    void newGame();
    void setValue(int row, int col, int value);
    int getValue(int row, int col);
    boolean isFixed(int row, int col);
    boolean isValidMove(int row, int col, int value);
    boolean checkWin();
    int getHint(int row, int col);
    void showSolution();
    int[][] getSolution();   // <-- nuevo
}

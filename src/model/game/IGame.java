package model.game;

public interface IGame {
    void startNewGame();
    boolean insertValue(int row, int col, int value);
    int[][] getBoard();
}

package model.sudoku;

import java.util.Random;

public class Sudoku implements ISudoku {

    private final int SIZE = 6;
    private final int SUBGRID_ROW = 2;
    private final int SUBGRID_COL = 3;

    private int[][] board;
    private int[][] solution;
    private boolean[][] fixed;

    public Sudoku() {
        board = new int[SIZE][SIZE];
        solution = new int[SIZE][SIZE];
        fixed = new boolean[SIZE][SIZE];
    }

    @Override
    public void generateNewGame() {
        clearBoard();
        fillBoard(0, 0);
        copyToSolution();
        removeCells(18);
        markFixedCells();
    }

    private void clearBoard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = 0;
                solution[i][j] = 0;
                fixed[i][j] = false;
            }
        }
    }

    private boolean fillBoard(int row, int col) {
        if (row == SIZE) return true;
        if (col == SIZE) return fillBoard(row + 1, 0);

        int[] nums = {1,2,3,4,5,6};
        shuffle(nums);

        for (int num : nums) {
            if (isSafe(row, col, num)) {
                board[row][col] = num;
                if (fillBoard(row, col + 1)) return true;
                board[row][col] = 0;
            }
        }
        return false;
    }

    private boolean isSafe(int row, int col, int num) {
        for (int x = 0; x < SIZE; x++) if (board[row][x] == num) return false;
        for (int x = 0; x < SIZE; x++) if (board[x][col] == num) return false;
        int startRow = (row / SUBGRID_ROW) * SUBGRID_ROW;
        int startCol = (col / SUBGRID_COL) * SUBGRID_COL;
        for (int i = 0; i < SUBGRID_ROW; i++) {
            for (int j = 0; j < SUBGRID_COL; j++) {
                if (board[startRow + i][startCol + j] == num) return false;
            }
        }
        return true;
    }

    private void shuffle(int[] array) {
        Random rand = new Random();
        for (int i = array.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }

    private void copyToSolution() {
        for (int i = 0; i < SIZE; i++) {
            System.arraycopy(board[i], 0, solution[i], 0, SIZE);
        }
    }

    private void removeCells(int count) {
        Random rand = new Random();
        int removed = 0;
        while (removed < count) {
            int r = rand.nextInt(SIZE);
            int c = rand.nextInt(SIZE);
            if (board[r][c] != 0) {
                board[r][c] = 0;
                removed++;
            }
        }
    }

    private void markFixedCells() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                fixed[i][j] = (board[i][j] != 0);
            }
        }
    }

    @Override
    public boolean isValidMove(int row, int col, int value) {
        if (fixed[row][col] || value < 1 || value > 6) return false;
        int backup = board[row][col];
        board[row][col] = 0;
        boolean safe = isSafe(row, col, value);
        board[row][col] = backup;
        return safe;
    }

    @Override
    public void setValue(int row, int col, int value) {
        if (!fixed[row][col]) board[row][col] = value;
    }

    @Override
    public int getValue(int row, int col) {
        return board[row][col];
    }

    @Override
    public boolean isFixed(int row, int col) {
        return fixed[row][col];
    }

    @Override
    public boolean isSolved() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] != solution[i][j]) return false;
            }
        }
        return true;
    }

    @Override
    public int getHint(int row, int col) {
        if (fixed[row][col] || board[row][col] != 0) return -1;
        for (int num = 1; num <= 6; num++) {
            if (isSafe(row, col, num)) return num;
        }
        return -1;
    }

    @Override
    public int[][] getSolution() {
        return solution;
    }
}
package model.validator;

public interface IValidator {
    boolean isValid(int[][] board, int row, int col, int value);
}

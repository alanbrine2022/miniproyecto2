package model.validator;

public interface IValidator {
    boolean validateMove(int row, int col, int value);
}
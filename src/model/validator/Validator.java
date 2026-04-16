package model.validator;

public class Validator implements IValidator{
    @Override
    public boolean isValid(int[][] board, int row, int col, int value){
        for(int i=0; i<6; i++){
            if(board[row][i] == value){return false;}
        }

        for(int i=0; i<6; i++){
            if(board[i][col] == value){return false;}
        }

        int startRow = row - (row % 2);
        int startCol = col - (col % 3);

        for(int i = startRow; i < startRow + 2; i++){
            for(int j = startCol; j < startCol + 3; j++){
                if(board[i][j] == value){return  false;}
            }
        }

        return true;
    }
}

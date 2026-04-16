package model.sudoku;

import java.util.Random;

public class Sudoku implements ISudoku{
    private int[][] board;

    public Sudoku(){
        board = new int[6][6];
    }

    @Override
    public int getValue(int row, int col){
        return board[row][col];
    }

    @Override
    public void setValue(int row, int col, int value){
        board[row][col] = value;
    }

    @Override
    public int[][] getBoard(){
        return board;
    }

    public boolean fillBorad(){
        return solve(0, 0);
    }

    private boolean solve(int row, int col){
        if(row==6){return true;}

        int nextRow = (col ==5)? row +1 : row;
        int nextCol = (col + 1) % 6;

        int[] numbers = {1, 2, 3, 4, 5, 6};
        shuffleArray(numbers);

        for(int num : numbers){
            if(isSafe(row, col, num)){
                board[row][col] = num;

                if(solve(nextRow, nextCol)){return true;}

                board[row][col] = 0;
            }
        }
        return false;
    }

    private boolean isSafe(int row, int col, int value){
        for(int i=0; i<6; i++){
            if(board[row][i] == value || board[i][col] == value){
                return false;
            }
        }

        int startRow = row - (row % 2);
        int startCol = col - (col % 3);

        for(int i=startRow; i<startRow + 2; i++){
            for(int j=startCol; j<startCol + 3; j++){
                if(board[i][j] == value){return false;}
            }
        }
        return true;
    }

    private void shuffleArray(int[] array){
        Random rand = new Random();

        for(int i = array.length -1; i>0; i--) {
            int j = rand.nextInt(i + 1);
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }

    public void removeNumbers(int count){
        Random rand = new Random();

        while(count<0){
            int row = rand.nextInt(6);
            int col = rand.nextInt(6);

            if(board[row][col] !=0){
                board[row][col] = 0;
                count--;
            }
        }
    }
}

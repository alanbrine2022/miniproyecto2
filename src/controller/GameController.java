package controller;

import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.game.Game;

public class GameController {
    @FXML private GridPane grid;
    @FXML private Label stateLabel;
    @FXML private Label timeLabel;
    @FXML private Label failsLabel;
    @FXML private ProgressBar progressBar;

    private Game game;
    private TextField[][] cells;

    private int fails = 0;
    private int correct=0;

    @FXML
    public void initialize(){
        game = new Game();
        cells = new TextField[6][6];

        createGrid();

        game.startNewGame();
        updateView();
    }

    private void createGrid(){
        for(int row=0; row<6; row++){
            for(int col=0; col<6; col++){
                TextField tf = new TextField();
                tf.setPrefSize(50, 50);

                int r = row;
                int c = col;

                tf.textProperty().addListener((obs, oldVal, newVal) ->{
                    if(!newVal.matches("[1-6]?")){
                        tf.setText("");
                        return;
                    }

                    if(!newVal.isEmpty()){
                        int value = Integer.parseInt(newVal);

                        if(!game.insertValue(r, c, value)){
                            tf.setStyle("-fx-background-color: red");
                            fails++;
                            failsLabel.setText("Errores: " + fails);
                        }else{
                            tf.setStyle("-fx-background-color: lightgreen");
                            correct++;
                            updateProgress();
                            checkWin();
                        }
                    }
                });

                cells[row][col] = tf;
                grid.add(tf, col, row);
            }
        }
    }

    private void updateView(){
        int[][] board = game.getBoard();

        for(int i = 0; i<6; i++){
            for(int j=0; j<6; j++){
                if(board[i][j] != 0){
                    cells[i][j].setText(String.valueOf(board[i][j]));
                    cells[i][j].setDisable(true);
                }else{
                    cells[i][j].setText("");
                    cells[i][j].setDisable(false);
                    cells[i][j].setStyle("");
                }
            }
        }
    }

    private void checkWin(){
        if(correct >= 36){stateLabel.setText("¡Ganaste!");}
    }

    private void updateProgress(){
        double progress = (double) correct/36;
        progressBar.setProgress(progress);
    }

    public void startGame(){
        game.startNewGame();
        fails = 0;
        correct = 0;
    }

    @FXML
    private void new_game(){
        startGame();
    }

    @FXML
    private void restart(){startGame();}

    @FXML
    private void exit(){
        Stage stage = (Stage) grid.getScene().getWindow();
        stage.close();
        stage.close();
    }

    @FXML
    private void hint(){
        stateLabel.setText("Esta basura no hace nada");
    }

    @FXML
    private void show_solution(){
        stateLabel.setText("Mostrando solución...");
        int[][] board= game.getBoard();

        for(int i=0; i<6; i++){
            for(int j=0; j<6; j++){
                cells[i][j].setText(String.valueOf(board[i][j]));
            }
        }
    }
}

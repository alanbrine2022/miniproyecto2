package controller;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import model.game.IGame;

public class GameController {

    private IGame game;

    @FXML private GridPane sudokuGrid;
    @FXML private Label statusLabel;
    @FXML private Label timerLabel;
    @FXML private Label failsLabel;
    @FXML private ProgressBar progressBar;
    @FXML private Button newGameButton;
    @FXML private Button hintButton;
    @FXML private Button solutionButton;
    @FXML private Button resetButton;
    @FXML private Button exitButton;

    private TextField[][] cells = new TextField[6][6];
    private int selectedRow = -1;
    private int selectedCol = -1;
    private int fails = 0;

    private boolean updatingBoard = false;

    public void setGame(IGame game) {
        this.game = game;
    }

    @FXML
    public void initialize() {
        createBoard();
        setupButtons();
    }

    public void initializeBoard() {
        game.newGame();
        updateBoard();
    }

    private void createBoard() {
        sudokuGrid.getChildren().clear();
        sudokuGrid.setAlignment(Pos.CENTER);
        sudokuGrid.setGridLinesVisible(false);
        sudokuGrid.setHgap(0);
        sudokuGrid.setVgap(0);

        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 6; col++) {
                TextField cell = new TextField();
                cell.setPrefSize(72, 72);
                cell.setAlignment(Pos.CENTER);
                cell.setFont(javafx.scene.text.Font.font(26));

                int top    = (row % 2 == 0) ? 3 : 1;
                int left   = (col % 3 == 0) ? 3 : 1;
                int bottom = (row == 5)      ? 3 : 1;
                int right  = (col == 5)      ? 3 : 1;

                cell.setStyle(
                    "-fx-border-color: #2c3e50;" +
                    "-fx-border-width: " + top + " " + right + " " + bottom + " " + left + ";" +
                    "-fx-background-color: #ffffff;" +
                    "-fx-text-fill: #2c3e50;"
                );

                final int r = row;
                final int c = col;

                cell.textProperty().addListener((obs, old, newText) -> {
                    if (updatingBoard) return;
                    handleTextChange(r, c, newText, cell);
                });

                cell.setOnMouseClicked(e -> {
                    selectedRow = r;
                    selectedCol = c;
                });

                cell.setOnKeyPressed(e -> handleKeyboardNavigation(e, r, c));

                cells[row][col] = cell;
                sudokuGrid.add(cell, col, row);
            }
        }
    }

    private void handleTextChange(int row, int col, String newText, TextField cell) {
        if (newText.isEmpty()) {
            game.setValue(row, col, 0);
            applyCellStyle(cell, row, col, CellState.EMPTY);
            statusLabel.setText("");
            updateProgress();
            return;
        }

        if (newText.length() > 1) {
            updatingBoard = true;
            cell.setText(newText.substring(newText.length() - 1));
            updatingBoard = false;
            return;
        }

        try {
            int value = Integer.parseInt(newText);
            if (value >= 1 && value <= 6) {
                if (game.isValidMove(row, col, value)) {
                    game.setValue(row, col, value);
                    applyCellStyle(cell, row, col, CellState.CORRECT);
                    statusLabel.setText("Número correcto");
                    updateProgress();
                    if (game.checkWin()) {
                        statusLabel.setText("¡Felicidades! Has ganado");
                        progressBar.setProgress(1.0);
                    }
                } else {
                    applyCellStyle(cell, row, col, CellState.ERROR);
                    statusLabel.setText("Número inválido en esta posición");
                    fails++;
                    failsLabel.setText("Errores: " + fails);
                }
            } else {
                updatingBoard = true;
                cell.setText("");
                updatingBoard = false;
            }
        } catch (NumberFormatException e) {
            updatingBoard = true;
            cell.setText("");
            updatingBoard = false;
        }
    }

    private enum CellState { EMPTY, CORRECT, ERROR, FIXED, HINT }

    private void applyCellStyle(TextField cell, int row, int col, CellState state) {
        int top   = (row % 2 == 0) ? 3 : 1;
        int left  = (col % 3 == 0) ? 3 : 1;
        int bottom = (row == 5)    ? 3 : 1;
        int right  = (col == 5)    ? 3 : 1;
        String border = "-fx-border-color: #2c3e50;" +
                        "-fx-border-width: " + top + " " + right + " " + bottom + " " + left + ";";

        switch (state) {
            case FIXED:
                cell.setStyle(border +
                    "-fx-background-color: #d5e8f5;" +
                    "-fx-text-fill: #1a252f;" +
                    "-fx-font-weight: bold;");
                break;
            case CORRECT:
                cell.setStyle(border +
                    "-fx-background-color: #d4efdf;" +
                    "-fx-text-fill: #1e8449;");
                break;
            case ERROR:
                cell.setStyle(border +
                    "-fx-background-color: #fadbd8;" +
                    "-fx-text-fill: #c0392b;");
                break;
            case HINT:
                cell.setStyle(border +
                    "-fx-background-color: #fef9e7;" +
                    "-fx-text-fill: #d35400;" +
                    "-fx-font-weight: bold;");
                break;
            default:
                cell.setStyle(border +
                    "-fx-background-color: #ffffff;" +
                    "-fx-text-fill: #2c3e50;");
        }
    }

    private void handleKeyboardNavigation(javafx.scene.input.KeyEvent e, int row, int col) {
        KeyCode code = e.getCode();
        if (code.isArrowKey()) {
            int newRow = row;
            int newCol = col;
            if (code == KeyCode.RIGHT && col < 5) newCol++;
            if (code == KeyCode.LEFT  && col > 0) newCol--;
            if (code == KeyCode.DOWN  && row < 5) newRow++;
            if (code == KeyCode.UP    && row > 0) newRow--;

            selectedRow = newRow;
            selectedCol = newCol;
            cells[selectedRow][selectedCol].requestFocus();
            e.consume();
        }
    }

    private void updateBoard() {
        updatingBoard = true;
        fails = 0;
        failsLabel.setText("Errores: 0");
        statusLabel.setText("");
        progressBar.setProgress(0);

        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                int value = game.getValue(i, j);
                cells[i][j].setText(value == 0 ? "" : String.valueOf(value));
                cells[i][j].setEditable(!game.isFixed(i, j));

                if (game.isFixed(i, j)) {
                    applyCellStyle(cells[i][j], i, j, CellState.FIXED);
                } else {
                    applyCellStyle(cells[i][j], i, j, CellState.EMPTY);
                }
            }
        }
        updatingBoard = false;
        updateProgress();
    }

    private void updateProgress() {
        int total = 0;
        int filled = 0;
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                if (!game.isFixed(i, j)) {
                    total++;
                    if (game.getValue(i, j) != 0 && game.isValidMove(i, j, game.getValue(i, j))) {
                        filled++;
                    }
                }
            }
        }
        double progress = (total == 0) ? 0 : (double) filled / total;
        progressBar.setProgress(progress);
    }

    private void setupButtons() {
        newGameButton.setOnAction(e -> {
            game.newGame();
            updateBoard();
        });

        resetButton.setOnAction(e -> {
            updatingBoard = true;
            fails = 0;
            failsLabel.setText("Errores: 0");
            statusLabel.setText("");
            for (int i = 0; i < 6; i++) {
                for (int j = 0; j < 6; j++) {
                    if (!game.isFixed(i, j)) {
                        game.setValue(i, j, 0);
                        cells[i][j].setText("");
                        applyCellStyle(cells[i][j], i, j, CellState.EMPTY);
                    }
                }
            }
            updatingBoard = false;
            progressBar.setProgress(0);
        });

        hintButton.setOnAction(e -> {
            if (selectedRow >= 0 && selectedCol >= 0) {
                int hint = game.getHint(selectedRow, selectedCol);
                if (hint != -1) {
                    updatingBoard = true;
                    cells[selectedRow][selectedCol].setText(String.valueOf(hint));
                    updatingBoard = false;
                    game.setValue(selectedRow, selectedCol, hint);
                    applyCellStyle(cells[selectedRow][selectedCol], selectedRow, selectedCol, CellState.HINT);
                    statusLabel.setText("Pista: " + hint + " en (" + (selectedRow + 1) + "," + (selectedCol + 1) + ")");
                    updateProgress();
                    if (game.checkWin()) statusLabel.setText("¡Felicidades! Has ganado ");
                } else {
                    statusLabel.setText("No hay pista disponible para esta celda");
                }
            } else {
                statusLabel.setText("Selecciona una celda primero");
            }
        });

        solutionButton.setOnAction(e -> {
            updatingBoard = true;
            int[][] sol = game.getSolution();
            for (int i = 0; i < 6; i++) {
                for (int j = 0; j < 6; j++) {
                    cells[i][j].setText(String.valueOf(sol[i][j]));
                    cells[i][j].setEditable(false);
                    if (game.isFixed(i, j)) {
                        applyCellStyle(cells[i][j], i, j, CellState.FIXED);
                    } else {
                        applyCellStyle(cells[i][j], i, j, CellState.HINT);
                    }
                }
            }
            updatingBoard = false;
            progressBar.setProgress(1.0);
            statusLabel.setText("Solución mostrada — inicia un nuevo juego para continuar");
        });

        exitButton.setOnAction(e -> {
            javafx.application.Platform.exit();
        });
    }
}

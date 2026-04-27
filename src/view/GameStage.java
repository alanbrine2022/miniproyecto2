package view;

import controller.GameController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.game.Game;
import model.sudoku.Sudoku;
import model.validator.Validator;

public class GameStage {

    public static void start(Stage stage){
        try {
            Sudoku sudoku = new Sudoku();
            Validator validator = new Validator(sudoku);
            Game game = new Game(sudoku, validator);

            FXMLLoader loader = new FXMLLoader(GameStage.class.getResource("Interface.fxml"));
            Parent root = loader.load();

            GameController controller = loader.getController();
            controller.setGame(game);
            controller.initializeBoard();

            Scene scene = new Scene(root, 900, 650);
            // CSS habilitado
            scene.getStylesheets().add(GameStage.class.getResource("styles.css").toExternalForm());

            stage.setTitle("Sudoku 6x6 - Mini Proyecto 2");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.show();
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}

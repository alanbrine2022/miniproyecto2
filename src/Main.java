import javafx.application.Application;
import javafx.stage.Stage;
import view.GameStage;

public class Main extends Application{
    @Override
    public void start(Stage stage){GameStage.start(stage);}
    public static void main(String[] args){launch(args);}
}

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TextQuestGame extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader startLoader = new FXMLLoader(getClass().getResource("startScreen.fxml"));
        Scene startScene = new Scene(startLoader.load(), 2560, 1600);

        StartScreenController startController = startLoader.getController();
        startController.setPrimaryStage(primaryStage);

        primaryStage.setTitle("Shadows of Filderville");
        primaryStage.setScene(startScene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
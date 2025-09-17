import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

public class StartScreenController {
    @FXML private TextField nameField;
    @FXML private Button warriorButton;
    @FXML private Button wizardButton;
    @FXML private Button bardButton;
    @FXML private Button paladinButton;
    @FXML private Button startButton;
    @FXML private VBox startScreen;

    private Stage primaryStage;
    private Scene gameScene;
    private String selectedClass;

    public void setGameScene(Scene gameScene) {
        this.gameScene = gameScene;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @FXML
    private void initialize() {
        warriorButton.setOnAction(e -> {
            selectedClass = "WARRIOR"; // Английское название
            updateButtonStyles();
        });
        wizardButton.setOnAction(e -> {
            selectedClass = "WIZARD";  // Английское название
            updateButtonStyles();
        });
        bardButton.setOnAction(e -> {
            selectedClass = "BARD";    // Английское название
            updateButtonStyles();
        });
        paladinButton.setOnAction(e -> {
            selectedClass = "PALADIN"; // Английское название
            updateButtonStyles();
        });

        updateButtonStyles();
    }

    private void updateButtonStyles() {
        warriorButton.setStyle("-fx-background-color: transparent; -fx-border-color: transparent; -fx-border-width: 2;");
        wizardButton.setStyle("-fx-background-color: transparent; -fx-border-color: transparent; -fx-border-width: 2;");
        bardButton.setStyle("-fx-background-color: transparent; -fx-border-color: transparent; -fx-border-width: 2;");
        paladinButton.setStyle("-fx-background-color: transparent; -fx-border-color: transparent; -fx-border-width: 2;");

        if (selectedClass != null) {
            switch (selectedClass) {
                case "WARRIOR":
                    warriorButton.setStyle("-fx-background-color: transparent; -fx-border-color: #4CAF50; -fx-border-width: 2; -fx-border-radius: 10;");
                    break;
                case "WIZARD":
                    wizardButton.setStyle("-fx-background-color: transparent; -fx-border-color: #4CAF50; -fx-border-width: 2; -fx-border-radius: 10;");
                    break;
                case "BARD":
                    bardButton.setStyle("-fx-background-color: transparent; -fx-border-color: #4CAF50; -fx-border-width: 2; -fx-border-radius: 10;");
                    break;
                case "PALADIN":
                    paladinButton.setStyle("-fx-background-color: transparent; -fx-border-color: #4CAF50; -fx-border-width: 2; -fx-border-radius: 10;");
                    break;
            }
        }
    }

    @FXML
    private void startGame() {
        String name = nameField.getText().trim();
        String characterClass = selectedClass;

        if (name.isEmpty() || characterClass == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Error");
            alert.setHeaderText("Please fill in all fields.");
            alert.setContentText("Please enter the character's name and select a class.");
            alert.showAndWait();
            return;
        }

        Player player = new Player(name, characterClass); // Передача английского названия

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/gameScreen.fxml"));
            Parent root = loader.load();
            gameScene = new Scene(root, 1442, 1024);

            GameScreenController gameController = loader.getController();
            gameController.setPrimaryStage(primaryStage);
            gameController.setStartScene(primaryStage.getScene());

            StoryManager storyManager = new StoryManager(player, gameController);
            gameController.initializeGame(player, storyManager);

            primaryStage.setScene(gameScene);
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
            Alert errorAlert = new Alert(Alert.AlertType.ERROR);
            errorAlert.setTitle("Loading error");
            errorAlert.setHeaderText("Failed to load the game scene.");
            errorAlert.setContentText("Please check the path to gameScreen.fxml or look for any errors: " + e.getMessage());
            errorAlert.showAndWait();
        }
    }
}
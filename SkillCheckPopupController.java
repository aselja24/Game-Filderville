import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;

public class SkillCheckPopupController implements Initializable {
    @FXML private Label skillCheckLabel;
    @FXML private Button rollButton;
    @FXML private VBox root; // Убедитесь, что эта строка присутствует

    private Stage stage;
    private StoryManager storyManager;
    private Player player;
    private int choiceIndex;
    private String skill;
    private int dc;
    private int modifier;

    public void setData(Stage stage, StoryManager storyManager, Player player, int choiceIndex, String skill, int dc, int modifier) {
        this.stage = stage;
        this.storyManager = storyManager;
        this.player = player;
        this.choiceIndex = choiceIndex;
        this.skill = skill;
        this.dc = dc;
        this.modifier = modifier;

        skillCheckLabel.setText("Skill check: " + skill + " (DC " + dc + ")");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        rollButton.setOnAction(event -> rollDice());
    }

    private void rollDice() {
        Random random = new Random();
        int roll = random.nextInt(20) + 1;
        int total = roll + modifier;
        boolean success = total >= dc;
        root.setStyle("-fx-background-color: " + (success ? "#90EE90" : "#FF6347") + ";");
        rollButton.setDisable(true);

        new java.util.Timer().schedule(
                new java.util.TimerTask() {
                    @Override
                    public void run() {
                        javafx.application.Platform.runLater(() -> {
                            stage.close();
                            String result = storyManager.makeChoice(choiceIndex);
                            if (result != null) {
                                GameScreenController controller = (GameScreenController) storyManager.getCurrentNode().getController();
                                if (controller != null) {
                                    controller.updateAfterSkillCheck(result);
                                }
                            }
                        });
                    }
                },
                1500
        );
    }
}
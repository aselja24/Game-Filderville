import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Dialog;
import javafx.scene.layout.StackPane;
import javafx.geometry.Insets;
import java.util.Objects;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Modality;
import java.io.IOException;

public class GameScreenController {
    @FXML private TextArea storyText;
    @FXML private TextArea inventoryText;
    @FXML private VBox choicesBox;
    @FXML private Button backButton;
    @FXML private ImageView classImage;
    @FXML private Label hpLabel;
    @FXML private Label acLabel;
    @FXML private Label strBox;
    @FXML private Label intBox;
    @FXML private Label dexBox;
    @FXML private Label wisBox;
    @FXML private Label chaBox;
    @FXML private Label nicknameLabel;

    private Stage skillCheckStage;
    private Stage primaryStage;
    private Scene startScene;
    private Player player;
    private StoryManager storyManager;
    private Runnable updateChoices;

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void setStartScene(Scene startScene) {
        this.startScene = startScene;
    }

    public void updateAfterSkillCheck(String result) {
        storyText.setText(result);
        updateInventoryAndPlayerInfo();
        if (storyManager.isGameOver()) {
            handleGameOver();
        } else {
            updateChoices.run();
        }
    }

    public void handleSkillCheckResult(int nextNodeId) {
        String result = storyManager.makeChoice(nextNodeId);
        updateAfterSkillCheck(result);
    }

    private void showSkillCheckPopup(Choice choice, int index) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("skillCheckPopup.fxml"));
            Parent root = loader.load();
            SkillCheckPopupController popupController = loader.getController();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Skill check");

            this.skillCheckStage = stage;

            String skill = choice.getSkill();
            int dc = choice.getDc();
            int modifier = player.getSkillModifier(skill);
            popupController.setData(stage, storyManager, player, index, skill, dc, modifier);

            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Stage getSkillCheckStage() {
        return skillCheckStage;
    }

    public void initializeGame(Player player, StoryManager storyManager) {
        this.player = player;
        this.storyManager = storyManager;
        this.storyManager.setController(this);

        updatePlayerInfo();
        storyText.setText(storyManager.getCurrentNode().getDescription());

        updateChoices = () -> {
            choicesBox.getChildren().clear();
            StoryNode currentNode = storyManager.getCurrentNode();
            for (int i = 0; i < currentNode.getChoices().size(); i++) {
                Choice choice = currentNode.getChoices().get(i);
                if (choice.getItemRequired() == null || storyManager.hasItem(choice.getItemRequired())) {
                    Button choiceButton = new Button(choice.getText());
                    final int index = i;
                    choiceButton.setOnAction(event -> {
                        if (choice.getSkill() != null) {
                            showSkillCheckPopup(choice, index);
                        } else {
                            String result = storyManager.makeChoice(index);
                            storyText.setText(result);
                            StringBuilder inv = new StringBuilder("Inventory: ");
                            storyManager.getInventory().forEach((item, has) -> {
                                if (has) inv.append(item).append(", ");
                            });
                            inventoryText.setText((inv.length() > 12 ? inv.substring(0, inv.length() - 2) : "Inventory is empty"));
                            updatePlayerInfo();
                            if (storyManager.isGameOver()) {
                                choicesBox.getChildren().clear();
                                Button restartButton = new Button("Start over");
                                restartButton.setOnAction(re -> primaryStage.setScene(startScene));
                                choicesBox.getChildren().add(restartButton);
                            } else {
                                updateChoices.run();
                            }
                        }
                    });
                    choiceButton.setStyle("-fx-background-color: #BFB6AE; -fx-text-fill: black;");
                    choicesBox.getChildren().add(choiceButton);
                }
            }
        };

        inventoryText.setText("Your inventory is empty.\n");
        updateChoices.run();
    }

    private void showSkillCheckDialog(Choice choice, int index) {
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Skill Check");
        Stage dialogStage = (Stage) dialog.getDialogPane().getScene().getWindow();
        dialogStage.setWidth(600);
        dialogStage.setHeight(250);

        StackPane content = new StackPane();
        content.setPadding(new Insets(10));
        Label thresholdLabel = new Label("Threshold:" + choice.getDc());
        Label resultLabel = new Label();
        Button rollButton = new Button("Roll the dice");

        rollButton.setOnAction(e -> {
            int roll = player.rollDice(20);
            int modifier = player.getSkillModifier(choice.getSkill());
            int total = roll + modifier;
            boolean success = total >= choice.getDc();
            resultLabel.setText("Rolled:" + roll + " + " + modifier + " = " + total);
            content.setStyle("-fx-background-color: " + (success ? "lightgreen" : "lightcoral") + ";");
            dialogStage.setOnCloseRequest(ev -> {
                String result = storyManager.makeChoice(index);
                storyText.setText(result);
                updateInventoryAndPlayerInfo();
                if (storyManager.isGameOver()) {
                    handleGameOver();
                } else {
                    updateChoices.run();
                }
            });
        });

        content.getChildren().addAll(thresholdLabel, resultLabel, rollButton);
        StackPane.setMargin(thresholdLabel, new Insets(10, 0, 0, 0));
        StackPane.setMargin(resultLabel, new Insets(40, 0, 0, 0));
        StackPane.setMargin(rollButton, new Insets(80, 0, 0, 0));
        dialog.getDialogPane().setContent(content);
        dialog.showAndWait();
    }

    private void updateInventoryAndPlayerInfo() {
        StringBuilder inv = new StringBuilder("Inventory: ");
        storyManager.getInventory().forEach((item, has) -> {
            if (has) inv.append(item).append(", ");
        });
        inventoryText.setText((inv.length() > 12 ? inv.substring(0, inv.length() - 2) : "Inventory is empty"));
        updatePlayerInfo();
    }

    private void handleGameOver() {
        choicesBox.getChildren().clear();
        Button restartButton = new Button("Start over");
        restartButton.setOnAction(re -> primaryStage.setScene(startScene));
        choicesBox.getChildren().add(restartButton);
    }

    private void updatePlayerInfo() {
        if (player == null) return;

        hpLabel.setText("HP: " + player.getHitPoints());
        nicknameLabel.setText(player.getName());

        String classImagePath;
        switch (player.getCharacterClass()) {
            case WARRIOR:
                classImagePath = "resource/warrion.jpg";
                strBox.setText("+" + (player.getStrength() + 2));
                dexBox.setText("+" + player.getDexterity());
                intBox.setText(String.valueOf(player.getIntelligence() - 1));
                wisBox.setText("+" + (player.getWisdom() + 2));
                chaBox.setText("+" + (player.getCharisma() + 2));
                break;
            case WIZARD:
                classImagePath = "resource/wizzard.jpg";
                strBox.setText("+" + player.getStrength());
                dexBox.setText("+" + player.getDexterity());
                intBox.setText("+" + (player.getIntelligence() + 2));
                wisBox.setText("+" + player.getWisdom());
                chaBox.setText("+" + player.getCharisma());
                break;
            case BARD:
                classImagePath = "resource/bard.jpg";
                strBox.setText("+" + player.getStrength());
                dexBox.setText("+" + player.getDexterity());
                intBox.setText("+" + player.getIntelligence());
                wisBox.setText("+" + player.getWisdom());
                chaBox.setText("+" + (player.getCharisma() + 2));
                break;
            case PALADIN:
                classImagePath = "resource/paladin.jpg";
                strBox.setText("+" + (player.getStrength() + 1));
                dexBox.setText("+" + player.getDexterity());
                intBox.setText("+" + player.getIntelligence());
                wisBox.setText("+" + (player.getWisdom() + 1));
                chaBox.setText("+" + player.getCharisma());
                break;
            default:
                classImagePath = "default.jpg";
        }

        try {
            classImage.setImage(new Image(Objects.requireNonNull(getClass().getResource(classImagePath)).toExternalForm()));
        } catch (NullPointerException e) {
            System.out.println("Error loading image for class:" + player.getCharacterClass());
        }
    }

    @FXML
    private void backToStart() {
        primaryStage.setScene(startScene);
    }
}
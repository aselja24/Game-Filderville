import java.util.ArrayList;
import java.util.List;

class StoryNode {
    private int id;
    private String description;
    private List<Choice> choices;

    public StoryNode(int id, String description) {
        this.id = id;
        this.description = description;
        this.choices = new ArrayList<>();
    }
    private GameScreenController controller;

    public void setController(GameScreenController controller) {
        this.controller = controller;
    }

    public GameScreenController getController() {
        return controller;
    }

    public void addChoice(Choice choice) {
        choices.add(choice);
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public List<Choice> getChoices() {
        return new ArrayList<>(choices);
    }

}


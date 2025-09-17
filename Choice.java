class Choice {
    private String text;
    private int nextNodeId;
    private String skill;
    private int dc;
    private String successOutcome;
    private String failureOutcome;
    private int successNodeId;
    private int failureNodeId;
    private int hpLoss;
    private int goldChange;
    private String itemAdd;
    private String itemRequired;

    public Choice(String text, int nextNodeId) {
        this.text = text;
        this.nextNodeId = nextNodeId;
        this.successNodeId = nextNodeId;
        this.failureNodeId = nextNodeId;
    }

    public Choice(String text,
                  int nextNodeId,
                  String skill,
                  int dc,
                  String successOutcome,
                  String failureOutcome,
                  int successNodeId,
                  int failureNodeId,
                  int hpLoss,
                  int goldChange,
                  String itemAdd,
                  String itemRequired) {
        this.text = text;
        this.nextNodeId = nextNodeId;
        this.skill = skill;
        this.dc = dc;
        this.successOutcome = successOutcome;
        this.failureOutcome = failureOutcome;
        this.successNodeId = successNodeId;
        this.failureNodeId = failureNodeId;
        this.hpLoss = hpLoss;
        this.goldChange = goldChange;
        this.itemAdd = itemAdd;
        this.itemRequired = itemRequired;
    }

    public String getText() { return text; }
    public int getNextNodeId() { return nextNodeId; }
    public String getSkill() { return skill; }
    public int getDc() { return dc; }
    public String getSuccessOutcome() { return successOutcome; }
    public String getFailureOutcome() { return failureOutcome; }
    public int getSuccessNodeId() { return successNodeId; }
    public int getFailureNodeId() { return failureNodeId; }
    public int getHpLoss() { return hpLoss; }
    public int getGoldChange() { return goldChange; }
    public String getItemAdd() { return itemAdd; }
    public String getItemRequired() { return itemRequired; }
}
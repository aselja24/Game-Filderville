// Класс для противника
class Enemy {
    private String name;
    private int hitPoints;
    private int armorClass;
    private String attackName;
    private String attackDice;

    public Enemy(String name, int hitPoints, int armorClass, String attackName, String attackDice) {
        this.name = name;
        this.hitPoints = hitPoints;
        this.armorClass = armorClass;
        this.attackName = attackName;
        this.attackDice = attackDice;
    }

    int rollDamage(String dice) {
        String[] parts = dice.split("d");
        int count = Integer.parseInt(parts[0]);
        int sides = Integer.parseInt(parts[1]);
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += (int) (Math.random() * sides) + 1;
        }
        return total;
    }

    public String getName() {
        return name;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public int getArmorClass() {
        return armorClass;
    }

    public String getAttackName() {
        return attackName;
    }

    public String getAttackDice() {
        return attackDice;
    }

    public void takeDamage(int damage) {
        hitPoints = Math.max(0, hitPoints - damage);
    }

    public boolean isAlive() {
        return hitPoints > 0;
    }
}
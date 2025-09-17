import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Locale;

// Перечисление для классов персонажа
enum CharacterClass {
    WARRIOR, WIZARD, BARD, PALADIN
}

// Основной класс персонажа
public class Player {
    private String name;
    private CharacterClass characterClass;
    private int hitPoints; // Телосложение (HP)
    private int armorClass; // Класс защиты (КЗ)
    private int strength;
    private int intelligence;
    private int dexterity;
    private int wisdom;
    private int charisma; // Харизма
    private List<Ability> abilities; // Инвентарь и способности
    private Random random; // Для бросков кубиков

    public Player(String name, String characterClass) {
        this.name = name;
        try {
            this.characterClass = CharacterClass.valueOf(characterClass.toUpperCase()); // Исправлено
        } catch (IllegalArgumentException e) {
            this.characterClass = CharacterClass.WARRIOR; // Значение по умолчанию
        }
        this.abilities = new ArrayList<>();
        this.random = new Random();
        initializeCharacter();
    }

    // Класс для представления способности или предмета
    class Ability {
        private String name;
        private String description;
        private String damageDice;
        private String abilityType;

        public Ability(String name, String description, String damageDice, String abilityType) {
            this.name = name;
            this.description = description;
            this.damageDice = damageDice;
            this.abilityType = abilityType;
        }

        public String getName() {
            return name;
        }

        public String getDescription() {
            return description;
        }

        public String getDamageDice() {
            return damageDice;
        }

        public String getAbilityType() {
            return abilityType;
        }
    }

    // Инициализация характеристик и способностей в зависимости от класса
    private void initializeCharacter() {
        switch (characterClass) {
            case WARRIOR:
                hitPoints = 18;
                armorClass = 13;
                strength = 2;
                intelligence = -3;
                dexterity = 1;
                wisdom = 0;
                charisma = -1;
                abilities.add(new Ability("Draconic Longsword",
                        "Longsword with a dragon-shaped hilt. Grants Draconic language proficiency.", "1d8", "Weapon"));
                abilities.add(new Ability("Dagger of Blindsight",
                        "Dagger with blindsight properties.", "1d4", "Weapon"));
                break;
            case WIZARD:
                hitPoints = 15;
                armorClass = 10;
                strength = 0;
                intelligence = 3;
                dexterity = -2;
                wisdom = 2;
                charisma = 0;
                abilities.add(new Ability("Witch Bolt",
                        "A beam of crackling blue energy deals 1d12 lightning damage.", "1d12", "Spell"));
                abilities.add(new Ability("Control Winds",
                        "Manipulate wind direction and strength.", "1d8", "Spell"));
                break;
            case BARD:
                hitPoints = 12;
                armorClass = 10;
                strength = 0;
                intelligence = 2;
                dexterity = 2;
                wisdom = 0;
                charisma = 4;
                abilities.add(new Ability("Command",
                        "Issue a one-word command to a creature. Wisdom save DC 12.", "0", "Spell"));
                abilities.add(new Ability("Suggestion",
                        "Suggest a course of action. Wisdom save DC 12.", "0", "Spell"));
                break;
            case PALADIN:
                hitPoints = 20;
                armorClass = 15;
                strength = 2;
                intelligence = 1;
                dexterity = -4;
                wisdom = 2;
                charisma = -1;
                abilities.add(new Ability("Dawnbringer",
                        "Longsword that radiates light.", "1d8", "Weapon"));
                abilities.add(new Ability("Divine Favor",
                        "Weapon attacks deal extra 1d4 radiant damage.", "1d4", "Spell"));
                break;
        }
    }


    int rollDice(int sides) {
        return random.nextInt(sides) + 1;
    }

    public boolean makeSkillCheck(String skill, int dc) {
        int modifier = getSkillModifier(skill);
        int roll = rollDice(20);
        int total = roll + modifier;
        System.out.printf("Throw to %s: %d + %d = %d (versus DC %d)%n", skill, roll, modifier, total, dc);
        return total > dc;
    }

    // Получение модификатора для навыка
    int getSkillModifier(String skill) {
        switch (skill.toLowerCase(Locale.ENGLISH)) { // Исправлено
            case "athletics":
                return strength;
            case "arcana":
            case "history":
            case "religion":
                return intelligence;
            case "acrobatics":
            case "sleight of hand":
            case "stealth":
                return dexterity;
            case "perception":
            case "insight":
            case "medicine":
                return wisdom;
            case "performance":
            case "deception":
            case "intimidation":
            case "persuasion":
                return charisma;
            default:
                return 0;
        }
    }

    // Пробитие КЗ противника (бросок d20)
    public boolean attemptToHit(int enemyAC) {
        int modifier = (characterClass == CharacterClass.WIZARD) ? intelligence : strength;
        int roll = rollDice(20) + modifier;
        return roll >= enemyAC;
    }

    // Нанесение урона (используется кость способности)
    public int dealDamage(String abilityName) {
        Ability ability = abilities.stream()
                .filter(a -> a.getName().equalsIgnoreCase(abilityName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Ability'" + abilityName + "' not found for the character " + name));

        String dice = ability.getDamageDice();
        if (dice.equals("0")) return 0;


        String[] parts = dice.split("d");
        int count = Integer.parseInt(parts[0]);
        int sides = Integer.parseInt(parts[1]);
        int totalDamage = 0;
        for (int i = 0; i < count; i++) {
            totalDamage += rollDice(sides);
        }
        return totalDamage;
    }

    // Получение урона
    public void takeDamage(int damage) {
        hitPoints = Math.max(0, hitPoints - damage);
    }

    // Проверка, жив ли персонаж
    public boolean isAlive() {
        return hitPoints > 0;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public CharacterClass getCharacterClass() {
        return characterClass;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public int getArmorClass() {
        return armorClass;
    }

    public List<Ability> getAbilities() {
        return new ArrayList<>(abilities);
    }
    public int getStrength() {
        return strength;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public int getDexterity() {
        return dexterity;
    }

    public int getWisdom() {
        return wisdom;
    }

    public int getCharisma() {
        return charisma;
    }


    public String getStats() {
        return String.format(
                "Name: %s\nClass: %s\nHealth: %d\nArmor Class: %d\nStrength: %d\nIntelligence: %d\nDexterity: %d\nWisdom: %d\nCharisma: %d",
                name, characterClass, hitPoints, armorClass, strength, intelligence, dexterity, wisdom, charisma
        );
    }
}
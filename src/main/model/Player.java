package model;

import java.util.Random;

// Player represents a playable character in the game with various attributes 
// related to their energy, grades, rank, and personal stats such as health, charisma, hygiene, 
// intelligence, kindness, and intimidation. The player can perform various actions, such as studying, 
// gaming, socializing, and exercising, which affect their attributes. The player also has a rank 
// based on performance in the game, with modifiers that increase as the player progresses.
//
// Attributes:
// - Constants for initial player values (e.g., energy, grades, win rate).
// - Various attributes representing the player's energy, grades, rank, and skills (health, charisma, etc.)
// - Modifiers for stats that affect how attributes increase (e.g., healthMod, charismaMod).
// - Random objects for simulating randomness in game outcomes (e.g., rank changes, win/loss outcomes).
//
// Methods:
// - Actions like study, game, socialize, shower, and exercise that modify the player's attributes.
// - Methods to get and set player attributes with validation and capping.
// - A method to determine the player's rank name based on their current rank.
public class Player {

    public static final int INITIAL_ENERGY = 100;

    public static final int INITIAL_GRADE = 70;
    public static final int INITIAL_RANK = 70;

    public static final int INITIAL_KINDNESS = 0;
    public static final int INITIAL_INTIMIDATION = 0;

    public static final int INITIAL_HEALTH = 15;
    public static final int INITIAL_CHARISMA = 50;
    public static final int INITIAL_HYGIENE = 50;
    public static final int INITIAL_INTELLIGENCE = 50;
    public static final double INITIAL_WIN_RATE = 0.50;

    public static final double INITIAL_HEALTH_MODIFIER = 1.1;
    public static final double INITIAL_CHARISMA_MODIFIER = 1.05;
    public static final double INITIAL_INTELLIGENCE_MODIFIER = 1.05;
    public static final double INITIAL_WIN_RATE_MODIFIER = 1.05;

    public static final double DECAY_RATE = 0.98;

    private String name;

    private int energy;
    private int grades;
    private int rank;
    private String rankName;
    private int kindness;
    private int intimidation;
    private double health;
    private double charisma;
    private double hygiene;
    private double intelligence;
    private double winRate;
    private double healthMod;
    private double charismaMod;
    private double intelligenceMod;
    private double winRateMod;

    private Random rankChange;
    private Random winOrLose;

    // EFFECTS: contructs a player with given name, initial grades, rank,
    // rankName, winRate, skill stats, and skill stat modifiers
    public Player(String name) {

        this.name = name;

        this.energy = INITIAL_ENERGY;
        this.grades = INITIAL_GRADE;
        this.rank = INITIAL_RANK;

        this.kindness = INITIAL_KINDNESS;
        this.intimidation = INITIAL_INTIMIDATION;
        this.health = INITIAL_HEALTH;
        this.charisma = INITIAL_CHARISMA;
        this.hygiene = INITIAL_HYGIENE;
        this.intelligence = INITIAL_INTELLIGENCE;
        this.winRate = INITIAL_WIN_RATE;

        this.healthMod = INITIAL_HEALTH_MODIFIER;
        this.charismaMod = INITIAL_CHARISMA_MODIFIER;
        this.intelligenceMod = INITIAL_INTELLIGENCE_MODIFIER;
        this.winRateMod = INITIAL_WIN_RATE_MODIFIER;

    }

    // MODIFIES: this
    // EFFECTS: increases intelligence by intelligenceMod
    public void study() {
        energy -= 20;
        if (intelligence < 100 && ((intelligence * intelligenceMod) <= 100)) {
            intelligence = intelligence * intelligenceMod;
        } else {
            intelligence = 100;
        }
        EventLog.getInstance().logEvent(new Event("player studied"));
    }

    // MODIFIES: this
    // EFFECTS: increases or decreases game rank depending on win rate,
    // and winRate increases by winRateMod
    // will no longer increase if winRate = 1
    public void game() {
        energy -= 20;
        rankChange = new Random();
        winOrLose = new Random();

        if (winOrLose.nextDouble() > winRate) {
            rank += rankChange.nextInt(30);
        } else {
            rank -= rankChange.nextInt(30);
        }

        if (winRate < 1 && ((winRate * winRateMod) <= 1)) {
            winRate = winRate * winRateMod;
        } else {
            winRate = 1;
        }
        EventLog.getInstance().logEvent(new Event("player gamed"));
    }

    // MODIFIES: this
    // EFFECTS: increases charisma by charismaMod
    // will no longer increase if charisma = 100
    public void socialize() {
        energy -= 20;
        if (charisma < 100 && ((charisma * charismaMod) <= 100)) {
            charisma = charisma * charismaMod;
        } else {
            charisma = 100;
        }
        EventLog.getInstance().logEvent(new Event("player socialized"));
    }

    // MODIFIES: this
    // EFFECTS: increases hygiene by 20
    // will no longer increase if hygiene = 100
    public void shower() {
        energy -= 10;
        if (hygiene < 100 && ((hygiene + 20) <= 100)) {
            hygiene += 20;
        } else {
            hygiene = 100;
        }
        EventLog.getInstance().logEvent(new Event("player showered"));
    }

    // MODIFIES: this
    // EFFECTS: increases health by healthMod
    // will no longer increase if health = 100
    public void exercise() {
        energy -= 20;
        if (health < 100 && ((health * healthMod) <= 100)) {
            health = health * healthMod;
        } else {
            health = 100;
        }
        EventLog.getInstance().logEvent(new Event("player exercised"));
    }

    // MODIFIES: this
    // EFFECTS: resets energy to INITIAL_ENERGY
    public void sleep() {
        energy = INITIAL_ENERGY;
        EventLog.getInstance().logEvent(new Event("player slept"));
    }

    public String getName() {
        return name;
    }

    public int getEnergy() {
        return energy;
    }

    public int getGrade() {
        return grades;
    }

    public int getRank() {
        return rank;
    }

    // MODIFIES: this
    // EFFECTS: changes rankName based on rank and returns rankName
    public String getRankName(int rank) {
        if (rank >= 800) {
            rankName = "Ethereal";
        } else if (rank >= 700) {
            rankName = "Mythic";
        } else if (rank >= 600) {
            rankName = "Celestial";
        } else if (rank >= 500) {
            rankName = "Titan";
        } else if (rank >= 400) {
            rankName = "Obsidian";
        } else if (rank >= 300) {
            rankName = "Crimson";
        } else if (rank >= 200) {
            rankName = "Sapphire";
        } else if (rank >= 100) {
            rankName = "Ember";
        } else {
            rankName = "Stone";
        }
        return rankName;

    }

    public int getKindness() {
        return kindness;
    }

    public int getIntimidation() {
        return intimidation;
    }

    public double getHealth() {
        return health;
    }

    public double getCharisma() {
        return charisma;
    }

    public double getHygiene() {
        return hygiene;
    }

    public double getIntelligence() {
        return intelligence;
    }

    public double getWinRate() {
        return winRate;
    }

    public double getHealthMod() {
        return healthMod;
    }

    public double getCharismaMod() {
        return charismaMod;
    }

    public double getIntelligenceMod() {
        return intelligenceMod;
    }

    public double getWinRateMod() {
        return winRateMod;
    }

    // REQUIRES: energy >= 0 and energy <= 100
    // MODIFIES: this
    // EFFECTs: this.energy set to energy and caps at 100
    public void setEnergy(int energy) {
        this.energy = energy;
    }

    // REQUIRES: grade >= 0 and grade <= 100
    // MODIFIES: this
    // EFFECTs: this.grade set to grade and caps at 100
    public void setGrade(int grade) {
        this.grades = grade;
    }

    // REQUIRES: rank >= 0 and rank <= 800
    // MODIFIES: this
    // EFFECTs: this.rank set to rank and caps at 800
    public void setRank(int rank) {
        this.rank = rank;
    }

    // REQUIRES: kindness >= 0 and kindness <= 100
    // MODIFIES: this
    // EFFECTs: this.kindness set to kindness and caps at 100
    public void setKindness(int kindness) {
        this.kindness = kindness;
    }

    // REQUIRES: intimidation >= 0 and intimidation <= 100
    // MODIFIES: this
    // EFFECTs: this.intimidation set to intimidation and caps at 100
    public void setIntimidation(int intimidation) {
        this.intimidation = intimidation;
    }

    // REQUIRES: health >= 0 and health <= 100
    // MODIFIES: this
    // EFFECTs: this.health set to health and caps at 100
    public void setHealth(double health) {
        this.health = health;
    }

    // REQUIRES: charisma >= 0 and charisma <= 100
    // MODIFIES: this
    // EFFECTs: this.charisma set to charisma and caps at 100
    public void setCharisma(double charisma) {
        this.charisma = charisma;
    }

    // REQUIRES: hygiene >= 0 and hygiene <= 100
    // MODIFIES: this
    // EFFECTs: this.hygiene set to hygiene and caps at 100
    public void setHygiene(double hygiene) {
        this.hygiene = hygiene;
    }

    // REQUIRES: intelligence >= 0 and intelligence <= 100
    // MODIFIES: this
    // EFFECTs: this.intelligence set to intelligence and caps at 100
    public void setIntelligence(double intelligence) {
        this.intelligence = intelligence;
    }

    // REQUIRES: winRate >= 0 and winRate <= 1
    // MODIFIES: this
    // EFFECTs: this.winRate set to winRate and caps at 1
    public void setWinRate(double winRate) {
        this.winRate = winRate;
    }

    // REQUIRES: healthMod >= 1
    // MODIFIES: this
    // EFFECTs: this.healthMod set to healthMod
    public void setHealthMod(double healthMod) {
        this.healthMod = healthMod;
    }

    // REQUIRES: charismaMod >= 1
    // MODIFIES: this
    // EFFECTs: this.charismaMod set to charismaMod
    public void setCharismaMod(double charismaMod) {
        this.charismaMod = charismaMod;
    }

    // REQUIRES: intelligenceMod >= 1
    // MODIFIES: this
    // EFFECTs: this.intelligenceMod set to intelligenceMod
    public void setIntelligenceMod(double intelligenceMod) {
        this.intelligenceMod = intelligenceMod;
    }

    // REQUIRES: winRateMod >= 1
    // MODIFIES: this
    // EFFECTs: this.winRateMod set to winRateMod
    public void setWinRateMod(double winRateMod) {
        this.winRateMod = winRateMod;
    }

}

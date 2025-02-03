package model;

public class Player {

    public static final int INITIAL_ENERGY = 100;

    public static final int INITIAL_GRADE = 70;
    public static final int INITIAL_RANK = 70;
    
    public static final int INITIAL_KINDNESS = 0;
    public static final int INITIAL_INTIMIDATION = 0;

    public static final int INITIAL_HEALTH = 0;
    public static final int INITIAL_CHARISMA = 50;
    public static final int INITIAL_HYGIENE = 50;
    public static final int INITIAL_INTELLIGENCE = 50;
    public static final double INITIAL_WIN_RATE = 0.50;

    public static final double INITIAL_HEALTH_MODIFIER = 1.05;
    public static final double INITIAL_CHARISMA_MODIFIER = 1.05;
    public static final double INITIAL_INTELLIGENCE_MODIFIER = 1.05;
    public static final double INITIAL_WIN_RATE_MODIFIER = 1.05;

    public static final double DECAY_RATE = 0.98;

    private int energy;
    private int grades, rank;
    private String rankName; 
    private int kindness, intimidation;
    private int health, charisma, hygiene, intelligence, winRate; 
    private double healthMod, charismaMod, intelligenceMod, winRateMod; 

    // EFFECTS: contructs a player with initial grades, rank, 
    //          rankName, winRate, skill stats, and skill stat modifiers
    public Player(){
        

    }

    // MODIFIES: this
    // EFFECTS: increases intelligence by INTELLIGENCE_MODIFIER
    public void study(){

    }

    // MODIFIES: this
    // EFFECTS: increases or decreases game rank depending on win rate,
    //          and winRate increases by winRateMod
    //          will no longer increase if winRate = 1
    public void game(){
        
    }

    // MODIFIES: this
    // EFFECTS: increases charisma by charismaMod
    //          will no longer increase if charisma = 100
    public void socialize(){
        
    }

    // MODIFIES: this
    // EFFECTS: increases hygiene by 20 
    //          will no longer increase if hygiene = 100
    public void shower(){
        
    }

    // MODIFIES: this
    // EFFECTS: increases health by healthMod
    //          will no longer increase if health = 100
    public void excercise(){
        
    }

    // MODIFIES: this
    // EFFECTS: resets energy to INITIAL_ENERGY 
    public void sleep(){
        
    }

    public int getEnergy(){
        return -1;
    }

    public int getGrade(){
        return -1;
    }

    public int getRank(){
        return -1;
    }

    public String getRankName(){
        return null;
    }

    public int getKindness(){
        return -1;
    }

    public int getIntimidation(){
        return -1;
    }

    public int getHealth(){
        return -1;
    }

    public int getCharisma(){
        return -1;
    }

    public int getHygiene(){
        return -1;
    }

    public int getIntelligence(){
        return -1;
    }

    public int getWinRate(){
        return -1;
    }

    // REQUIRES: energy >= 0
    // MODIFIES: this
    // EFFECTs: this.energy set to energy
    public void setEnergy(int energy){

    }

    // REQUIRES: grade >= 0
    // MODIFIES: this
    // EFFECTs: this.grade set to grade
    public void setGrade(int grade){

    }

    // REQUIRES: rank >= 0
    // MODIFIES: this
    // EFFECTs: this.rank set to rank
    public void setRank(int rank){

    }

    // REQUIRES: kindness >= 0
    // MODIFIES: this
    // EFFECTs: this.kindness set to kindness
    public void setKindness(int kindness){

    }
    // REQUIRES: intimidation >= 0
    // MODIFIES: this
    // EFFECTs: this.intimidation set to intimidation
    public void setIntimidation(int intimidation){

    }

    // REQUIRES: health >= 0
    // MODIFIES: this
    // EFFECTs: this.health set to health
    public void setHealth(int health){

    }

    // REQUIRES: charisma >= 0
    // MODIFIES: this
    // EFFECTs: this.charisma set to charisma
    public void setCharisma(int charisma){

    }

    // REQUIRES: hygiene >= 0
    // MODIFIES: this
    // EFFECTs: this.hygiene set to hygiene
    public void setHygiene(int hygiene){

    }

    // REQUIRES: intelligence >= 0
    // MODIFIES: this
    // EFFECTs: this.intelligence set to intelligence
    public void setIntelligence(int intelligence){

    }

    // REQUIRES: winRate >= 0
    // MODIFIES: this
    // EFFECTs: this.winRate set to winRate
    public void setWinRate(int winRate){

    }

    // REQUIRES: healthMod >= 0
    // MODIFIES: this
    // EFFECTs: this.healthMod set to healthMod
    public void setHealthMod(int healthMod){

    }

    // REQUIRES: charismaMod >= 0
    // MODIFIES: this
    // EFFECTs: this.charismaMod set to charismaMod
    public void setCharismaMod(int charismaMod){

    }

    // REQUIRES: intelligenceMod >= 0
    // MODIFIES: this
    // EFFECTs: this.intelligenceMod set to intelligenceMod
    public void setIntelligenceMod(int intelligenceMod){

    }

    // REQUIRES: winRateMod >= 0
    // MODIFIES: this
    // EFFECTs: this.winRateMod set to winRateMod
    public void setWinRateMod(int winRateMod){

    }

}

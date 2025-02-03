package model;

public class NPC {

    public static final int INITIAL_FRIENDSHIP = 0;
    private String name;
    private String trait;
    private int friendship;

    // EFFECTS: constructs NPC with name, trait, and INITIAL_FRIENDSHIP
    public NPC(String name, String trait){

    }

    public String getName(){
        return null;
    }

    public String getTrait(){
        return null;
    }

    public int getFriendship(){
        return -1;
    }

    // MODIFIES: this
    // EFFECTS: friendship increases by 30
    //          friendship must stay between -50 and 100
    public void greatChoice(){
        
    }

    // MODIFIES: this
    // EFFECTS: friendship increases by 20
    //          friendship must stay between -50 and 100
    public void goodChoice(){

    }

    // MODIFIES: this
    // EFFECTS: friendship increases by 10
    //          friendship must stay between -50 and 100
    public void fairChoice(){

    }

    // MODIFIES: this
    // EFFECTS: friendship decreases by 10
    //          friendship must stay between -50 and 100
    public void questionableChoice(){
        
    }

    // MODIFIES: this
    // EFFECTS: friendship decreases by 20
    //          friendship must stay between -50 and 100
    public void poorChoice(){
        
    }

    // MODIFIES: this
    // EFFECTS: friendship decreases by 30
    //          friendship must stay between -50 and 100
    public void badChoice(){
        
    }

    // MODIFIES: this
    // EFFECTS: friendship decreases by 70
    //          friendship must stay between -50 and 100
    public void horribleChoice(){
        
    }

    // MODIFIES: this
    // EFFECTS: friendship reset to INITIAL_FRIENDSHIP
    public void resetFriendship(){

    }

    // REQUIRES: friendship >= -50 and friendship <= 100
    // MODIFIES: this
    // EFFECTS: this.friendship set to friendship
    //          friendship must stay between -50 and 100
    public void setFriendship(int friendship){

    }


}

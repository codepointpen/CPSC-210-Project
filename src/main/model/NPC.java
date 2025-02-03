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
    public void greatChoice(){
        
    }

    // MODIFIES: this
    // EFFECTS: friendship increases by 20
    public void goodChoice(){

    }

    // MODIFIES: this
    // EFFECTS: friendship increases by 10
    public void fairChoice(){

    }

    // MODIFIES: this
    // EFFECTS: friendship decreases by 10
    public void questionableChoice(){
        
    }

    // MODIFIES: this
    // EFFECTS: friendship decreases by 20
    public void poorChoice(){
        
    }

    // MODIFIES: this
    // EFFECTS: friendship decreases by 30
    public void badChoice(){
        
    }

    // MODIFIES: this
    // EFFECTS: friendship decreases by 70
    public void horribleChoice(){
        
    }


}

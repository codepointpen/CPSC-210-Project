package model;
import java.util.ArrayList;
import java.util.Random;

import model.NPC;

public class NPCManager {
    private ArrayList<NPC> newNPCS;
    private ArrayList<NPC> metNPCS;

    // EFFECTS: constructs two new ArrayList<NPC> newNPCS and metNPCS
    public NPCManager(){
        
    }

    // MODIFIES: this
    // EFFECTS: redefines newNPCS by checking the metNPCS and allNPCS
    public ArrayList<NPC> getNewNPCS(Player player, ArrayList<NPC> allNPCS) {
        return null;
    }

    // EFFECTS: returns the player's corresponding stat for an NPC's trait
    public double getPlayerStat(Player player, String trait){
        return -1;
    }

    public boolean checkNewNPC(int threshold, Player player, NPC npc){
        return false;
    }

    public void triggerNPCEvent(){
        
    }

}

package model;
import java.util.ArrayList;
import java.util.Random;

import model.NPC;

public class NPCManager {
    private ArrayList<NPC> newNPCS;
    private ArrayList<NPC> metNPCS;

    // EFFECTS: constructs two new ArrayList<NPC> newNPCS and metNPCS
    public NPCManager(){
        newNPCS = new ArrayList<NPC>();
        metNPCS = new ArrayList<NPC>();
    }

    // MODIFIES: this
    // EFFECTS: redefines newNPCS by checking the metNPCS and allNPCS
    public ArrayList<NPC> getNewNPCS(Player player, ArrayList<NPC> allNPCS) {
        newNPCS = new ArrayList<NPC>();
        newNPCS.addAll(allNPCS);
        newNPCS.removeAll(metNPCS);
        return newNPCS;

    }

    // EFFECTS: returns the player's corresponding stat for an NPC's trait
    public double getPlayerStat(Player player, String trait){
        if (trait.equals("intelligence")) {
            return player.getIntelligence();
        }
        else if (trait.equals("charisma")) {
            return player.getCharisma();
        }
        else if (trait.equals("hygiene")) {
            return player.getHygiene();
        }
        else if (trait.equals("health")) {
            return player.getHealth();
        }
        else if (trait.equals("kindness")) {
            return player.getKindness();
        }
        return 0;

    }

    // REQUIRES: threshold must be between 0 and 100 inclusively
    // MODIFIES: this
    // EFFECTS: returns true if NPC is unlocked for the player
    public boolean checkNewNPC(int threshold, Player player, NPC npc){
        if(getPlayerStat(player, npc.getTrait()) >= threshold){
            metNPCS.add(npc);
            return true;
        }
        return false;
    }

    // EFFECTS: triggers NPC event based on randomly chosen NPC 
    public void triggerNPCEvent(){
        Random random = new Random();
        NPC chosenNPC = metNPCS.get(random.nextInt(metNPCS.size()));

    }

}

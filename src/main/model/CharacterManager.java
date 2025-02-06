package model;
import java.util.ArrayList;
import java.util.Random;

import model.Character;

public class CharacterManager {
    private ArrayList<Character> newCharacters;
    private ArrayList<Character> metCharacters;

    // EFFECTS: constructs two new ArrayList<NPC> newNPCS and metNPCS
    public CharacterManager(){
        newCharacters = new ArrayList<Character>();
        metCharacters = new ArrayList<Character>();
    }

    // MODIFIES: this
    // EFFECTS: redefines newNPCS by checking the metNPCS and allNPCS
    public ArrayList<Character> getNewCharacters(Player player, ArrayList<Character> allChar) {
        newCharacters = new ArrayList<Character>();
        newCharacters.addAll(allChar);
        newCharacters.removeAll(metCharacters);
        return newCharacters;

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
    // EFFECTS: checks if NPC is unlocked for the player, then adds to metCharacters
    public void checkNewCharacter(int threshold, Player player, Character npc){
        if(getPlayerStat(player, npc.getTrait()) >= threshold){
            metCharacters.add(npc);
        }
    }

    // EFFECTS: randomly chooses a character
    public Character triggerCharacterEvent(){
        Random random = new Random();
        Character chosenChar = metCharacters.get(random.nextInt(metCharacters.size()));
        return chosenChar;

    }

    // EFFECTS: returns metCharacters
    public ArrayList<Character> getMetCharacters(){
        return metCharacters;
    }
    // EFFECTS: returns newCharacters
    public ArrayList<Character> getNewCharacters(){
        return newCharacters;
    }


}

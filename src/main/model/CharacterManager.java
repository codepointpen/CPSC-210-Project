package model;

import java.util.ArrayList;
import java.util.Random;

// CharacterManager class is responsible for managing the NPCs (non-playable characters)
// in the game, handling their progression, unlocking based on the player's stats, and
// tracking which characters have been met. It also randomly selects characters the player
// has already met.
//
// Attributes:
// - newCharacters: A list of NPCs that the player has not yet met, excluding those already in metCharacters
// - metCharacters: A list of NPCs that the player has encountered based on meeting certain thresholds
//
// Methods:
// - getNewCharacters: Returns the list of NPCs that the player has not met yet, excluding those already met
// - getPlayerStat: Returns the player's stat corresponding to a given NPC trait (e.g., intelligence, charisma)
// - checkNewCharacter: Checks if an NPC is unlocked based on the player's stat and adds it to metCharacters
// - triggerCharacterEvent: Randomly selects a character from the metCharacters list and returns it for an event
// - getMetCharacters: Returns the list of NPCs the player has met
// - addMetCharacters: Adds a new NPC to the metCharacters list after they have been encountered
public class CharacterManager {
    private ArrayList<Character> newCharacters;
    private ArrayList<Character> metCharacters;

    // EFFECTS: constructs two new ArrayList<NPC> newNPCS and metNPCS
    public CharacterManager() {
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

    // EFFECTS: returns newCharacters
    public ArrayList<Character> getNewCharacters() {
        return newCharacters;
    }

    // EFFECTS: returns the player's corresponding stat for an NPC's trait
    public double getPlayerStat(Player player, String trait) {
        if (trait.equals("intelligence")) {
            return player.getIntelligence();
        } else if (trait.equals("charisma")) {
            return player.getCharisma();
        } else if (trait.equals("hygiene")) {
            return player.getHygiene();
        } else if (trait.equals("health")) {
            return player.getHealth();
        } else if (trait.equals("kindness")) {
            return player.getKindness();
        } else if (trait.equals("gaming")) {
            return player.getRank();
        }
        return 0;

    }

    // REQUIRES: threshold must be between 0 and 100 inclusively
    // MODIFIES: this
    // EFFECTS: checks if NPC is unlocked for the player, then adds to metCharacters
    public void checkNewCharacter(int threshold, Player player, Character npc) {
        if (getPlayerStat(player, npc.getTrait()) >= threshold) {
            metCharacters.add(npc);
            EventLog.getInstance().logEvent(new Event("new character added to metCharacters"));
        }
    }

    // EFFECTS: randomly chooses a character
    public Character triggerCharacterEvent() {
        Random random = new Random();
        int randomChar = random.nextInt(metCharacters.size() - 1);
        Character chosenChar = metCharacters.get(randomChar);
        return chosenChar;

    }

    // EFFECTS: returns metCharacters
    public ArrayList<Character> getMetCharacters() {
        return metCharacters;
    }

    // MODIFIES: this
    // EFFECTS: adds to metCharacters
    public void addMetCharacters(Character newChar) {
        metCharacters.add(newChar);
        EventLog.getInstance().logEvent(new Event("new character added to metCharacters"));
    }

}

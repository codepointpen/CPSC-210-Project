package model;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.JsonObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameState implements JsonObject {
    private Player player;
    private ArrayList<Character> characters;
    private CharacterManager characterManager;
    private NoteFolder noteFolder;
    private int day;

    // EFFECTS: constructs game data with provided attributes
    public GameState(Player player, ArrayList<Character> characters, CharacterManager characterManager, NoteFolder noteFolder, int day) {
        //???
    }

    public Player getPlayer() {
        return null;
    }

    public ArrayList<Character> getCharacters() {
        return null;
    }

    public CharacterManager getCharacterManager() {
        return null;
    }

    public NoteFolder getNoteFolder() {
        return null;
    }

    public int getDay() {
        return -1;
    }

    // MODIFIES: this
    // EFFECTS: adds plaer to the game data
    public void addPlayer(Player player) {
    }


    // MODIFIES: this
    // EFFECTS: adds a new character to the game data
    public void addCharacter(Character character) {
    }

    // MODIFIES: this
    // EFFECTS: adds new characterManager to the game data
    public void addCharManager(CharacterManager charManager) {
    }

    // MODIFIES: this
    // EFFECTS: adds noteFolder to the game data
    public void addNoteFolder(NoteFolder noteFolder) {
    }

    // MODIFIES: this
    // EFFECTS: adds new day to the game data
    public void addDay(int day) {
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("player", playerToJson());
        json.put("characters", charactersToJson());
        json.put("characterManager", charManagerToJson());
        json.put("noteFolder", noteFolderToJson());
        json.put("day", day);
        return json;
    }

    // EFFECTS: returns player as a JSON array
    private JSONArray playerToJson() {
        return null;
    }

    // EFFECTS: returns characters as a JSON array
    private JSONArray charactersToJson() {
        return null;
    }

    // EFFECTS: returns CharacterManager as a JSON array
    private JSONArray charManagerToJson() {
        return null;
    }

    // EFFECTS: returns NoteFolder as a JSON array
    private JSONArray noteFolderToJson() {
        return null;
    }

    // EFFECTS: returns day as a JSON array
    private JSONArray day() {
        return null;
    }
}

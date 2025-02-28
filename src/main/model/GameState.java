package model;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.JsonObject;

import java.io.File;
import java.util.ArrayList;

// A game save file, tracking player progress, characters, and other key game elements.
//
// Attributes:
// - player: The player character in the game.
// - characters: A list of all NPCs (non-playable characters) in the game.
// - characterManager: Manages the player's interactions with NPCs, including meeting new characters.
// - noteFolder: A collection of notes saved during gameplay.
// - day: The current in-game day, which progresses as the game advances.
//
// Methods:
// - getPlayer: Returns the player object.
// - getCharacters: Returns the list of NPCs.
// - getCharacterManager: Returns the CharacterManager instance managing NPC interactions.
// - getNoteFolder: Returns the NoteFolder storing notes collected during the game.
// - getDay: Returns the current game day.
// - addPlayer: Sets the player object for the game state.
// - addCharacters: Updates the list of NPCs in the game state.
// - addCharManager: Assigns a CharacterManager to the game state.
// - addNoteFolder: Assigns a NoteFolder to the game state.
// - addDay: Updates the current day in the game state.
// - toJson: Converts the entire game state into a JSON object for saving.
public class GameState implements JsonObject {
    static File bartholomew = new File("data\\charBartholomew.txt");
    static File evie = new File("data\\charEvie.txt");
    static File danielle = new File("data\\charDanielle.txt");
    static File medea = new File("data\\charMedea.txt");
    static File minerva = new File("data\\charMinerva.txt");
    static File owen = new File("data\\charOwen.txt");
    static File tyler = new File("data\\charTyler.txt");

    static Character barth = new Character("Bartholomew", "intelligence", 30, bartholomew);
    static Character ev = new Character("Evie", "health", 30, evie);
    static Character med = new Character("Medea", "hygiene", 30, medea);
    static Character min = new Character("Minerva", "charisma", 90, minerva);
    static Character dan = new Character("Danielle", "charisma", 30, danielle);
    static Character ow = new Character("Owen", "gaming", 50, owen);
    static Character tyl = new Character("Tyler", "kindness", 90, tyler);

    private Player player;
    private ArrayList<Character> characters;
    private CharacterManager characterManager;
    private NoteFolder noteFolder;
    private int day;

    // EFFECTS: constructs game data with provided attributes
    public GameState() {
        player = new Player("placeholder");
        characters = new ArrayList<Character>();
        characters.add(barth);
        characters.add(ev);
        characters.add(med);
        characters.add(min);
        characters.add(dan);
        characters.add(ow);
        characters.add(tyl);
        characterManager = new CharacterManager();
        noteFolder = new NoteFolder();
        day = 0;
    }

    public Player getPlayer() {
        return player;
    }

    public ArrayList<Character> getCharacters() {
        return characters;
    }

    public CharacterManager getCharacterManager() {
        return characterManager;
    }

    public NoteFolder getNoteFolder() {
        return noteFolder;
    }

    public int getDay() {
        return day;
    }

    // MODIFIES: this
    // EFFECTS: adds plaer to the game data
    public void addPlayer(Player player) {
        this.player = player;
    }


    // MODIFIES: this
    // EFFECTS: adds a new character to the game data
    public void addCharacters(ArrayList<Character> characters) {
        this.characters = characters;
    }

    // MODIFIES: this
    // EFFECTS: adds new characterManager to the game data
    public void addCharManager(CharacterManager charManager) {
        this.characterManager = charManager;
    }

    // MODIFIES: this
    // EFFECTS: adds noteFolder to the game data
    public void addNoteFolder(NoteFolder noteFolder) {
        this.noteFolder = noteFolder;
    }

    // MODIFIES: this
    // EFFECTS: adds new day to the game data
    public void addDay(int day) {
        this.day = day;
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

    // EFFECTS: returns player as a JSON object
    private JSONObject playerToJson() {
        JSONObject json = new JSONObject();
        json.put("name", player.getName());
        json.put("energy", player.getEnergy());
        json.put("grade", player.getGrade());
        json.put("rank", player.getRank());
        json.put("kindness", player.getKindness());
        json.put("intimidation", player.getIntimidation());
        json.put("health", player.getHealth());
        json.put("charisma", player.getCharisma());
        json.put("hygiene", player.getHygiene());
        json.put("intelligence", player.getIntelligence());
        json.put("winRate", player.getWinRate());
        json.put("healthMod", player.getHealthMod());
        json.put("charismaMod", player.getCharismaMod());
        json.put("intelligenceMod", player.getIntelligenceMod());
        json.put("winRateMod", player.getWinRateMod());
        return json;
    }

    // EFFECTS: returns characters as a JSON array
    private JSONArray charactersToJson() {
        JSONArray jsonArray = new JSONArray();
        for (int x = 0; x < characters.size(); x++) {
            Character npc = characters.get(x);
            JSONObject json = new JSONObject();
            json.put("name", npc.getName());
            json.put("trait", npc.getTrait());
            json.put("friendship", npc.getFriendship());
            json.put("eventCounter", npc.getEventCount());
            json.put("threshold", npc.getThreshold());
            json.put("eventsFile", npc.getEvents().getPath()); 
            jsonArray.put(json);
        }
        return jsonArray;
    }

    // EFFECTS: returns CharacterManager as a JSON object that comprises of two JSON arrays
    private JSONObject charManagerToJson() {
        JSONArray jsonArray = new JSONArray();
        JSONObject json = new JSONObject();

        JSONArray metChar = new JSONArray(); // add met character names to the array!
        for (int x = 0; x < characterManager.getMetCharacters().size(); x++) {
            Character npc = characterManager.getMetCharacters().get(x);
            metChar.put(npc.getName());
        }

        JSONArray newChar = new JSONArray(); // add met character names to the array!
        for (int x = 0; x < characterManager.getNewCharacters().size(); x++) {
            Character npc = characterManager.getNewCharacters().get(x);
            newChar.put(npc.getName());
        }

        json.put("metCharacters", metChar);
        json.put("newCharacters", newChar);

        jsonArray.put(json);

        return json;
    }

    // EFFECTS: returns NoteFolder as a JSON array
    private JSONObject noteFolderToJson() {
        JSONObject folder = new JSONObject();
        JSONArray collectionsArray = new JSONArray();

        // add note collections into folder
        for (int x = 0; x < noteFolder.getFolder().size(); x++) {
            NoteCollection collection = noteFolder.getFolder().get(x);
            JSONObject collectionJson = new JSONObject();
            collectionJson.put("title", collection.getTitle());

            JSONArray notes = new JSONArray();

            // add notes to note collection
            for (int y = 0; y < collection.getCollection().size(); y++) {
                Note note = collection.getCollection().get(y);
                JSONObject noteJson = new JSONObject();
                noteJson.put("title", note.getTitle());
                noteJson.put("content", note.getContent());
                notes.put(noteJson);
            }
            collectionJson.put("notes", notes);
            collectionsArray.put(collectionJson);
        }

        folder.put("collections", collectionsArray);
        return folder;
    }

}

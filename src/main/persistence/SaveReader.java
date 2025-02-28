package persistence;

import model.Character;
import model.CharacterManager;
import model.NoteCollection;
import model.NoteFolder;
import model.Player;
import model.GameState;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.stream.Stream;

import org.json.*;

// SaveReader class is responsible for reading game data from a JSON file and converting it back into 
// the appropriate game objects. It retrieves saved player progress, characters, and other game-related data.
//
// Attributes:
// - saveFile: The file path of the saved game data.
//
// Methods:
// - readGameState: Reads a saved game state from a JSON file and returns a GameState object.
// - readFile: Reads the contents of the save file as a string.
// - parseGameState: Converts a JSON object into a GameState instance, initializing game data.
// - addPlayer: Extracts and sets player attributes from the JSON data into the GameState.
// - addCharacters: Extracts and sets character attributes from the JSON data into the GameState.
// - addCharacterManager: Updates the CharacterManager with loaded characters from the JSON file.
// - addNoteFolder: Converts JSON data into NoteFolder objects and assigns them to the GameState.
// - addDay: Retrieves the day value from the JSON and sets it in the GameState.
public class SaveReader {
    private String saveFile;

    // EFFECTS: constructs a reader that reads from saveFile
    public SaveReader(String saveFile) {
        this.saveFile = saveFile;
    }

    // EFFECTS: reads a GameState from saveFile and returns it
    // if reading data error occurs, throw IOException
    public GameState readGameState() throws IOException {
        String data = readFile(saveFile);
        JSONObject jsonObject = new JSONObject(data);
        GameState gs = new GameState();
        parseGameState(gs, jsonObject);
        return gs;
    }

    // EFFECTS: reads saveFile and returns it as a string
    public String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        // reads every line as a stream
        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s)); // turns streams into strings and appends them to builder
        }
        
        return contentBuilder.toString(); // turns builder into a single string and returns it

    }

    // EFFECTS: parses GameState from given JSON object and returns it
    private void parseGameState(GameState gs, JSONObject jsonObject) {
        addPlayer(gs, jsonObject);
        addCharacters(gs, jsonObject);
        addCharacterManager(gs, jsonObject);
        addNoteFolder(gs, jsonObject);
        addDay(gs, jsonObject);
    }

    // MODIFIES: gs
    // EFFECTS: parses Character from given JSON object and adds to given GameState
    private void addCharacters(GameState gs, JSONObject jsonObject) {
        Character npc;
        ArrayList<Character> characters = new ArrayList<Character>();
        JSONArray jsonArray = jsonObject.getJSONArray("characters"); 
        for (int x = 0; x < jsonArray.length(); x++) {
            Object obj = jsonArray.get(x);
            JSONObject charJson = (JSONObject) obj;
            // adds character traits from json file to character object
            String name = charJson.getString("name");
            String trait = charJson.getString("trait");
            int threshold = charJson.getInt("threshold");
            File file = new File(charJson.getString("eventsFile"));

            npc = new Character(name, trait, threshold, file);

            int friendship = charJson.getInt("friendship");
            int event = charJson.getInt("eventCounter");

            npc.setFriendship(friendship);
            npc.setEvent(event);
            characters.add(npc);
        }
        gs.addCharacters(characters);
    }

    // MODIFIES: gs
    // EFFECTS: parses CharacterManager from given JSON object and adds to given GameState
    private void addCharacterManager(GameState gs, JSONObject jsonObject) {
        JSONObject cmJson = jsonObject.getJSONObject("characterManager");
        JSONArray metJson = cmJson.getJSONArray("metCharacters"); 
        JSONArray newJson = cmJson.getJSONArray("newCharacters");
        ArrayList<Character> characters = gs.getCharacters();

        CharacterManager charManager = new CharacterManager(); 

        // checks if gs.getCharacters().get(x).getName() match up with JSON file
        for (int x = 0; x < characters.size(); x++) {
            Character npc = characters.get(x);
            // met characters
            for (int y = 0; y < metJson.length(); y++) {
                String metName = metJson.getString(y);
                if (metName.equals(npc.getName())) {
                    charManager.addMetCharacters(npc);
                    break;
                }
            }
            
            // new characters
            for (int z = 0; z < newJson.length(); z++) {
                String newName = newJson.getString(z);
                if (newName.equals(npc.getName())) {
                    charManager.getNewCharacters().add(npc);
                    break;
                }
            }
            
        }

        gs.addCharManager(charManager);
    }

    // MODIFIES: gs
    // EFFECTS: parses NoteFolder from given JSON object and adds to given GameState
    private void addNoteFolder(GameState gs, JSONObject jsonObject) {
        NoteFolder noteFolder = new NoteFolder();
        JSONObject folderJson = jsonObject.getJSONObject("noteFolder");
        JSONArray jsonArray = folderJson.getJSONArray("collections");

        // adds note collections from json to note folder
        for (int x = 0; x < jsonArray.length(); x++) {
            Object obj = jsonArray.get(x);
            JSONObject jsonCollection = (JSONObject) obj;
            String collectionName = jsonCollection.getString("title");
            NoteCollection collection = new NoteCollection(collectionName);

            JSONArray noteJson = jsonCollection.getJSONArray("notes");

            // adds notes to note collection from json
            for (int y = 0; y < noteJson.length(); y++) {
                Object noteObj = noteJson.get(y);
                JSONObject jsonNote = (JSONObject) noteObj;
                String noteName = jsonNote.getString("title");
                String content = jsonNote.getString("content");
                collection.addNote(noteName, content);
            }

            noteFolder.getFolder().add(collection);
        }

        gs.addNoteFolder(noteFolder);
    }

    // MODIFIES: gs
    // EFFECTS: parses Player from given JSON object and adds to given GameState
    private void addPlayer(GameState gs, JSONObject jsonObject) {
        JSONObject json = jsonObject.getJSONObject("player");
        String name = json.getString("name");

        Player player = new Player(name);

        // takes json values and populates a player that matches the json
        player.setEnergy(json.getInt("energy"));
        player.setGrade(json.getInt("grade"));
        player.setRank(json.getInt("rank"));

        player.setKindness(json.getInt("kindness"));
        player.setIntimidation(json.getInt("intimidation"));
        player.setHealth(json.getDouble("health"));
        player.setCharisma(json.getDouble("charisma"));
        player.setHygiene(json.getDouble("hygiene"));
        player.setIntelligence(json.getDouble("intelligence"));
        player.setWinRate(json.getDouble("winRate"));

        player.setHealthMod(json.getDouble("healthMod"));
        player.setCharismaMod(json.getDouble("charismaMod"));
        player.setIntelligenceMod(json.getDouble("intelligenceMod"));
        player.setWinRateMod(json.getDouble("winRateMod"));

        gs.addPlayer(player);
    }

    // MODIFIES: gs
    // EFFECTS: parses day from given JSON object and adds to given GameState
    private void addDay(GameState gs, JSONObject jsonObject) {
        int day = jsonObject.getInt("day");
        gs.addDay(day);
    }

}
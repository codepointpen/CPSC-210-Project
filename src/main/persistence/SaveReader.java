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
        return parseGameState(jsonObject);
    }

    // EFFECTS: reads saveFile and returns it as a string
    public String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }
        
        return contentBuilder.toString();

    }

    // EFFECTS: parses GameState from given JSON object and returns it
    private GameState parseGameState(JSONObject jsonObject) {
        GameState gs = new GameState();
        addCharacters(gs, jsonObject);
        addCharacterManager(gs, jsonObject);
        addNoteFolder(gs, jsonObject);
        addPlayer(gs, jsonObject);
        addDay(gs, jsonObject);
        return gs;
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
        CharacterManager charManager = new CharacterManager();
        JSONArray metJson = jsonObject.getJSONArray("metCharacters"); 
        JSONArray newJson = jsonObject.getJSONArray("newCharacters");
        ArrayList<Character> characters = gs.getCharacters();

        for (int x = 0; x < characters.size(); x++) {
            Character npc = characters.get(x);
            for (int y = 0; y < metJson.length(); y++) {
                String metName = metJson.getString(y);
                if (metName.equals(npc.getName())) {
                    charManager.addMetCharacters(npc);
                    break;
                }
            }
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
        JSONArray jsonArray = jsonObject.getJSONArray("collections");
        for (int x = 0; x < jsonArray.length(); x++) {
            Object obj = jsonArray.get(x);
            JSONObject jsonCollection = (JSONObject) obj;
            String collectionName = jsonCollection.getString("title");
            NoteCollection collection = new NoteCollection(collectionName);

            JSONArray noteJson = jsonCollection.getJSONArray("notes");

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
        String name = jsonObject.getString("name");

        Player player = new Player(name);

        player.setEnergy(jsonObject.getInt("energy"));
        player.setGrade(jsonObject.getInt("grade"));
        player.setRank(jsonObject.getInt("rank"));

        player.setKindness(jsonObject.getInt("kindness"));
        player.setIntimidation(jsonObject.getInt("intimidation"));
        player.setHealth(jsonObject.getDouble("health"));
        player.setCharisma(jsonObject.getDouble("charisma"));
        player.setHygiene(jsonObject.getDouble("hygiene"));
        player.setIntelligence(jsonObject.getDouble("intelligence"));
        player.setWinRate(jsonObject.getDouble("winRate"));

        player.setHealthMod(jsonObject.getDouble("healthMod"));
        player.setCharismaMod(jsonObject.getDouble("charismaMod"));
        player.setIntelligenceMod(jsonObject.getDouble("intelligenceMod"));
        player.setWinRateMod(jsonObject.getDouble("winRateMod"));

        gs.addPlayer(player);
    }

    // MODIFIES: gs
    // EFFECTS: parses day from given JSON object and adds to given GameState
    private void addDay(GameState gs, JSONObject jsonObject) {
        int day = jsonObject.getInt("day");
        gs.addDay(day);
    }

}
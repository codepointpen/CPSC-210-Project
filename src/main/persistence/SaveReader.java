package persistence;

import model.Character;
import model.CharacterManager;
import model.Note;
import model.NoteCollection;
import model.NoteFolder;
import model.Player;
import model.GameState;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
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
        return null;
    }

    // MODIFIES: wr
    // EFFECTS: parses Character from given JSON object and adds to given GameState
    private void addCharacter(GameState wr, JSONObject jsonObject) {
        
    }

    // MODIFIES: wr
    // EFFECTS: parses CharacterManager from given JSON object and adds to given GameState
    private void addCharacterManager(GameState wr, JSONObject jsonObject) {
        
    }

    // MODIFIES: wr
    // EFFECTS: parses Note from given JSON object and adds to given GameState
    private void addNote(GameState wr, JSONObject jsonObject) {
        
    }

    // MODIFIES: wr
    // EFFECTS: parses NoteCollection from given JSON object and adds to given GameState
    private void addNoteCollection(GameState wr, JSONObject jsonObject) {
        
    }

    // MODIFIES: wr
    // EFFECTS: parses NoteFolder from given JSON object and adds to given GameState
    private void addNoteFolder(GameState wr, JSONObject jsonObject) {
        
    }

    // MODIFIES: wr
    // EFFECTS: parses Player from given JSON object and adds to given GameState
    private void addPlayer(GameState wr, JSONObject jsonObject) {
        
    }

    // MODIFIES: wr
    // EFFECTS: parses day from given JSON object and adds to given GameState
    private void addDay(GameState wr, JSONObject jsonObject) {
        
    }

}

package persistence;

import model.Character;
import model.CharacterManager;
import model.Note;
import model.NoteCollection;
import model.NoteFolder;
import model.Player;
import model.WorkRoom;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

public class SaveReader {
    private String saveFile;

    // EFFECTS: constructs a reader that reads from saveFile
    public SaveReader() {

    }

    // EFFECTS: reads a WorkRoom from saveFile and returns it
    // if reading data error occurs, throw IOException
    public WorkRoom readWorkRoom() throws IOException {
        return null;
    }

    // EFFECTS: reads saveFile and returns it as a string
    public String readFile() throws IOException {
        return null;
    }

    // EFFECTS: parses WorkRoom from given JSON object and returns it
    private WorkRoom parseWorkRoom(JSONObject jsonObject) {
        return null;
    }

    // MODIFIES: wr
    // EFFECTS: parses Character from given JSON object and adds to given WorkRoom
    private void addCharacter(WorkRoom wr, JSONObject jsonObject) {
        
    }

    // MODIFIES: wr
    // EFFECTS: parses CharacterManager from given JSON object and adds to given WorkRoom
    private void addCharacterManager(WorkRoom wr, JSONObject jsonObject) {
        
    }

    // MODIFIES: wr
    // EFFECTS: parses Note from given JSON object and adds to given WorkRoom
    private void addNote(WorkRoom wr, JSONObject jsonObject) {
        
    }

    // MODIFIES: wr
    // EFFECTS: parses NoteCollection from given JSON object and adds to given WorkRoom
    private void addNoteCollection(WorkRoom wr, JSONObject jsonObject) {
        
    }

    // MODIFIES: wr
    // EFFECTS: parses NoteFolder from given JSON object and adds to given WorkRoom
    private void addNoteFolder(WorkRoom wr, JSONObject jsonObject) {
        
    }

    // MODIFIES: wr
    // EFFECTS: parses Player from given JSON object and adds to given WorkRoom
    private void addPlayer(WorkRoom wr, JSONObject jsonObject) {
        
    }

}

package persistence;

import model.GameState;
import org.json.JSONObject;

import java.io.*;

// SaveWriter class is responsible for saving the current game state to a JSON file, allowing the 
// player to resume their progress at a later time. It converts game objects into JSON format and writes them to a file.
//
// Attributes:
// - location: The file path where the game data will be saved.
// - writer: A PrintWriter object used to write JSON data to the save file.
//
// Methods:
// - open: Opens the file for writing; throws an exception if the file cannot be opened.
// - write: Writes the JSON representation of the current GameState to the file.
// - close: Closes the file writer to ensure data integrity.
// - saveToFile: Writes a string representation of JSON data to the save file.
public class SaveWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String location; 

    // EFFECTS: constructs writer to write to destination file
    public SaveWriter(String location) {
        this.location = location;
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(location));
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of workroom to file
    public void write(GameState gs) {
        JSONObject json = gs.toJson();
        saveToFile(json.toString(TAB));
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        writer.close();
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {
        writer.print(json);
    }
}

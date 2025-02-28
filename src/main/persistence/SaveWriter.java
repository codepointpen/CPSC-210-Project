package persistence;
import model.GameState;
import org.json.JSONObject;

import java.io.*;

public class SaveWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String location; 

    // EFFECTS: constructs writer to write to destination file
    public SaveWriter(String location) {

    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of workroom to file
    public void write(GameState gs) {
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        writer.close();
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {
    
    }
}

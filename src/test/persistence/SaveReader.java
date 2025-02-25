package persistence;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Character;
import model.CharacterManager;
import model.Note;
import model.NoteCollection;
import model.NoteFolder;
import model.Player;
import model.GameState;

public class SaveReader {

    private SaveReader saveReader;

    @Test
    public void testConstructor() {
        assertEquals(null, saveReader);
    }

    @Test
    public void testWorkRoom() throws IOException {
        saveReader = new SaveReader();
    }
}

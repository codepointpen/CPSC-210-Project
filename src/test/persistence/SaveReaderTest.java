package persistence;

import model.Character;
import model.CharacterManager;
import model.Note;
import model.NoteCollection;
import model.NoteFolder;
import model.Player;
import model.GameState;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SaveReaderTest extends JsonTest {
    private SaveReader saveReader;
    

    @Test
    void testNonExistentFile() {
        saveReader = new SaveReader("data\\doesn'tExist.json");
        try {
            GameState gs = saveReader.readGameState();
            fail("expected IOException");
        } catch (IOException e) {
            // pass
        }
    }

// "player": {
//       "name": "Placeholder",
//       "energy": 0,
//       "grade": 0,
//       "rank": 0,
//       "rankName": "Ember",
//       "kindness": 0,
//       "intimidation": 0,
//       "health": 0,
//       "charisma": 0,
//       "hygiene": 0,
//       "intelligence": 0,
//       "winRate": 0.50,
//       "modifiers": {
//         "healthMod": 1,
//         "charismaMod": 1,
//         "intelligenceMod": 1,
//         "winRateMod": 1
//       }
//     },

    // @Test
    // void testEmptyPlayerStats() {
    //     saveReader = new SaveReader("data\\emptyState.json");
    //     try {
    //         GameState gs = saveReader.readGameState();
    //         assertEquals("Placeholder", );
    //         assertEquals();
    //     } catch (IOException e) {
    //         // pass
    //     }
    // }
}
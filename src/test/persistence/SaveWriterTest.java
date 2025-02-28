package persistence;

import model.GameState;
import model.Note;
import model.NoteCollection;
import model.Character;
import model.CharacterManager;
import model.NoteFolder;
import model.Player;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class SaveWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            GameState gs = new GameState();
            SaveWriter writer = new SaveWriter("data\\doesn'tExist0:illegal@/.json");
            writer.open();
            fail("expected IOException");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyGameState() {
        try {
            GameState gs = new GameState();
            SaveWriter writer = new SaveWriter("data\\emptyState.json");
            writer.open();
            writer.write(gs);
            writer.close();

            SaveReader reader = new SaveReader("data\\emptyState.json");
            gs = reader.readGameState();

            assertNotNull(gs.getPlayer());
            assertNotNull(gs.getCharacters());
            assertNotNull(gs.getCharacterManager());
            assertNotNull(gs.getNoteFolder());
            assertEquals(0, gs.getCharacters().size());
            assertEquals(0, gs.getCharacterManager().getMetCharacters().size());
            assertEquals(0, gs.getCharacterManager().getNewCharacters().size());
            assertEquals(0, gs.getNoteFolder().getFolder().size());
            assertEquals(0, gs.getDay());

        } catch (IOException e) {
            fail("unable to find or read file");
        }
    }

    @Test
    void testPlayerAttributes() {
        SaveReader reader = new SaveReader("data/gamestate.json");
        try {
            GameState gs = reader.readGameState();
            Player player = gs.getPlayer();

            checkPlayerStats(player, "Placeholder", 100, 70, 70, "Ember", 0.60);
            checkPlayerTraits(player, 5, 20.0, 55.0, 60, 75.0, 10);
            checkPlayerModifiers(player, 1.1, 1.05, 1.05, 1.05);

        } catch (IOException e) {
            fail("unable to find or read file");
        }
    }

    @Test
    void testCharacterListSize() {
        SaveReader reader = new SaveReader("data/gamestate.json");
        try {
            GameState gs = reader.readGameState();
            ArrayList<Character> characters = gs.getCharacters();
            assertEquals(3, characters.size());

        } catch (IOException e) {
            fail("unable to find or read file");
        }
    }

    @Test
    void testCharacterDetails() {
        SaveReader reader = new SaveReader("data/gamestate.json");
        try {
            GameState gs = reader.readGameState();
            ArrayList<Character> characters = gs.getCharacters();

            File bar = new File("data/charBartholomew.txt");
            File ev = new File("data/charEvie.txt");
            File min = new File("data/charMinerva.txt");

            checkCharacter(characters.get(0), "Bartholomew", "intelligence", 30, 2, 30, bar);
            checkCharacter(characters.get(1), "Evie", "health", 50, 1, 30, ev);
            checkCharacter(characters.get(2), "Minerva", "charisma", 20, 0, 90, min);

        } catch (IOException e) {
            fail("unable to find or read file");
        }
    }

    @Test
    void testCharacterManagerMetCharacters() {
        SaveReader reader = new SaveReader("data/gamestate.json");
        try {
            GameState gs = reader.readGameState();
            CharacterManager charManager = gs.getCharacterManager();
            ArrayList<Character> characters = gs.getCharacters();

            ArrayList<Character> expectedMet = new ArrayList<>();
            expectedMet.add(characters.get(1)); // Evie
            expectedMet.add(characters.get(0)); // Bartholomew

            checkCharManager(charManager, expectedMet, new ArrayList<>());

        } catch (IOException e) {
            fail("unable to find or read file");
        }
    }

    @Test
    void testCharacterManagerNewCharacters() {
        SaveReader reader = new SaveReader("data/gamestate.json");
        try {
            GameState gs = reader.readGameState();
            CharacterManager charManager = gs.getCharacterManager();
            ArrayList<Character> characters = gs.getCharacters();

            ArrayList<Character> expectedNew = new ArrayList<>();
            expectedNew.add(characters.get(2)); // Minerva

            checkCharManager(charManager, new ArrayList<>(), expectedNew);

        } catch (IOException e) {
            fail("unable to find or read file");
        }
    }

    @Test
    void testNoteFolderSize() {
        SaveReader reader = new SaveReader("data/gamestate.json");
        try {
            GameState gs = reader.readGameState();
            NoteFolder noteFolder = gs.getNoteFolder();
            assertEquals(1, noteFolder.getFolder().size());

        } catch (IOException e) {
            fail("unable to find or read file");
        }
    }

    @Test
    void testNoteCollectionSize() {
        SaveReader reader = new SaveReader("data/gamestate.json");
        try {
            GameState gs = reader.readGameState();
            NoteCollection collection = gs.getNoteFolder().getFolder().get(0);
            assertEquals(2, collection.getCollection().size());

        } catch (IOException e) {
            fail("unable to find or read file");
        }
    }

    @Test
    void testNotesInCollection() {
        SaveReader reader = new SaveReader("data/gamestate.json");
        try {
            GameState gs = reader.readGameState();
            NoteCollection collection = gs.getNoteFolder().getFolder().get(0);
            ArrayList<Note> notes = collection.getCollection();

            checkNote(collection.getCollection().get(0), "Math Formulas", "Quadratic formula: x = (-b ± sqrt(b²-4ac)) / 2a");
            checkNote(collection.getCollection().get(1), "Physics Concepts", "gravity = 9.81 m/s^2");

        } catch (IOException e) {
            fail("unable to find or read file");
        }
    }

    @Test
    void testGameDay() {
        SaveReader reader = new SaveReader("data/gamestate.json");
        try {
            GameState gs = reader.readGameState();
            assertEquals(5, gs.getDay());

        } catch (IOException e) {
            fail("unable to find or read file");
        }
    }
}

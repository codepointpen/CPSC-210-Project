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

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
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

    @Test
    void testEmptyPlayerStats() {
        saveReader = new SaveReader("data\\emptyState.json");
        try {
            GameState gs = saveReader.readGameState();
            Player player = gs.getPlayer();
            checkPlayerStats(player, "Placeholder", 0, 0, 0, "Stone", 0.5);
        } catch (IOException e) {
            fail("unable to read file");
        }
    }

    @Test
    void testEmptyPlayerTraits() {
        saveReader = new SaveReader("data\\emptyState.json");
        try {
            GameState gs = saveReader.readGameState();
            Player player = gs.getPlayer();
            checkPlayerTraits(player, 0, 0, 0, 0, 0, 0);
        } catch (IOException e) {
            fail("unable to read file");
        }
    }

    @Test
    void testEmptyPlayerMod() {
        saveReader = new SaveReader("data\\emptyState.json");
        try {
            GameState gs = saveReader.readGameState();
            Player player = gs.getPlayer();
            checkPlayerModifiers(player, 1.1, 1.05, 1.05, 1.05);
        } catch (IOException e) {
            fail("unable to read file");
        }
    }

    @Test
    void testEmptyRest() {
        saveReader = new SaveReader("data\\emptyState.json");
        try {
            GameState gs = saveReader.readGameState();

            ArrayList<Character> characters = gs.getCharacters();
            File file = new File("data\\charOwen.txt");
            assertEquals(1, characters.size());
            checkCharacter(characters.get(0), "Owen", "gaming", 0, 1, 30, file);

            CharacterManager charManager = gs.getCharacterManager();
            ArrayList<Character> met = new ArrayList<Character>();
            met.add(characters.get(0));
            ArrayList<Character> newChar = new ArrayList<Character>();
            checkCharManager(charManager, met, newChar);
            NoteFolder noteFolder = gs.getNoteFolder();
            assertEquals(0, noteFolder.getFolder().size());

            assertEquals(1, gs.getDay());

        } catch (IOException e) {
            fail("unable to read file");
        }
    }

    @Test
    void testGenPlayerStats() {
        saveReader = new SaveReader("data\\gamestate.json");
        try {
            GameState gs = saveReader.readGameState();
            Player player = gs.getPlayer();
            assertEquals("Placeholder", player.getName());
            assertEquals(100, player.getEnergy());
            assertEquals(70, player.getGrade());
            assertEquals(70, player.getRank());
            assertEquals("Stone", player.getRankName(player.getRank()));
            assertEquals(0.60, player.getWinRate());
        } catch (IOException e) {
            fail("unable to read file");
        }
    }

    @Test
    void testGenPlayerTraits() {
        saveReader = new SaveReader("data\\gamestate.json");
        try {
            GameState gs = saveReader.readGameState();
            Player player = gs.getPlayer();
            assertEquals(10, player.getKindness());
            assertEquals(55.0, player.getCharisma());
            assertEquals(75.0, player.getIntelligence());
            assertEquals(5, player.getIntimidation());
            assertEquals(60, player.getHygiene());
            assertEquals(20.0, player.getHealth());
        } catch (IOException e) {
            fail("unable to read file");
        }
    }

    @Test
    void testGenPlayerMod() {
        saveReader = new SaveReader("data\\gamestate.json");
        try {
            GameState gs = saveReader.readGameState();
            Player player = gs.getPlayer();
            assertEquals(1.05, player.getCharismaMod());
            assertEquals(1.05, player.getIntelligenceMod());
            assertEquals(1.1, player.getHealthMod());
            assertEquals(1.05, player.getWinRateMod());
        } catch (IOException e) {
            fail("unable to read file");
        }
    }

    @Test
    void testGenCharacters() {
        saveReader = new SaveReader("data\\gamestate.json");
        try {
            // NOTE: saveReader.readGameState() = gamestate
            GameState gs = saveReader.readGameState();
            ArrayList<Character> characters = gs.getCharacters(); 
            File ev = new File("data\\charEvie.txt");
            File bar = new File("data\\charBartholomew.txt");
            File min = new File("data\\charMinerva.txt");
            assertEquals(3, characters.size());
            checkCharacter(characters.get(0), "Bartholomew", "intelligence", 30, 2, 30, bar);
            checkCharacter(characters.get(1), "Evie", "health", 50, 1, 30, ev);
            checkCharacter(characters.get(2), "Minerva", "charisma", 20, 0, 90, min);

            CharacterManager charManager = gs.getCharacterManager();
            ArrayList<Character> met = new ArrayList<Character>();
            met.add(characters.get(1));
            met.add(characters.get(0));

            ArrayList<Character> newChar = new ArrayList<Character>();
            newChar.add(characters.get(2));
            checkCharManager(charManager, met, newChar);

        } catch (IOException e) {
            fail("unable to read file");
        }
    }
    
    @Test
    void testGenRest() {
        saveReader = new SaveReader("data\\gamestate.json");
        try {
            GameState gs = saveReader.readGameState();

            NoteFolder noteFolder = gs.getNoteFolder();
            ArrayList<NoteCollection> collections = gs.getNoteFolder().getFolder();
            ArrayList<Note> notes = new ArrayList<Note>();
            Note math = collections.get(0).getCollection().get(0);
            Note physics = collections.get(0).getCollection().get(1);
            notes.add(math);
            notes.add(physics);
            assertEquals(1, noteFolder.getFolder().size());
            assertEquals(2, collections.get(0).getCollection().size());
            checkNoteFolder(noteFolder, collections);
            checkNoteCollection(collections.get(0), notes, "School Notes");
            checkNote(math, "Math Formulas", "Quadratic formula: x = (-b ± sqrt(b²-4ac)) / 2a");
            checkNote(physics, "Physics Concepts", "gravity = 9.81 m/s^2");
            assertEquals(5, gs.getDay());

        } catch (IOException e) {
            fail("unable to read file");
        }
    }

    @Test
    void testAddCharacter() {
        GameState gameState = new GameState();
        Character character = new Character("Owen", "gaming", 30, new File("data\\charOwen.txt"));
        gameState.getCharacters().add(character);
        assertEquals(1, gameState.getCharacters().size());
    }

    @Test
    void testAddCharacterManager() {
        GameState gameState = new GameState();
        CharacterManager manager = gameState.getCharacterManager();
        assertNotNull(manager);
    }

    @Test
    void testAddNoteFolder() {
        GameState gameState = new GameState();
        NoteFolder folder = gameState.getNoteFolder();
        assertNotNull(folder);
    }

}
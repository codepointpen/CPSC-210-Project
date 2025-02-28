package persistence;

import model.GameState;
import model.Character;
import model.CharacterManager;
import model.NoteFolder;
import model.Player;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

// tests for SaveWriter class
class SaveWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() { 
        try {
            GameState gs = new GameState();
            SaveWriter writer = new SaveWriter("./data/my\\0illegal:fileName.json");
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
            SaveWriter writer = new SaveWriter("data\\testWriterEmptyGameState.json");
            writer.open();
            writer.write(gs);
            writer.close();

            SaveReader reader = new SaveReader("data\\testWriterEmptyGameState.json");
            gs = reader.readGameState();

            assertNotNull(gs.getPlayer());
            assertNotNull(gs.getCharacters());
            assertNotNull(gs.getCharacterManager());
            assertNotNull(gs.getNoteFolder());
            assertEquals(7, gs.getCharacters().size());
            assertEquals(0, gs.getCharacterManager().getMetCharacters().size());
            assertEquals(0, gs.getCharacterManager().getNewCharacters().size());
            assertEquals(0, gs.getNoteFolder().getFolder().size());
            assertEquals(0, gs.getDay());

        } catch (IOException e) {
            fail("error regarding file");
        }
    }

    @Test
    void testFairlyEmptyGameState() {
        try {
            // Create and initialize objects
            Player player = createPlayer();
            CharacterManager cm = createCharacterManager();
            ArrayList<Character> characters = createCharacters();
            NoteFolder noteFolder = new NoteFolder();

            GameState gs = setupGameState(player, characters, cm, noteFolder);

            saveGameState(gs);
            gs = readGameState();

            validatePlayer(gs);
            validateCharacters(gs);
            validateCharacterManager(gs);
            validateNoteFolder(gs);
            validateDay(gs);

        } catch (IOException e) {
            fail("error regarding file");
        }
    }

    private Player createPlayer() {
        Player player = new Player("goat");
        player.setEnergy(5);
        player.setGrade(0);
        player.setRank(0);
        player.setKindness(0);
        player.setIntimidation(0);
        player.setHealth(0);
        player.setCharisma(0);
        player.setHygiene(0);
        player.setIntelligence(0);
        player.setWinRate(0.50);
        player.setHealthMod(1.1);
        player.setCharismaMod(1.05);
        player.setIntelligenceMod(1.05);
        player.setWinRateMod(1.05);
        return player;
    }

    private ArrayList<Character> createCharacters() {
        ArrayList<Character> characters = new ArrayList<>();
        characters.add(new Character("Owen", "gaming", 30, new File("data/charOwen.txt")));
        return characters;
    }

    private CharacterManager createCharacterManager() {
        CharacterManager cm = new CharacterManager();
        cm.addMetCharacters(new Character("Owen", "gaming", 30, new File("data/charOwen.txt")));
        return cm;
    }

    private GameState setupGameState(Player player, ArrayList<Character> characters, CharacterManager cm,
            NoteFolder noteFolder) {
        GameState gs = new GameState();
        gs.addPlayer(player);
        gs.addCharacters(characters);
        gs.addCharManager(cm);
        gs.addNoteFolder(noteFolder);
        return gs;
    }

    private void saveGameState(GameState gs) throws IOException {
        SaveWriter writer = new SaveWriter("data\\testWriterFairlyEmptyGameState.json");
        writer.open();
        writer.write(gs);
        writer.close();
    }

    private GameState readGameState() throws IOException {
        SaveReader reader = new SaveReader("data\\testWriterFairlyEmptyGameState.json");
        return reader.readGameState();
    }

    private void validatePlayer(GameState gs) {
        checkPlayerStats(gs.getPlayer(), "goat", 5, 0, 0, "Stone", 0.50);
        checkPlayerTraits(gs.getPlayer(), 0, 0, 0, 0, 0, 0);
        checkPlayerModifiers(gs.getPlayer(), 1.1, 1.05, 1.05, 1.05);
    }

    private void validateCharacters(GameState gs) {
        assertEquals(1, gs.getCharacters().size());
        checkCharacter(gs.getCharacters().get(0), "Owen", "gaming", 0, 0, 30, new File("data/charOwen.txt"));
    }

    private void validateCharacterManager(GameState gs) {
        ArrayList<Character> expectedMet = new ArrayList<>();
        expectedMet.add(gs.getCharacters().get(0));
        checkCharManager(gs.getCharacterManager(), expectedMet, new ArrayList<>());
    }

    private void validateNoteFolder(GameState gs) {
        assertEquals(0, gs.getNoteFolder().getFolder().size());
    }

    private void validateDay(GameState gs) {
        assertEquals(0, gs.getDay());
    }
}

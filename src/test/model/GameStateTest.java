package model;

import static org.junit.Assert.assertSame;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.util.ArrayList;

import org.json.JSONObject;
import org.junit.jupiter.api.Test;

public class GameStateTest {

    @Test
    void testConstructor() {
        GameState gs = new GameState();
        assertEquals("placeholder", gs.getPlayer().getName());
        assertEquals(new ArrayList<Character>(), gs.getCharacters());
        assertTrue(gs.getCharacterManager().getMetCharacters().isEmpty());
        assertTrue(gs.getCharacterManager().getNewCharacters().isEmpty());
        assertTrue(gs.getNoteFolder().getFolder().isEmpty());
        assertEquals(0, gs.getDay());
    }

    @Test
    void testAddPlayer() {
        GameState gs = new GameState();
        Player player = new Player("TestPlayer");
        player.setHealth(10.5);
        player.setEnergy(20);
        player.setCharismaMod(1.2);
        gs.addPlayer(player);
        assertEquals(player, gs.getPlayer());
    }

    @Test
    void testAddCharacter() {
        GameState gameState = new GameState();
        Character character = new Character("Tyler", "kindness", 50, new File("data\\charTyler.txt"));
        ArrayList<Character> characters = new ArrayList<Character>();
        characters.add(character);
        gameState.addCharacters(characters);
        assertTrue(gameState.getCharacters().contains(character));
    }

    @Test
    void testAddCharacterManager() {
        GameState gameState = new GameState();
        CharacterManager cm = new CharacterManager();
        Character tyler = new Character("Tyler", "kindness", 50, new File("data\\charTyler.txt"));
        Character evie = new Character("Evie", "health", 50, new File("data\\charEvie.txt"));
        cm.addMetCharacters(tyler);
        cm.getNewCharacters().add(evie);
        gameState.addCharManager(cm);
        assertEquals(cm, gameState.getCharacterManager());
    }

    @Test
    void testAddNoteFolder() {
        GameState gameState = new GameState();
        NoteFolder folder = new NoteFolder();
        folder.addCollection("math");
        folder.getFolder().get(0).addNote("addition", "1+1=2");
        
        gameState.addNoteFolder(folder);
        assertEquals(folder, gameState.getNoteFolder());
    }

    @Test
    void testAddDay() {
        GameState gameState = new GameState();
        gameState.addDay(5);
        assertEquals(5, gameState.getDay());
        gameState.addDay(12);
        assertEquals(12, gameState.getDay());
    }

    @Test
    void testToJsonStructure() {
        GameState gameState = new GameState();
        JSONObject json = gameState.toJson();
        assertTrue(json.has("player"));
        assertTrue(json.has("characters"));
        assertTrue(json.has("characterManager"));
        assertTrue(json.has("noteFolder"));
        assertTrue(json.has("day"));
    }

}

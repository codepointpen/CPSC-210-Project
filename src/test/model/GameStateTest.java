package model;

import static org.junit.Assert.assertSame;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.util.ArrayList;

import org.json.JSONArray;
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
        GameState gs = new GameState();
        Character character = new Character("Tyler", "kindness", 50, new File("data\\charTyler.txt"));
        ArrayList<Character> characters = new ArrayList<Character>();
        characters.add(character);
        gs.addCharacters(characters);
        assertTrue(gs.getCharacters().contains(character));
    }

    @Test
    void testAddCharacterManager() {
        GameState gs = new GameState();
        CharacterManager charManager = new CharacterManager();
        Character tyler = new Character("Tyler", "kindness", 50, new File("data\\charTyler.txt"));
        Character evie = new Character("Evie", "health", 50, new File("data\\charEvie.txt"));
        charManager.addMetCharacters(tyler);
        charManager.getNewCharacters().add(evie);
        gs.addCharManager(charManager);
        assertEquals(charManager, gs.getCharacterManager());
    }

    @Test
    void testAddNoteFolder() {
        GameState gs = new GameState();
        NoteFolder folder = new NoteFolder();
        folder.addCollection("math");
        folder.getFolder().get(0).addNote("addition", "1+1=2");

        gs.addNoteFolder(folder);
        assertEquals(folder, gs.getNoteFolder());
    }

    @Test
    void testAddDay() {
        GameState gs = new GameState();
        gs.addDay(5);
        assertEquals(5, gs.getDay());
        gs.addDay(12);
        assertEquals(12, gs.getDay());
    }

    @Test
    void testToJsonStructure() {
        GameState gs = new GameState();
        JSONObject json = gs.toJson();
        assertTrue(json.has("player"));
        assertTrue(json.has("characters"));
        assertTrue(json.has("characterManager"));
        assertTrue(json.has("noteFolder"));
        assertTrue(json.has("day"));
    }

    @Test
    void testCharactersToJson() {
        GameState gs = new GameState();
        Character char1 = new Character("Tyler", "kindness", 50, new File("data\\charTyler.txt"));
        Character char2 = new Character("Evie", "health", 50, new File("data\\charEvie.txt"));

        ArrayList<Character> characters = new ArrayList<>();
        characters.add(char1);
        characters.add(char2);
        gs.addCharacters(characters);

        JSONArray jsonArray = gs.toJson().getJSONArray("characters");

        assertEquals(2, jsonArray.length());

        JSONObject jsonChar1 = jsonArray.getJSONObject(0);
        assertEquals("Tyler", jsonChar1.getString("name"));
        assertEquals("kindness", jsonChar1.getString("trait"));
        assertEquals(0, jsonChar1.getInt("friendship"));
        assertEquals(0, jsonChar1.getInt("eventCounter"));
        assertEquals(50, jsonChar1.getInt("threshold"));
        assertEquals("data\\charTyler.txt", jsonChar1.getString("eventsFile"));

        JSONObject jsonChar2 = jsonArray.getJSONObject(1);
        assertEquals("Evie", jsonChar2.getString("name"));
        assertEquals("health", jsonChar2.getString("trait"));
    }

    @Test
    void testCharManagerToJson() {
        GameState gs = new GameState();
        CharacterManager charManager = new CharacterManager();

        Character char1 = new Character("Owen", "gaming", 30, new File("data\\charOwen.txt"));
        Character char2 = new Character("Bartholomew", "intelligence", 30, new File("data\\charBartholomew.txt"));

        charManager.addMetCharacters(char1);
        charManager.getNewCharacters().add(char2);
        gs.addCharManager(charManager);

        JSONObject json = gs.toJson().getJSONObject("characterManager");

        JSONArray metChar = json.getJSONArray("metCharacters");
        assertEquals(1, metChar.length());
        assertEquals("Owen", metChar.getString(0));

        JSONArray newChar = json.getJSONArray("newCharacters");
        assertEquals(1, newChar.length());
        assertEquals("Bartholomew", newChar.getString(0));
    }

    @Test
    void testNoteFolderToJson() {
        GameState gs = new GameState();
        NoteFolder folder = new NoteFolder();
        folder.addCollection("School Notes");
        folder.getFolder().get(0).addNote("Math", "Quadratic formula: x = (-b ± sqrt(b²-4ac)) / 2a");

        gs.addNoteFolder(folder);

        JSONArray json = gs.toJson().getJSONArray("noteFolder"); 
        assertEquals(1, json.length()); // checks number of collections in noteFolder

        JSONObject collectionJson = json.getJSONObject(0); // collection at index 0 of noteFolder
        assertEquals("School Notes", collectionJson.getString("title"));

        JSONArray notes = collectionJson.getJSONArray("notes");
        assertEquals(1, notes.length());

        JSONObject noteJson = notes.getJSONObject(0);
        assertEquals("Math", noteJson.getString("title"));
        assertEquals("Quadratic formula: x = (-b ± sqrt(b²-4ac)) / 2a", noteJson.getString("content"));
    }

}

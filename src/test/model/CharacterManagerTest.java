package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.util.ArrayList;

// tests for CharacterManager class
class CharacterManagerTest {
    private CharacterManager npcManager;
    private Player testPlayer;
    private Character studyNPC;
    private Character sportyNPC;
    private Character meanNPC;
    private ArrayList<Character> allChar;
    private File file;

    @BeforeEach
    void setUp() {
        file = new File("data\\dialogueTest.txt");
        npcManager = new CharacterManager();
        testPlayer = new Player("John");

        studyNPC = new Character("a", "intelligence", 50, file);
        sportyNPC = new Character("b", "health", 50, file);
        meanNPC = new Character("c", "kindness", 50, file);

        allChar = new ArrayList<>();
        allChar.add(studyNPC);
        allChar.add(sportyNPC);
        allChar.add(meanNPC);
    }

    @Test
    void testGetPlayerStat() {
        assertEquals(50, npcManager.getPlayerStat(testPlayer, "intelligence"));
        assertEquals(50, npcManager.getPlayerStat(testPlayer, "charisma"));
        assertEquals(50, npcManager.getPlayerStat(testPlayer, "hygiene"));
        assertEquals(15, npcManager.getPlayerStat(testPlayer, "health"));
        assertEquals(0, npcManager.getPlayerStat(testPlayer, "kindness"));
        assertEquals(0, npcManager.getPlayerStat(testPlayer, "unknown"));
        assertEquals(70, npcManager.getPlayerStat(testPlayer, "gaming"));
    }

    @Test
    void testCheckNewCharacter() {
        npcManager.checkNewCharacter(50, testPlayer, studyNPC);
        assertTrue(npcManager.getMetCharacters().contains(studyNPC));
        npcManager.checkNewCharacter(30, testPlayer, sportyNPC);
        assertFalse(npcManager.getMetCharacters().contains(sportyNPC));
        npcManager.checkNewCharacter(30, testPlayer, meanNPC);
        assertFalse(npcManager.getMetCharacters().contains(meanNPC));
    }

    @Test
    void testGetNewCharacters() {
        npcManager.checkNewCharacter(50, testPlayer, studyNPC);
        npcManager.checkNewCharacter(30, testPlayer, sportyNPC);
        npcManager.checkNewCharacter(70, testPlayer, meanNPC);

        ArrayList<Character> newChar = npcManager.getNewCharacters(testPlayer, allChar);

        assertEquals(2, newChar.size());

        npcManager.checkNewCharacter(50, testPlayer, studyNPC);
        npcManager.checkNewCharacter(30, testPlayer, sportyNPC);
        npcManager.checkNewCharacter(70, testPlayer, meanNPC);

        ArrayList<Character> newerChar = npcManager.getNewCharacters();
        assertEquals(2, newerChar.size());

    }

    @Test
    void testGetMetCharacters() {
        npcManager.addMetCharacters(studyNPC);
        assertEquals(1, npcManager.getMetCharacters().size());
        assertEquals(studyNPC, npcManager.getMetCharacters().get(0));

        npcManager.addMetCharacters(studyNPC);
        assertEquals(2, npcManager.getMetCharacters().size());
        assertEquals(studyNPC, npcManager.getMetCharacters().get(0));
        assertEquals(studyNPC, npcManager.getMetCharacters().get(1));

        npcManager.addMetCharacters(sportyNPC);
        assertEquals(3, npcManager.getMetCharacters().size());
        assertEquals(studyNPC, npcManager.getMetCharacters().get(0));
        assertEquals(studyNPC, npcManager.getMetCharacters().get(1));
        assertEquals(sportyNPC, npcManager.getMetCharacters().get(2));
    }

    @Test
    void testTriggerCharacterEvent() {
        npcManager.addMetCharacters(sportyNPC);
        npcManager.addMetCharacters(studyNPC);
        assertEquals(2, npcManager.getMetCharacters().size());

        Character chosenChar = npcManager.triggerCharacterEvent();
        
        assertTrue(chosenChar.equals(sportyNPC));
        assertFalse(chosenChar.equals(meanNPC));
    }
}

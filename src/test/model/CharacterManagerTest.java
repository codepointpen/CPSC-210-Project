package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.util.ArrayList;

class CharacterManagerTest {
    private CharacterManager npcManager;
    private Player testPlayer;
    private Character studyNPC;
    private Character sportyNPC;
    private Character meanNPC;
    private ArrayList<Character> allNPCS;
    private File file;

    @BeforeEach
    void setUp() {
        file = new File("data\\dialogueTest.txt");
        npcManager = new CharacterManager();
        testPlayer = new Player("John"); 

        studyNPC = new Character("a", "intelligence", 50, file);
        sportyNPC = new Character("b", "health", 50, file);
        meanNPC = new Character("c", "kindness", 50, file);

        allNPCS = new ArrayList<>();
        allNPCS.add(studyNPC);
        allNPCS.add(sportyNPC);
        allNPCS.add(meanNPC);
    }

    @Test
    void testGetPlayerStat() {
        assertEquals(50, npcManager.getPlayerStat(testPlayer, "intelligence"));
        assertEquals(50, npcManager.getPlayerStat(testPlayer, "charisma"));
        assertEquals(50, npcManager.getPlayerStat(testPlayer, "hygiene"));
        assertEquals(0, npcManager.getPlayerStat(testPlayer, "health"));
        assertEquals(0, npcManager.getPlayerStat(testPlayer, "kindness"));
        assertEquals(0, npcManager.getPlayerStat(testPlayer, "unknown")); 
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

        ArrayList<Character> newNPCS = npcManager.getNewCharacters(testPlayer, allNPCS);

        assertEquals(2, newNPCS.size()); 

        npcManager.checkNewCharacter(50, testPlayer, studyNPC); 
        npcManager.checkNewCharacter(30, testPlayer, sportyNPC);
        npcManager.checkNewCharacter(70, testPlayer, meanNPC);

        ArrayList<Character> newerChar = npcManager.getNewCharacters();
        assertEquals(2, newerChar.size());
        
    }


    // @Test Ask TA how to write Random tests
    // void testTriggerNPCEvent() {
       
    // }
}

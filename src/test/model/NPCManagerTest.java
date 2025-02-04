package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

class NPCManagerTest {
    private CharacterManager npcManager;
    private Player testPlayer;
    private Character studyNPC;
    private Character sportyNPC;
    private Character meanNPC;
    private ArrayList<Character> allNPCS;

    @BeforeEach
    void setUp() {
        npcManager = new CharacterManager();
        testPlayer = new Player("John"); 

        studyNPC = new Character("a", "intelligence");
        sportyNPC = new Character("b", "health");
        meanNPC = new Character("c", "kindness");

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
    void testCheckNewNPC() {
        assertTrue(npcManager.checkNewNPC(50, testPlayer, studyNPC)); 
        assertFalse(npcManager.checkNewNPC(30, testPlayer, sportyNPC)); 
        assertFalse(npcManager.checkNewNPC(30, testPlayer, meanNPC)); 
    }

    @Test
    void testGetNewNPCS() {
        npcManager.checkNewNPC(50, testPlayer, studyNPC); 
        npcManager.checkNewNPC(30, testPlayer, sportyNPC);
        npcManager.checkNewNPC(70, testPlayer, meanNPC);

        ArrayList<Character> newNPCS = npcManager.getNewNPCS(testPlayer, allNPCS);

        assertEquals(2, newNPCS.size()); 
    }

    // @Test Ask TA how to write Random tests
    // void testTriggerNPCEvent() {
       
    // }
}

package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

class NPCManagerTest {
    private NPCManager npcManager;
    private Player testPlayer;
    private NPC studyNPC;
    private NPC sportyNPC;
    private NPC meanNPC;
    private ArrayList<NPC> allNPCS;

    @BeforeEach
    void setUp() {
        npcManager = new NPCManager();
        testPlayer = new Player("John"); 

        studyNPC = new NPC("a", "intelligence");
        sportyNPC = new NPC("b", "health");
        meanNPC = new NPC("c", "kindness");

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

        ArrayList<NPC> newNPCS = npcManager.getNewNPCS(testPlayer, allNPCS);

        assertEquals(2, newNPCS.size()); 
    }

    // @Test Ask TA how to write Random tests
    // void testTriggerNPCEvent() {
       
    // }
}

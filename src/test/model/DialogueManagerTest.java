package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DialogueManagerTest {

    private DialogueManager dialogueManager;
    private File testFile;
    private File emptyFile;
    private ArrayList<String> dialogue;
    private Character npc;

    @BeforeEach
    void setUp() {
        dialogueManager = new DialogueManager();
        dialogue = new ArrayList<String>();
        npc = new Character("John", "kindness", 30, testFile);
        testFile = new File("data\\dialogueTest.txt");
        emptyFile = new File("data\\test.txt");
    }

    @Test
    void testGetGeneralDialogue() throws FileNotFoundException {
        dialogue.add(dialogueManager.getDialogue(testFile, 1, 2));
        assertEquals(1, dialogue.size());
        assertEquals("How are you?\r\n" + "Nice weather today.", dialogue.get(0));
        dialogue.add(dialogueManager.getDialogue(testFile, 2, 3));
        assertEquals(2, dialogue.size());
        assertEquals("How are you?\r\n" + "Nice weather today.", dialogue.get(0));
        assertEquals("Nice weather today.\r\n" + "I heard there's an event later.", dialogue.get(1));

        dialogue.add(dialogueManager.getDialogue(testFile, 0, 0));
        assertEquals(3, dialogue.size());
        assertEquals("How are you?\r\n" + "Nice weather today.", dialogue.get(0));
        assertEquals("Nice weather today.\r\n" + "I heard there's an event later.", dialogue.get(1));
        assertEquals("Hello!", dialogue.get(2));

        dialogue.add(dialogueManager.getDialogue(testFile, 4, 4));
        assertEquals(4, dialogue.size());
        assertEquals("How are you?\r\n" + "Nice weather today.", dialogue.get(0));
        assertEquals("Nice weather today.\r\n" + "I heard there's an event later.", dialogue.get(1));
        assertEquals("Hello!", dialogue.get(2));
        assertEquals("See you soon!", dialogue.get(3));

        dialogue.clear();
        dialogue.add(dialogueManager.getDialogue(testFile, 0, 0));
        assertEquals(1, dialogue.size());
        assertEquals("Hello!", dialogue.get(0));
    }

    @Test
    void testGetCharacterDialogue() throws FileNotFoundException {
        dialogue.clear();
        dialogue.add(dialogueManager.getDialogue(npc, testFile));
        assertEquals(1, dialogue.size());
        assertEquals("Nice to meet you. \r\n" + "I'm John.", dialogue.get(0));
        npc.nextEvent();
        assertEquals(1, npc.getEventCount());
        dialogue.add(dialogueManager.getDialogue(npc, testFile));
        assertEquals(2, dialogue.size());
        assertEquals("Nice to meet you. \r\n" + "I'm John.", dialogue.get(0));
        assertEquals("Wow, what a sunny day!\r\n" + "I love this weather.", dialogue.get(1));
        npc.nextEvent();
        npc.nextEvent();
        dialogue.add(dialogueManager.getDialogue(npc, testFile));
        assertEquals(3, dialogue.size());
        assertEquals("Nice to meet you. \r\n" + "I'm John.", dialogue.get(0));
        assertEquals("Wow, what a sunny day!\r\n" + "I love this weather.", dialogue.get(1));
        //assertEquals("You happen to have any snacks?\r\nI'm starving!\r\n
        //There's a new resturant that just opened.\r\nLet's go!", dialogue.get(2));

        dialogue.clear();
        dialogue.add(dialogueManager.getDialogue(npc, emptyFile));
        assertEquals("", dialogue.get(0));

        npc.setEvent(3);
        dialogue.clear();
        dialogue.add(dialogueManager.getDialogue(npc, testFile));
        assertEquals(1, dialogue.size());
        //assertEquals("You happen to have any snacks?\r\nI'm starving!\r\n
        //There's a new resturant that just opened.\r\nLet's go!", dialogue.get(0));

    }

    @Test
    void testGetDialogueByEventNumber() throws FileNotFoundException {

        dialogue.clear();
        dialogue.add(dialogueManager.getDialogue(testFile, 0));
        assertEquals(1, dialogue.size());
        assertEquals("Nice to meet you. \r\nI'm John.", dialogue.get(0));

        dialogue.add(dialogueManager.getDialogue(testFile, 1));
        assertEquals(2, dialogue.size());
        assertEquals("Wow, what a sunny day!\r\nI love this weather.", dialogue.get(1));
    }

    @Test
    void testGetDialogueByEventNumberAndChoice() throws FileNotFoundException {
        dialogue.clear();
        dialogue.add(dialogueManager.getDialogue(testFile, 1, 'A'));
        assertEquals(1, dialogue.size());
        assertEquals("Sure, let's go for a walk.\r\nIt's a lovely day!", dialogue.get(0));

        dialogue.add(dialogueManager.getDialogue(testFile, 1, 'B'));
        assertEquals(2, dialogue.size());
        assertEquals("I'd rather stay inside and read.", dialogue.get(1));

        dialogue.clear();
        dialogue.add(dialogueManager.getDialogue(testFile, 1, 'Z'));
        assertEquals(1, dialogue.size());
        assertEquals("", dialogue.get(0));

        dialogue.clear();
        dialogue.add(dialogueManager.getDialogue(testFile, 99));
        assertEquals(1, dialogue.size());
        assertEquals("", dialogue.get(0));
    }

    @Test
    void testGetCharacterDialogueWithChoice() throws FileNotFoundException {
        dialogue.clear();
        npc.setEvent(1);
        dialogue.add(dialogueManager.getDialogue(npc, testFile, 'A'));
        assertEquals(1, dialogue.size());
        assertEquals("Sure, let's go for a walk.\r\nIt's a lovely day!", dialogue.get(0));

        dialogue.clear();
        npc.setEvent(2);
        dialogue.add(dialogueManager.getDialogue(npc, testFile, 'A'));
        assertEquals(1, dialogue.size());
        assertEquals("Yeah, sure. See you soon.", dialogue.get(0));

        npc.setEvent(2);
        dialogue.clear();
        dialogue.add(dialogueManager.getDialogue(npc, testFile, 'Z'));
        assertEquals(1, dialogue.size());
        assertEquals("", dialogue.get(0));
    }

    @Test
    void testGetDialogueFromEmptyFile() throws FileNotFoundException {
        dialogue.clear();
        dialogue.add(dialogueManager.getDialogue(emptyFile, 0, 1));
        assertEquals("", dialogue.get(0));
    }

    @Test
    void testGetPromptDialogue() throws FileNotFoundException {
        dialogue.clear();
        dialogue.add(dialogueManager.getPromptDialogue(testFile, 1));
        assertEquals(1, dialogue.size());
        assertEquals("1. Let's go on a walk!\r\n2. Wanna watch a movie?", dialogue.get(0));
        
        dialogue.add(dialogueManager.getPromptDialogue(testFile, 2));
        assertEquals(2, dialogue.size());
        assertEquals("1. I'm gonna leave. See ya.", dialogue.get(1));

        dialogue.add(dialogueManager.getPromptDialogue(emptyFile, 1));
        assertEquals(3, dialogue.size());
        assertEquals("", dialogue.get(2));
    }

    @Test
    void testChangeFriendship() {
        assertEquals(0, npc.getFriendship());
        dialogueManager.changeFriendship("", npc);
        assertEquals(0, npc.getFriendship());
        dialogueManager.changeFriendship("does not exist", npc);
        assertEquals(0, npc.getFriendship());
        dialogueManager.changeFriendship("great", npc);
        assertEquals(30, npc.getFriendship());
        npc.setFriendship(0);
        dialogueManager.changeFriendship("good", npc);
        assertEquals(20, npc.getFriendship());
        npc.setFriendship(0);
        dialogueManager.changeFriendship("fair", npc);
        assertEquals(10, npc.getFriendship());
        npc.setFriendship(0);
        dialogueManager.changeFriendship("questionable", npc);
        assertEquals(-10, npc.getFriendship());
        npc.setFriendship(0);
        dialogueManager.changeFriendship("poor", npc);
        assertEquals(-20, npc.getFriendship());
        npc.setFriendship(0);
        dialogueManager.changeFriendship("bad", npc);
        assertEquals(-30, npc.getFriendship());
        npc.setFriendship(0);
        dialogueManager.changeFriendship("horrible", npc);
        assertEquals(-50, npc.getFriendship());
        
    }

    @Test
    void testChangePlayer() throws FileNotFoundException {
        assertEquals("norm", dialogueManager.changePlayer(testFile, 1));
        assertEquals("", dialogueManager.changePlayer(testFile, 4));
        assertEquals("good", dialogueManager.changePlayer(testFile, 2));
        assertEquals("bad", dialogueManager.changePlayer(testFile, 3));
    }

}

package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DialogueManagerTest {

    private DialogueManager dialogueManager;
    private ArrayList<String> dialogue;
    private Character npc;

    @BeforeEach
    void setUp(){
        dialogueManager = new DialogueManager();
        dialogue = new ArrayList<String>();
        npc = new Character("John", "kindness");
        File testFile = new File("dialogueTest.txt");
        DialogueManager.allFiles.clear();
        DialogueManager.allFiles.add(testFile);
    }

    @Test
    void getGeneralDialogue() throws FileNotFoundException{
        dialogue.add(dialogueManager.getDialogue(0, 1, 2));
        assertEquals(1, dialogue.size());
        assertEquals("How are you?\r\n" + //
                        "Nice weather today.", dialogue.get(0));
        dialogue.add(dialogueManager.getDialogue(0, 2, 3));
        assertEquals(2, dialogue.size());
        assertEquals("How are you?\r\n" + //
                        "Nice weather today.", dialogue.get(0));
        assertEquals("Nice weather today.\r\n" + //
                        "I heard there's an event later.", dialogue.get(1));
        
        dialogue.add(dialogueManager.getDialogue(0, 0, 0));
        assertEquals(3, dialogue.size());
        assertEquals("How are you?\r\n" + //
                        "Nice weather today.", dialogue.get(0));
        assertEquals("Nice weather today.\r\n" + //
                        "I heard there's an event later.", dialogue.get(1));
        assertEquals("Hello!", dialogue.get(3));

        dialogue.add(dialogueManager.getDialogue(0, 4, 4));
        assertEquals(4, dialogue.size());
        assertEquals("How are you?\r\n" + //
                        "Nice weather today.", dialogue.get(0));
        assertEquals("Nice weather today.\r\n" + //
                        "I heard there's an event later.", dialogue.get(1));
        assertEquals("Hello!", dialogue.get(3));
        assertEquals("See you soon!", dialogue.get(4));
        
    }

    @Test
    void getCharacterDialogue() throws FileNotFoundException{
        dialogue.add(dialogueManager.getDialogue(npc, 0));
        assertEquals(1, dialogue.size());
        assertEquals("Nice to meet you. \r\n" + //
                        "I'm John.", dialogue.get(0));
        npc.nextEvent();
        dialogue.add(dialogueManager.getDialogue(npc, 0));
        assertEquals(2, dialogue.size());
        assertEquals("Nice to meet you. \r\n" + //
                        "I'm John.", dialogue.get(0));
        assertEquals("Wow, what a sunny day!\r\n" + //
                        "I love this weather.", dialogue.get(1));
        npc.nextEvent();
        npc.nextEvent();
        dialogue.add(dialogueManager.getDialogue(npc, 0));
        assertEquals(3, dialogue.size());
        assertEquals("Nice to meet you. \r\n" + //
                        "I'm John.", dialogue.get(0));
        assertEquals("Wow, what a sunny day!\r\n" + //
                        "I love this weather.", dialogue.get(1));
        assertEquals("You happen to have any snacks?\r\n" + //
                        "I'm starving!\r\n" + //
                        "There's a new resturant that just opened.\r\n" + //
                        "Let's go!", dialogue.get(2));


    }
}

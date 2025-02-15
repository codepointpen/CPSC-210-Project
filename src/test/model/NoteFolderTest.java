package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// tests for NoteFolder class
public class NoteFolderTest {

    private NoteFolder noteFolder;
    private NoteCollection noteCollection1;
    private NoteCollection noteCollection2;

    @BeforeEach
    void setUp() {
        noteCollection1 = new NoteCollection("math");
        noteCollection2 = new NoteCollection("b");

        noteCollection1.addNote("a", "a");
        noteCollection1.addNote("c", "c");
        noteCollection1.addNote("d", "d");

        noteCollection2.addNote("a", "a");
        noteCollection2.addNote("c", "c");
        noteCollection2.addNote("d", "d");

        noteFolder = new NoteFolder();

    }

    @Test
    void testConstructor() {
        assertEquals(0, noteFolder.getFolder().size());
    }

    @Test
    void testAddCollection() {
        noteFolder.addCollection("math");
        noteFolder.getFolder().get(0).addNote("a", "a");
        noteFolder.getFolder().get(0).addNote("b", "b");
        noteFolder.getFolder().get(0).addNote("c", "c");

        noteFolder.addCollection("science");
        noteFolder.getFolder().get(1).addNote("a", "a");
        noteFolder.getFolder().get(1).addNote("b", "b");
        noteFolder.getFolder().get(1).addNote("c", "c");
    }
    
    @Test
    void testFolder() {

        noteFolder.addCollection("math");
        noteFolder.addCollection("science");

        assertEquals("math", noteFolder.getFolder().get(0).getTitle());
        assertEquals("science", noteFolder.getFolder().get(1).getTitle());
        assertEquals(2, noteFolder.getFolder().size());

        noteFolder.swapCollectionOrder(0, 1);
        assertEquals(2, noteFolder.getFolder().size());
        assertEquals("math", noteFolder.getFolder().get(1).getTitle());
        assertEquals("science", noteFolder.getFolder().get(0).getTitle());

        noteFolder.swapCollectionOrder(1, 1);
        assertEquals(2, noteFolder.getFolder().size());
        assertEquals("math", noteFolder.getFolder().get(1).getTitle());
        assertEquals("science", noteFolder.getFolder().get(0).getTitle());

        noteFolder.addCollection("social");
        noteFolder.getFolder().get(2).addNote("a", "a");
        noteFolder.getFolder().get(2).addNote("b", "b");
        noteFolder.getFolder().get(2).addNote("c", "c");
        assertEquals("social", noteFolder.getFolder().get(2).getTitle());

        noteFolder.removeCollection(1);
        assertEquals("social", noteFolder.getFolder().get(1).getTitle());
        assertEquals("science", noteFolder.getFolder().get(0).getTitle());

    }
}

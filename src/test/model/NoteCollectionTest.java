package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class NoteCollectionTest {

    private NoteCollection noteCollection;

    @BeforeEach
    void setUp() {
        noteCollection = new NoteCollection("math");
    }

    @Test
    void testConstructor() {
        assertEquals("math", noteCollection.getTitle());
        assertEquals(0, noteCollection.getCollection().size());
    }

    @Test
    void testTitle() {
        noteCollection.replaceTitle("world hello");
        assertEquals("world hello", noteCollection.getTitle());
        noteCollection.replaceTitle("world hello");
        assertEquals("world hello", noteCollection.getTitle());
        noteCollection.replaceTitle("hooray!");
        assertEquals("hooray!", noteCollection.getTitle());
        noteCollection.replaceTitle("");
        assertEquals("", noteCollection.getTitle());

    }

    @Test
    void testAddNote() {
        noteCollection.addNote("addition", "x+y");
        assertEquals(1, noteCollection.getCollection().size());
        assertEquals("addition", noteCollection.getCollection().get(0).getTitle());
        assertEquals("x+y", noteCollection.getCollection().get(0).getContent());
        noteCollection.addNote("multiplication", "x*y");
        assertEquals(2, noteCollection.getCollection().size());
        assertEquals("multiplication", noteCollection.getCollection().get(1).getTitle());
        assertEquals("x*y", noteCollection.getCollection().get(1).getContent());
        noteCollection.addNote("subtraction", "x-y");
        assertEquals(3, noteCollection.getCollection().size());
        assertEquals("subtraction", noteCollection.getCollection().get(2).getTitle());
        assertEquals("x-y", noteCollection.getCollection().get(2).getContent());
        noteCollection.addNote("division", "x/y");
        assertEquals(4, noteCollection.getCollection().size());
        assertEquals("division", noteCollection.getCollection().get(3).getTitle());
        assertEquals("x/y", noteCollection.getCollection().get(3).getContent());

    }

    @Test
    void testRemoveNote() {
        noteCollection.removeNote(1);
        assertEquals(3, noteCollection.getCollection().size());
        assertEquals("addition", noteCollection.getCollection().get(0).getTitle());
        assertEquals("x+y", noteCollection.getCollection().get(0).getContent());
        assertEquals("subtraction", noteCollection.getCollection().get(1).getTitle());
        assertEquals("x-y", noteCollection.getCollection().get(1).getContent());
        assertEquals("division", noteCollection.getCollection().get(2).getTitle());
        assertEquals("x/y", noteCollection.getCollection().get(2).getContent());
    }

    @Test
    void testSwapTestOrderSame() {

        noteCollection.swapNoteOrder(1, 1);
        assertEquals(3, noteCollection.getCollection().size());
        assertEquals("addition", noteCollection.getCollection().get(2).getTitle());
        assertEquals("x+y", noteCollection.getCollection().get(2).getContent());
        assertEquals("subtraction", noteCollection.getCollection().get(1).getTitle());
        assertEquals("x-y", noteCollection.getCollection().get(1).getContent());
        assertEquals("division", noteCollection.getCollection().get(0).getTitle());
        assertEquals("x/y", noteCollection.getCollection().get(0).getContent());

    }

    @Test
    void testSwapTestOrderElse() {
        noteCollection.swapNoteOrder(0, 2);
        assertEquals(3, noteCollection.getCollection().size());
        assertEquals("addition", noteCollection.getCollection().get(2).getTitle());
        assertEquals("x+y", noteCollection.getCollection().get(2).getContent());
        assertEquals("subtraction", noteCollection.getCollection().get(1).getTitle());
        assertEquals("x-y", noteCollection.getCollection().get(1).getContent());
        assertEquals("division", noteCollection.getCollection().get(0).getTitle());
        assertEquals("x/y", noteCollection.getCollection().get(0).getContent());

        noteCollection.addNote("power rule", "x^2 -> 2x");
        assertEquals(4, noteCollection.getCollection().size());
        assertEquals("power rule", noteCollection.getCollection().get(3).getTitle());
        assertEquals("x^2 -> 2x", noteCollection.getCollection().get(3).getContent());

        noteCollection.swapNoteOrder(1, 2);
        assertEquals(4, noteCollection.getCollection().size());
        assertEquals("addition", noteCollection.getCollection().get(1).getTitle());
        assertEquals("x+y", noteCollection.getCollection().get(1).getContent());
        assertEquals("subtraction", noteCollection.getCollection().get(2).getTitle());
        assertEquals("x-y", noteCollection.getCollection().get(2).getContent());
        assertEquals("division", noteCollection.getCollection().get(0).getTitle());
        assertEquals("x/y", noteCollection.getCollection().get(0).getContent());
        assertEquals("power rule", noteCollection.getCollection().get(3).getTitle());
        assertEquals("x^2 -> 2x", noteCollection.getCollection().get(3).getContent());
    }
}

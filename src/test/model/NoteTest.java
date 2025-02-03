package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class NoteTest {

    private Note note;

    @BeforeEach
    void setUp(){
        note = new Note("hello world", "hi world! it's me!");
    }

    @Test
    void testConstructor(){
        assertEquals("hello world", note.getTitle());
        assertEquals("hi world! it's me!", note.getContent());
    }

    @Test
    void testSettersAndGetters(){
        note.replaceTitle("world hello");
        assertEquals("world hello", note.getTitle());
        note.replaceTitle("world hello");
        assertEquals("world hello", note.getTitle());
        note.replaceTitle("hooray!");
        assertEquals("hooray!", note.getTitle());
        note.replaceTitle("");
        assertEquals("", note.getTitle());

        note.replaceContent("e");
        assertEquals("e", note.getContent());
        note.replaceContent("e");
        assertEquals("e", note.getContent());
        note.replaceContent("a");
        assertEquals("a", note.getContent());
        note.replaceContent("");
        assertEquals("", note.getContent());
    }

    @Test
    void testAddContent(){
        note.addContent("world is cool");
        assertEquals("hi world! it's me! world is cool", note.getContent());
        note.replaceContent("heh");
        note.addContent("heh");
        assertEquals("heh heh", note.getContent());
    }
}

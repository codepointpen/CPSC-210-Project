package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CharacterTest {

    private Character npc1;
    private File events;

    @BeforeEach
    void setUp() {
        events = new File("data\\dialogueTest.txt");
        npc1 = new Character("Medea Musk", "mean", 50, events);

    }

    @Test
    void testConstructor() {
        assertEquals("Medea Musk", npc1.getName());
        assertEquals("mean", npc1.getTrait());
        assertEquals(Character.INITIAL_FRIENDSHIP, npc1.getFriendship());
        assertEquals(Character.INITIAL_EVENT_COUNTER, npc1.getEventCount());
    }

    @Test
    void testChoicesAndGetters() {
        npc1.nextEvent();
        assertEquals(1, npc1.getEventCount());
        npc1.setEvent(1);
        assertEquals(1, npc1.getEventCount());
        npc1.setEvent(5);
        assertEquals(5, npc1.getEventCount());
        npc1.nextEvent();
        assertEquals(6, npc1.getEventCount());
        npc1.setEvent(9);
        assertEquals(9, npc1.getEventCount());
        npc1.setEvent(10);
        assertEquals(10, npc1.getEventCount());
        npc1.nextEvent();
        assertEquals(100, npc1.getEventCount());

    }

    @Test
    void testGreatChoice() {
        npc1.greatChoice();
        assertEquals(Character.INITIAL_FRIENDSHIP + 30, npc1.getFriendship());
        npc1.resetFriendship();
        assertEquals(Character.INITIAL_FRIENDSHIP, npc1.getFriendship());
        npc1.setFriendship(60);
        npc1.greatChoice();
        assertEquals(90, npc1.getFriendship());
        npc1.setFriendship(70);
        npc1.greatChoice();
        assertEquals(100, npc1.getFriendship());
        npc1.setFriendship(85);
        npc1.greatChoice();
        assertEquals(100, npc1.getFriendship());
        npc1.setFriendship(100);
        npc1.greatChoice();
        assertEquals(100, npc1.getFriendship());
        npc1.resetFriendship();
        assertEquals(Character.INITIAL_FRIENDSHIP, npc1.getFriendship());
    }

    @Test
    void testGoodChoice() {
        npc1.goodChoice();
        assertEquals(Character.INITIAL_FRIENDSHIP + 20, npc1.getFriendship());
        npc1.resetFriendship();
        assertEquals(Character.INITIAL_FRIENDSHIP, npc1.getFriendship());
        npc1.setFriendship(70);
        npc1.goodChoice();
        assertEquals(90, npc1.getFriendship());
        npc1.setFriendship(80);
        npc1.goodChoice();
        assertEquals(100, npc1.getFriendship());
        npc1.setFriendship(95);
        npc1.goodChoice();
        assertEquals(100, npc1.getFriendship());
        npc1.setFriendship(100);
        npc1.goodChoice();
        assertEquals(100, npc1.getFriendship());
        npc1.resetFriendship();
        assertEquals(Character.INITIAL_FRIENDSHIP, npc1.getFriendship());
    }

    @Test
    void testFairChoice() {
        npc1.fairChoice();
        assertEquals(Character.INITIAL_FRIENDSHIP + 10, npc1.getFriendship());
        npc1.resetFriendship();
        assertEquals(Character.INITIAL_FRIENDSHIP, npc1.getFriendship());
        npc1.setFriendship(80);
        npc1.fairChoice();
        assertEquals(90, npc1.getFriendship());
        npc1.setFriendship(90);
        npc1.fairChoice();
        assertEquals(100, npc1.getFriendship());
        npc1.setFriendship(95);
        npc1.fairChoice();
        assertEquals(100, npc1.getFriendship());
        npc1.setFriendship(100);
        npc1.fairChoice();
        assertEquals(100, npc1.getFriendship());
        npc1.resetFriendship();
        assertEquals(Character.INITIAL_FRIENDSHIP, npc1.getFriendship());
    }

    @Test
    void testQuestionableChoice() {
        npc1.questionableChoice();
        assertEquals(Character.INITIAL_FRIENDSHIP - 10, npc1.getFriendship());
        npc1.resetFriendship();
        assertEquals(Character.INITIAL_FRIENDSHIP, npc1.getFriendship());
        npc1.setFriendship(-30);
        npc1.questionableChoice();
        assertEquals(-40, npc1.getFriendship());
        npc1.setFriendship(-35);
        npc1.questionableChoice();
        assertEquals(-45, npc1.getFriendship());
        npc1.setFriendship(-40);
        npc1.questionableChoice();
        assertEquals(-50, npc1.getFriendship());
        npc1.setFriendship(-50);
        npc1.questionableChoice();
        assertEquals(-50, npc1.getFriendship());
        npc1.resetFriendship();
        assertEquals(Character.INITIAL_FRIENDSHIP, npc1.getFriendship());
    }

    @Test
    void testPoorChoice() {
        npc1.poorChoice();
        assertEquals(Character.INITIAL_FRIENDSHIP - 20, npc1.getFriendship());
        npc1.resetFriendship();
        assertEquals(Character.INITIAL_FRIENDSHIP, npc1.getFriendship());
        npc1.setFriendship(-20);
        npc1.poorChoice();
        assertEquals(-40, npc1.getFriendship());
        npc1.setFriendship(-25);
        npc1.poorChoice();
        assertEquals(-45, npc1.getFriendship());
        npc1.setFriendship(-30);
        npc1.poorChoice();
        assertEquals(-50, npc1.getFriendship());
        npc1.setFriendship(-50);
        npc1.poorChoice();
        assertEquals(-50, npc1.getFriendship());
        npc1.resetFriendship();
        assertEquals(Character.INITIAL_FRIENDSHIP, npc1.getFriendship());
    }

    @Test
    void testBadChoice() {
        npc1.badChoice();
        assertEquals(Character.INITIAL_FRIENDSHIP - 30, npc1.getFriendship());
        npc1.resetFriendship();
        assertEquals(Character.INITIAL_FRIENDSHIP, npc1.getFriendship());
        npc1.setFriendship(-10);
        npc1.badChoice();
        assertEquals(-40, npc1.getFriendship());
        npc1.setFriendship(-15);
        npc1.badChoice();
        assertEquals(-45, npc1.getFriendship());
        npc1.setFriendship(-20);
        npc1.badChoice();
        assertEquals(-50, npc1.getFriendship());
        npc1.setFriendship(-50);
        npc1.badChoice();
        assertEquals(-50, npc1.getFriendship());
        npc1.resetFriendship();
        assertEquals(Character.INITIAL_FRIENDSHIP, npc1.getFriendship());
    }

    @Test
    void testHorribleChoice() {
        npc1.horribleChoice();
        assertEquals(-50, npc1.getFriendship());
        npc1.resetFriendship();
        assertEquals(Character.INITIAL_FRIENDSHIP, npc1.getFriendship());
        npc1.setFriendship(30);
        npc1.horribleChoice();
        assertEquals(-40, npc1.getFriendship());
        npc1.setFriendship(25);
        npc1.horribleChoice();
        assertEquals(-45, npc1.getFriendship());
        npc1.setFriendship(20);
        npc1.horribleChoice();
        assertEquals(-50, npc1.getFriendship());
        npc1.setFriendship(-50);
        npc1.horribleChoice();
        assertEquals(-50, npc1.getFriendship());
        npc1.resetFriendship();
        assertEquals(Character.INITIAL_FRIENDSHIP, npc1.getFriendship());
    }


    @Test
    void testGetThreshold() {
        assertEquals(50, npc1.getThreshold());
    }

    @Test
    void testGetEvents() {
        assertEquals(events, npc1.getEvents());
    }
    
    
}

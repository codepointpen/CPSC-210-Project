package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.util.ArrayList;

import model.Character;
import model.CharacterManager;
import model.Note;
import model.NoteCollection;
import model.NoteFolder;
import model.Player;

public class JsonTest {

    protected void checkPlayerStats(Player player, String name, int energy, int grade, int rank, String rankName,
            double win) {
        assertEquals(name, player.getName());
        assertEquals(energy, player.getEnergy());
        assertEquals(grade, player.getGrade());
        assertEquals(rank, player.getRank());
        assertEquals(rankName, player.getRankName(player.getRank()));
        assertEquals(win, player.getWinRate());
    }

    protected void checkPlayerTraits(Player player, int intim, double health, double charisma, int hygiene,
            double intel,
            int kind) {
        assertEquals(intim, player.getIntimidation());
        assertEquals(health, player.getHealth());
        assertEquals(charisma, player.getCharisma());
        assertEquals(hygiene, player.getHygiene());
        assertEquals(intel, player.getIntelligence());
        assertEquals(kind, player.getKindness());
    }

    protected void checkPlayerModifiers(Player player, double health, double charisma, double intel,
            double winRateMod) {
        assertEquals(health, player.getHealthMod());
        assertEquals(charisma, player.getCharismaMod());
        assertEquals(intel, player.getIntelligenceMod());
        assertEquals(winRateMod, player.getWinRateMod());
    }

    protected void checkCharacter(Character npc, String name, String trait, int friendship, int event, int threshold,
            File file) {
        assertEquals(name, npc.getName());
        assertEquals(trait, npc.getTrait());
        assertEquals(friendship, npc.getFriendship());
        assertEquals(threshold, npc.getThreshold());
        assertEquals(event, npc.getEventCount());
        assertEquals(file, npc.getEvents());
    }

    protected void checkNoteFolder(NoteFolder noteFolder, ArrayList<NoteCollection> collections) {
        assertEquals(collections, noteFolder.getFolder());
    }

    protected void checkNoteCollection(NoteCollection collection, ArrayList<Note> notes, String title) {
        assertEquals(notes, collection.getCollection());
        assertEquals(title, collection.getTitle());
    }

    protected void checkNote(Note note, String title, String content) {
        assertEquals(title, note.getTitle());
        assertEquals(content, note.getContent());
    }

    protected void checkCharManager(CharacterManager charManager, ArrayList<Character> met,
            ArrayList<Character> newChar) {
        assertEquals(met, charManager.getMetCharacters());
        assertEquals(newChar, charManager.getNewCharacters());
    }
}

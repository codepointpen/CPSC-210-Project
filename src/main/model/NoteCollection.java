package model;

import java.util.ArrayList;

// NoteCollection represents a collection of notes, each with a title and a list of Notes. 
//
// Attributes:
// - title: The title of the note collection.
// - noteCollection: A list of Note objects that are part of the collection.
//
// Methods:
// - getTitle: Returns the title of the note collection.
// - getCollection: Returns the list of notes in the collection.
// - addNote: Adds a new note with a given title and content to the collection.
// - removeNote: Removes a note from the collection at a specified index.
// - replaceTitle: Replaces the title of the collection with a new title.
// - swapNoteOrder: Swaps the positions of two notes in the collection based on their indices.
public class NoteCollection {
    private ArrayList<Note> noteCollection;
    private String title;

    // EFFECTS: constructs an empty NoteCollection with given title
    public NoteCollection(String title) {
        this.title = title;
        noteCollection = new ArrayList<Note>();
    }

    public String getTitle() {
        return title;
    }

    public ArrayList<Note> getCollection() {
        return noteCollection;
    }

    // MODIFIES: this
    // EFFECTS: adds a note to noteCollection with given title and content
    public void addNote(String title, String content) {
        Note note = new Note(title, content);
        noteCollection.add(note);
        EventLog.getInstance().logEvent(new Event("note added to note collection!"));
    }

    // REQUIRES: given index must be within the index of noteCollection
    // noteCollection must not be an empty list
    // MODIFIES: this
    // EFFECTS: removes a note from noteCollection at given index
    public void removeNote(int index) {
        noteCollection.remove(index);
        EventLog.getInstance().logEvent(new Event("note removed from note collection!"));
    }

    // MODIFIES: this
    // EFFECTS: replaces title with newTitle
    public void replaceTitle(String newTitle) {
        title = newTitle;
        EventLog.getInstance().logEvent(new Event("note collection title replaced"));
    }

    // REQUIRES: index1 and index2 must be within the index of noteFolder
    // MODIFIES: this
    // EFFECTS: puts the note at index1 into index2, and vice versa
    public void swapNoteOrder(int index1, int index2) {
        Note temp = noteCollection.get(index1);

        noteCollection.set(index1, noteCollection.get(index2));
        noteCollection.set(index2, temp);
        EventLog.getInstance().logEvent(new Event("note indexes swaped"));

    }

}

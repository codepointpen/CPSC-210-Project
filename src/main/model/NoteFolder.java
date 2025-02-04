package model;
import java.util.ArrayList;

import model.Note;
import model.NoteCollection;

public class NoteFolder {
    private ArrayList<NoteCollection> noteFolder;

    // EFFECTS: constructs an empty NoteFolder
    public NoteFolder(){
        
    }

    public ArrayList<Note> getFolder(){
        return null;
    }

    // MODIFIES: this
    // EFFECTS: adds a noteCollection to noteFolder with given title
    public void addCollection(String title){

    }

    // REQUIRES: given index must be within the index of noteCollection
    // MODIFIES: this
    // EFFECTS: removes a noteCollection from noteFolder at given index
    public void removeCollection(int index){

    }

    // MODIFIES: this
    // EFFECTS: puts the noteCollection at index1 into index2, and vice versa
    public void swapCollectionOrder(int index1, int index2){
        
    }

    
}

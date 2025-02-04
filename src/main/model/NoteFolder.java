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

    // REQUIRES: given index must be within the index of noteFolder
    //           noteFolder must not be an empty list
    // MODIFIES: this
    // EFFECTS: removes a noteCollection from noteFolder at given index
    public void removeCollection(int index){

    }

    // REQUIRES: index1 and index2 must be within the index of noteFolder
    // MODIFIES: this
    // EFFECTS: puts the noteCollection at index1 into index2, and vice versa
    public void swapCollectionOrder(int index1, int index2){
        
    }

    
}

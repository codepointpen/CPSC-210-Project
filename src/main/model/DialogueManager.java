package model;
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

// PLAN: Write all the dialogue out on a text file
//       Create a java scanner and scan the text file 
//       Use certain breakpoints or line numbers to determine when to
//       to scanning the file
//       Return the dialogue

public class DialogueManager {

    public static final int LOWER_LINE_BOUND = 0;
    public static final int UPPER_LINE_BOUND = 10; // arbitary number for now, will update after events are written
    public static final int LOWER_FILE_BOUND = 0;
    public static final int UPPER_FILE_BOUND = 10; // arbitary number for now, will update after all files are made

    // REQUIRES: file >= LOWER_FILE_BOUND and file <= UPPER_FILE_BOUND
    //           start, end >= LOWER_LINE_BOUND and start, end <= UPPER_LINE_BOUND 
    // EFFECTS: returns general dialogue from given file number from lines start to end
    public ArrayList<String> getDialogue(int file, int start, int end){
        return null;
    }

    // REQUIRES: file >= LOWER_FILE_BOUND and file <= UPPER_FILE_BOUND
    //           start, end >= LOWER_LINE_BOUND and start, end <= UPPER_LINE_BOUND 
    // EFFECTS: returns npc event dialogue from given file number from lines start to end 
    public ArrayList<String> getDialogue(Character npc, int file, int start, int end){
        return null;
    }
}

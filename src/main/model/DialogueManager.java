package model;
import java.io.File;
import java.io.FileNotFoundException;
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
    // public static File generalEvent = new File("data\\testDialogue.txt");
    // public static File testFile = new File("data\\dialogueTest.txt");
    public static ArrayList<File> allFiles = new ArrayList<File>();
    // add files
    // static {
    //     allFiles.add(testFile);
    //     allFiles.add(generalEvent);
    // }

    // // EFFECTS: constructs a dialogue manager
    // public DialogueManager() {
        
    // }

    public File infile;
    // REQUIRES: file <= 0 and file >= allGeneralFiles.size()
    //           start, end >= LOWER_LINE_BOUND and start, end <= UPPER_LINE_BOUND 
    // EFFECTS: returns general dialogue from given file number from lines start to end
    public String getDialogue(File file, int start, int end) throws FileNotFoundException{

        String dialogue = "";
        infile = file;
        Scanner input = new Scanner(infile);

        int currentLine = 0;
        while (input.hasNextLine()) {
            String line = input.nextLine();
            if (currentLine >= start && currentLine <= end) {
                if (dialogue.isEmpty()) {
                    dialogue = line;  
                } else {
                    dialogue += "\r\n" + line; 
                }
            }
            currentLine++;
        }

        input.close();
        return dialogue;
    }

    // REQUIRES: file >= LOWER_FILE_BOUND and file <= UPPER_FILE_BOUND
    // EFFECTS: returns npc event dialogue from given file number from [EVENT npc.getEventCount()] to [END npc.getEventCount()]
    public String getDialogue(Character npc, File file) throws FileNotFoundException{

        String dialogue = "";
        infile = file;
        Scanner input = new Scanner(infile);

        boolean record = false;
        while (input.hasNextLine()) {
            String line = input.nextLine();
            if (line.equals("[END " + npc.getEventCount() + "]")) {
                break;
            }
            if (record == true){
                if (dialogue.isEmpty()) {
                    dialogue = line;  
                } 
                else {
                    dialogue += "\r\n" + line; 
                }
            }
            if (line.equals("[EVENT " + npc.getEventCount() + "]")) {
                record = true; 
                continue;
            }
        }

        input.close();
        return dialogue;

    }
}

package model;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class DialogueManager {

    public static ArrayList<File> allFiles = new ArrayList<File>();

    private File infile;
    // REQUIRES: start, end >= 0 and start, end <= number of lines in the given file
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

    // REQUIRES: start, end >= 0 and start, end <= number of lines in the given file
    // EFFECTS: returns general dialogue from given file number from [EVENT num] to [END num]
    public String getDialogue(File file, int num) throws FileNotFoundException{

        String dialogue = "";
        infile = file;
        Scanner input = new Scanner(infile);

        boolean record = false;
        while (input.hasNextLine()) {
            String line = input.nextLine();
            if (line.equals("[END " + num + "]")) {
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
            if (line.equals("[EVENT " + num + "]")) {
                record = true; 
                continue;
            }
        }

        input.close();
        return dialogue;
    }

    // REQUIRES: start, end >= 0 and start, end <= number of lines in the given file
    // EFFECTS: returns choice dialogue from given file number from [EVENT num choice] to [END num choice]
    public String getDialogue(File file, int num, char choice) throws FileNotFoundException{

        String dialogue = "";
        infile = file;
        Scanner input = new Scanner(infile);

        boolean record = false;
        while (input.hasNextLine()) {
            String line = input.nextLine();
            if (line.equals("[END " + num + choice + "]")) {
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
            if (line.equals("[EVENT " + num + choice + "]")) {
                record = true; 
                continue;
            }
        }

        input.close();
        return dialogue;
    }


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

    // EFFECTS: returns npc event dialogue from given file number from [EVENT npc.getEventCount() choice] to [END npc.getEventCount() choice]
    public String getDialogue(Character npc, File file, char choice) throws FileNotFoundException{

        String dialogue = "";
        infile = file;
        Scanner input = new Scanner(infile);

        boolean record = false;
        while (input.hasNextLine()) {
            String line = input.nextLine();
            if (line.equals("[END " + npc.getEventCount() + choice + "]")) {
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
            if (line.equals("[EVENT " + npc.getEventCount() + choice + "]")) {
                record = true; 
                continue;
            }
        }

        input.close();
        return dialogue;

    }
}

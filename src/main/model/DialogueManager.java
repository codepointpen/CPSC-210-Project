package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DialogueManager {

    private File infile;

    // REQUIRES: start, end >= 0 and start, end <= number of lines in the given file
    // EFFECTS: returns general dialogue from given file number from lines start to
    // end
    //          if file not found, throw exception
    public String getDialogue(File file, int start, int end) throws FileNotFoundException {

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
    // EFFECTS: returns general dialogue from given file number from [EVENT num] to
    // [END num]
    //          if file not found, throw exception
    public String getDialogue(File file, int num) throws FileNotFoundException {

        String dialogue = "";
        infile = file;
        Scanner input = new Scanner(infile);

        boolean record = false;
        while (input.hasNextLine()) {
            String line = input.nextLine();
            if (line.equals("[END " + num + "]")) {
                break;
            }
            if (record == true) {
                if (dialogue.isEmpty()) {
                    dialogue = line;
                } else {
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

    // EFFECTS: returns choice dialogue from given file number from [EVENT num
    // choice] to [END num choice]
    //          if file not found, throw exception
    public String getDialogue(File file, int num, char choice) throws FileNotFoundException {

        String dialogue = "";
        infile = file;
        Scanner input = new Scanner(infile);

        boolean record = false;
        while (input.hasNextLine()) {
            String line = input.nextLine();
            if (line.equals("[END " + num + choice + "]")) {
                break;
            }
            if (record == true) {
                if (dialogue.isEmpty()) {
                    dialogue = line;
                } else {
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

    // EFFECTS: returns npc event dialogue from given file number from [EVENT
    // npc.getEventCount()] to [END npc.getEventCount()]
    //          if file not found, throw exception
    public String getDialogue(Character npc, File file) throws FileNotFoundException {

        String dialogue = "";
        infile = file;
        Scanner input = new Scanner(infile);

        boolean record = false;
        while (input.hasNextLine()) {
            String line = input.nextLine();
            if (line.equals("[END " + npc.getEventCount() + "]")) {
                break;
            }
            if (record == true) {
                if (dialogue.isEmpty()) {
                    dialogue = line;
                } else {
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

    // EFFECTS: returns npc event dialogue from given file number from [EVENT
    // npc.getEventCount() choice] to [END npc.getEventCount() choice]
    //          if file not found, throw exception
    public String getDialogue(Character npc, File file, char choice) throws FileNotFoundException {

        String dialogue = "";
        infile = file;
        Scanner input = new Scanner(infile);

        boolean record = false;
        while (input.hasNextLine()) {
            String line = input.nextLine();
            if (line.equals("[END " + npc.getEventCount() + choice + "]")) {
                break;
            }
            if (line.contains(npc.getEventCount() + " change: ")) {
                String change = line.substring(10);
                changeFriendship(change, npc);
            }
            if (record == true) {
                if (dialogue.isEmpty()) {
                    dialogue = line;
                } else {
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

    // EFFECTS: returns choice prompt from given file number from [PROMPT num
    // choice] to [PROMPT-END num choice]
    //          if file not found, throw exception
    public String getPromptDialogue(File file, int num) throws FileNotFoundException {
        
        String dialogue = "";
        infile = file;
        Scanner input = new Scanner(infile);

        boolean record = false;
        while (input.hasNextLine()) {
            String line = input.nextLine();
            if (line.equals("[PROMPT-END " + num + "]")) {
                break;
            }
            if (record == true) {
                if (dialogue.isEmpty()) {
                    dialogue = line;
                } else {
                    dialogue += "\r\n" + line;
                }
            }
            if (line.equals("[PROMPT " + num + "]")) {
                record = true;
                continue;
            }
        }

        input.close();
        return dialogue;
    }

    // EFFECTS: increases or decreases the NPC's friendship depending on the user's choice 
    public void changeFriendship(String friendship, Character npc) {
        switch (friendship) {
            case "great":
                npc.greatChoice();
                break;
            case "good":
                npc.goodChoice();
                break;
            case "fair":
                npc.fairChoice();
                break;
            case "questionable":
                npc.questionableChoice();
                break;
            case "poor":
                npc.poorChoice();
                break;
            case "bad":
                npc.badChoice();
                break;
            case "horrible":
                npc.horribleChoice();
                break;
        }
    }

    // EFFECTS: return player change after a non-npc event
    //          if file not found, throw exception
    public String changePlayer(File file, int num) throws FileNotFoundException {
        String change = "";
        infile = file;
        Scanner input = new Scanner(infile);

        while (input.hasNextLine()) {
            String line = input.nextLine();
            if (line.contains(num + " change: ")) {
                change = line.substring(10);
                break;
            }
        }
        input.close();
        return change;
    }
}

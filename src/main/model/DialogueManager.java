package model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

// DialogueManager retrieves dialogue for various NPC events, choices, and prompts via file streaming.
// It supports fetching general dialogue, choice-based dialogue, and NPC-specific
// event dialogue from a given file. The class is designed to parse dialogue files with structured
// tags, such as [EVENT num], [END num], and [PROMPT num], and can return appropriate dialogue 
// based on the player’s choices or NPC events. It also modifies NPC friendship levels based on 
// dialogue choices and allows for changes to the player’s stats from non-NPC events.
//
// Attributes:
// - infile: The file from which the dialogue is read.
//
// Methods:
// - getDialogue (overloaded): Retrieves general, event-specific, npc-specific, or choice-specific dialogue
//   from a file, with various options for selecting specific ranges of lines or event numbers.
// - getPromptDialogue: Retrieves dialogue prompts for a given event number.
// - changeFriendship: Modifies the NPC’s friendship based on a specific choice (e.g., "great", "poor").
// - changePlayer: Retrieves changes to the player's stats from a non-NPC event based on a file input.
public class DialogueManager {

    private File infile;

    // REQUIRES: start, end >= 0 and start, end <= number of lines in the given file
    // EFFECTS: returns general dialogue from given file number from lines start to
    // end
    // if file not found, throw exception
    public String getDialogue(File file, int start, int end) throws IOException {

        String dialogue = "";
        infile = file;

        BufferedReader input = new BufferedReader(new FileReader(infile));

        int currentLine = 0;
        String line = "";
        while ((line = input.readLine()) != null) {
            // String line = input.readLine();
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
    // if file not found, throw exception
    public String getDialogue(File file, int num) throws IOException {

        String dialogue = "";
        infile = file;
        BufferedReader input = new BufferedReader(new FileReader(infile));

        boolean record = false;
        String line = "";
        while ((line = input.readLine()) != null) {
            // String line = input.readLine();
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
    // if file not found, throw exception
    public String getDialogue(File file, int num, char choice) throws IOException {

        String dialogue = "";
        infile = file;
        BufferedReader input = new BufferedReader(new FileReader(infile));

        boolean record = false;
        String line = "";
        while ((line = input.readLine()) != null) {
            // String line = input.readLine();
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
    // if file not found, throw exception
    public String getDialogue(Character npc, File file) throws IOException {

        String dialogue = "";
        infile = file;
        BufferedReader input = new BufferedReader(new FileReader(infile));

        boolean record = false;
        String line = "";
        while ((line = input.readLine()) != null) {
            // String line = input.readLine();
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
    // if file not found, throw exception
    public String getDialogue(Character npc, File file, char choice) throws IOException {
        String dialogue = "";
        BufferedReader input = new BufferedReader(new FileReader(file));
        boolean record = false;
        String line = "";
        while ((line = input.readLine()) != null) {
            if (line.equals("[END " + npc.getEventCount() + choice + "]")) {
                break;
            }
            if (line.contains(npc.getEventCount() + " change: ")) {
                changeFriendship(line.substring(10), npc); // get the string AFTER npc.getEventCount() + " change: "
            }
            if (record == true) {
                // had to change if statement structure to keep the method within 25 lines long
                String addedDialogue = (dialogue.isEmpty() ? line : "\r\n" + line); 
                dialogue += addedDialogue; 
            }
            if (line.equals("[EVENT " + npc.getEventCount() + choice + "]")) {
                record = true;
            }
        }
        input.close();
        return dialogue;

    }

    // EFFECTS: returns choice prompt from given file number from [PROMPT num
    // choice] to [PROMPT-END num choice]
    // if file not found, throw exception
    public String getPromptDialogue(File file, int num) throws IOException {
        String dialogue = "";
        infile = file;
        BufferedReader input = new BufferedReader(new FileReader(infile));

        boolean record = false;
        String line = "";
        while ((line = input.readLine()) != null) {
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

    // EFFECTS: increases or decreases the NPC's friendship depending on the user's
    // choice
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
    // if file not found, throw exception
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

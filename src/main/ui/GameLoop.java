package ui;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import model.Character;
import model.CharacterManager;
import model.DialogueManager;
import model.Note;
import model.NoteCollection;
import model.NoteFolder;
import model.Player;

public class GameLoop {
    Scanner input = new Scanner(System.in);
    Random random = new Random();
    File menu = new File("data\\consoleVisual.txt");

    File exercise = new File("data\\exerciseEvents.txt");
    File gaming = new File("data\\gamingEvents");
    File school = new File("data\\schoolEvents.txt");
    File shower = new File("data\\showerDialogue.txt");
    File socialize = new File("data\\socializeEvents.txt");
    File study = new File("data\\studyEvents.txt");

    DialogueManager text = new DialogueManager();
    CharacterManager charManager = new CharacterManager();
    Random ranEvent = new Random();

    // EFFECTS: the main code loop for one day
    public void dayLoop(Player player, CharacterManager charManager, NoteFolder noteFolder)
            throws FileNotFoundException {

        Character random = charManager.triggerCharacterEvent();
        runCharacterEvent(random);
        System.out.println(text.getDialogue(menu, 1, 14));
        int choice = input.nextInt();
        if (choice == 7 || choice == 0) {
            if (choice == 7) {
                System.out.println("You go to sleep.");
                player.sleep();
            }
            if (choice == 8) {
                System.out.println(
                        "What would you like to do?\r\n1. add note\r\n2. remove note\r\n3. add collection\r\n4. remove collection\r\n5. swap collection\r\n6. edit note\r\n7. edit collection");
                int noteDecision = input.nextInt();
                notes(noteDecision, noteFolder);
            }
            if (choice == 9) {
                System.out.println("What would you like to do?\r\n1. view collections 2. view notes ");
                int noteDecision = input.nextInt();
                displayNote(noteDecision, noteFolder);
            } else {
                System.exit(0);
            }
        } else {
            action(choice, player);
        }

    }

    // EFFECTS: displays all notes in a collection OR all collection titles depending on user choice
    public void displayNote(int choice, NoteFolder noteFolder) {
        if(choice == 1) {
            int collectionIndex = -1; 
            System.out.println("which note collection would you like to view? ");
            do {
                collectionIndex = input.nextInt();
            } while (collectionIndex < noteFolder.getFolder().size() || collectionIndex >= 0);
            for(int x = 0; x < noteFolder.getFolder().get(collectionIndex).getCollection().size(); x++) {
                Note note = noteFolder.getFolder().get(collectionIndex).getCollection().get(x);
                System.out.println("note " + x + " title: " + note.getTitle());
                System.out.println("note " + x + " collection: " + note.getContent());
                System.out.println();
            }
        }
        if(choice == 2) {
            for(int x = 0; x < noteFolder.getFolder().size(); x++) {
                NoteCollection collection = noteFolder.getFolder().get(x);
                System.out.println("collection " + x + ": " + collection.getTitle());
            }
        } else {
            System.out.println("not a valid choice");
        }

    }

    

    // EFFECTS: user choice directs user to either note() method or collection()
    // depending on whether user is dealing with a note or a collection
    public void notes(int choice, NoteFolder noteFolder) {
        if (choice == 1 || choice == 2 || choice == 6) {
            note(choice, noteFolder);
        }
        if (choice == 3 || choice == 4 || choice == 5 || choice == 7) {
            collection(choice, noteFolder);
        } else {
            System.out.println("not a valid choice");
        }
    }

    // EFFECTS: adds, removes, or edits a note depending on user choice
    public void note(int choice, NoteFolder noteFolder) {
        int index = -1;
        System.out.println("enter the collection index that you wish to alter: ");
        do {
            index = input.nextInt();
        } while (index < noteFolder.getFolder().size() || index >= 0);
        if (choice == 1) {
            System.out.println("enter the title of the new note: ");
            String title = input.next();
            System.out.println("enter the content of the new note: ");
            String content = input.next();
            noteFolder.getFolder().get(index).addNote(title, content);
        }
        int noteIndex = -1;
        System.out.println("enter the note index: ");
        do {
            noteIndex = input.nextInt();
        } while (noteIndex < noteFolder.getFolder().get(index).getCollection().size() || noteIndex >= 0);
        if (choice == 2) {
            noteFolder.getFolder().get(index).removeNote(noteIndex);
        } else {
            System.out.println("enter the content of the new note: ");
            String content = input.next();
            noteFolder.getFolder().get(index).getCollection().get(noteIndex).replaceContent(content);
        }
    }

    // EFFECTS: adds, removes, swaps, or edits a note collection depending on user
    // choice
    public void collection(int choice, NoteFolder noteFolder) {
        int index = -1;
        if (choice == 3) {
            System.out.println("enter the title of the new note collection: ");
            String title = input.next();
            noteFolder.addCollection(title);
        }
        System.out.println("enter the collection index that you wish to alter: ");
        do {
            index = input.nextInt();
        } while (index < noteFolder.getFolder().size() || index >= 0);
        if (choice == 4) {
            noteFolder.removeCollection(index);
        }
        int secondIndex;
        if (choice == 5) {
            System.out.println("enter the second collection index that you wish to swap with the first: ");
            do {
                secondIndex = input.nextInt();
            } while (secondIndex < noteFolder.getFolder().size() || secondIndex >= 0);
            noteFolder.swapCollectionOrder(index, secondIndex);
        } else {
            System.out.println("enter the new title of the collection: ");
            String title = input.next();
            noteFolder.getFolder().get(index).replaceTitle(title);
        }
    }

    // EFFECTS: action
    // if file not found, throw exception
    public void action(int choice, Player player) throws FileNotFoundException {
        switch (choice) {
            case 1:
                player.setGrade(player.getGrade() + 1 + runEvent(school, randomEvent(), player));
                break;
            case 2:
                player.study();
                player.setIntelligence(player.getIntelligence() + runEvent(study, randomEvent(), player));
                break;
            case 3:
                player.socialize();
                player.setCharisma(player.getCharisma() + runEvent(socialize, randomEvent(), player));
                break;
            case 4:
                player.game();
                player.setRank(player.getRank() + runEvent(gaming, randomEvent(), player));
                break;
            case 5:
                player.exercise();
                player.setHealth(player.getHealth() + runEvent(exercise, randomEvent(), player));
                break;
            case 6:
                player.shower();
                player.setHygiene(player.getHygiene() + runEvent(shower, randomEvent(), player));
                break;
        }
    }

    // EFFECTS: chooses a random event
    public int randomEvent() {
        return ranEvent.nextInt(10);
    }

    // EFFECTS: runs the event
    // if file not found, throw exception
    public int runEvent(File file, int event, Player player) throws FileNotFoundException {
        String eventDialogue = text.getDialogue(file, event);
        System.out.println(eventDialogue);
        int mod = 0;

        String change = text.changePlayer(file, event);
        switch (change) {
            case "norm":
                mod = 1;
                break;
            case "good":
                mod = 5;
                break;
            case "bad":
                mod = -5;
                break;
        }

        return mod;

    }

    // EFFECTS: runs the character event
    // if file not found, throw exception
    public void runCharacterEvent(Character character) throws FileNotFoundException {
        String eventDialogue = text.getDialogue(character, character.getEvents());
        System.out.println(eventDialogue);

        String promptDialogue = text.getPromptDialogue(character.getEvents(), character.getEventCount());
        System.out.println(promptDialogue);

        char userChoice = input.next().charAt(0);
        String choiceDialogue = text.getDialogue(character.getEvents(), character.getEventCount(), userChoice);
        System.out.println(choiceDialogue);
    }

}

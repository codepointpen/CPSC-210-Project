package ui;

import java.io.File;
import java.io.IOException;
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

// GameLoop is the main class that runs the daily cycle in the game. It handles user input,
// player actions, and manages interactions with characters and events. 
// It includes methods for choosing and executing actions like studying, gaming, socializing, etc. 
// The class also manages the player's notes and collections, allowing them to view, edit, 
// or create new notes and collections. 
//
// Each action taken by the player triggers a series of events, which can modify player stats 
// based on random outcomes. The loop continues until the player chooses to sleep or exit the game.
public class GameLoop {
    Scanner input = new Scanner(System.in);
    Random random = new Random();
    File menu = new File("data\\consoleVisual.txt");

    File exercise = new File("data\\exerciseEvents.txt");
    File gaming = new File("data\\gamingEvents.txt");
    File school = new File("data\\schoolEvents.txt");
    File shower = new File("data\\showerDialogue.txt");
    File socialize = new File("data\\socializeEvents.txt");
    File study = new File("data\\studyEvents.txt");

    DialogueManager text = new DialogueManager();
    CharacterManager charManager = new CharacterManager();
    Random ranEvent = new Random();

    // EFFECTS: the main code loop for one day
    public int dayLoop(Player player, CharacterManager charManager, NoteFolder noteFolder, int day)
            throws IOException {
        System.out.println(text.getDialogue(menu, 1, 14));
        try {
            int choice = input.nextInt();
            if (choice == 7 || choice == 0 || choice == 8 || choice == 9) {
                if (choice == 7) {
                    System.out.println("You go to sleep.");
                    player.sleep();
                    return day++;
                } else if (choice == 8) {
                    System.out.println(text.getDialogue(menu, 16, 26));
                    notes(input.nextInt(), noteFolder); // user choice is next input
                } else if (choice == 9) {
                    System.out.println("What would you like to do?\r\n1. view collections\r\n2. view notes ");
                    displayNote(input.nextInt(), noteFolder); // user choice is next input
                } else {
                    System.exit(0);
                }
            } else {
                action(choice, player);
            }
        } catch (Exception e) {
            System.out.println("not a valid input. please try again.");
            dayLoop(player, charManager, noteFolder, day);
        }
        return day;
    }

    // EFFECTS: player sleeps and replenishes energy to full
    public void triggerSleep() {

    }

    // EFFECTS: displays note menu options and triggers note options
    public void handleNotes() {

    }

    // EFFECTS: displays viewing note/collection menu options and triggers displaying them
    public void handleViewingNotes() {

    }

    // EFFECTS: displays player stats 
    public void displayPlayerStats() {

    }

    // EFFECTS: displays all met characters friendship levels
    public void displayPlayerFriendship() {

    }

    // EFFECTS: displays all notes in a collection OR all collection titles
    // depending on user choice
    public void displayNote(int choice, NoteFolder noteFolder) {
        if (choice == 2) {
            int collectionIndex = -1;
            System.out.println("which note collection would you like to view? ");
            do {
                collectionIndex = input.nextInt();
            } while (!(collectionIndex < noteFolder.getFolder().size() || collectionIndex >= 0));
            for (int x = 0; x < noteFolder.getFolder().get(collectionIndex).getCollection().size(); x++) {
                Note note = noteFolder.getFolder().get(collectionIndex).getCollection().get(x);
                System.out.println("note " + x + " title: " + note.getTitle());
                System.out.println("note " + x + " collection: " + note.getContent());
                System.out.println();
            }
        } else if (choice == 1) {
            for (int x = 0; x < noteFolder.getFolder().size(); x++) {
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
        } while (!(index < noteFolder.getFolder().size() || index >= 0));
        if (choice == 1) {
            System.out.println("enter the title of the new note: ");
            String title = input.next();
            System.out.println("enter the content of the new note: ");
            noteFolder.getFolder().get(index).addNote(title, input.next()); // content is the next user input!
        } else {
            int noteIndex = -1;
            System.out.println("enter the note index: ");
            do {
                noteIndex = input.nextInt();
            } while (!(noteIndex < noteFolder.getFolder().get(index).getCollection().size() || noteIndex >= 0));
            if (choice == 2) {
                noteFolder.getFolder().get(index).removeNote(noteIndex);
            } else {
                System.out.println("enter the content of the new note: ");
                noteFolder.getFolder().get(index).getCollection().get(noteIndex).replaceContent(input.next());
                // content is next user input!
            }
        }
    }

    // EFFECTS: adds, removes, swaps, or edits a note collection depending on user
    // choice
    public void collection(int choice, NoteFolder noteFolder) {
        int index = -1;
        int secondIndex;
        if (choice == 3) {
            System.out.println("enter the title of the new note collection: ");
            noteFolder.addCollection(input.next()); // title is the next user's input
        } else {
            System.out.println("enter the collection index that you wish to alter: ");
            do {
                index = input.nextInt();
            } while (!(index < noteFolder.getFolder().size() || index >= 0));
            if (choice == 4) {
                noteFolder.removeCollection(index);
            } else if (choice == 5) {
                System.out.println("enter the second collection index that you wish to swap with the first: ");
                do {
                    secondIndex = input.nextInt();
                } while (!(secondIndex < noteFolder.getFolder().size() || secondIndex >= 0));
                noteFolder.swapCollectionOrder(index, secondIndex);
            } else {
                System.out.println("enter the new title of the collection: ");
                noteFolder.getFolder().get(index).replaceTitle(input.next()); // title is the next user's input
            }
        }

    }

    // EFFECTS: action
    // if file not found, throw exception
    public void action(int choice, Player player) throws IOException {
        if (choice == 1) {
            player.setGrade(player.getGrade() + 1 + runEvent(school, randomEvent(), player));
        } else if (choice == 2) {
            player.study();
            player.setIntelligence(player.getIntelligence() + runEvent(study, randomEvent(), player));
        } else if (choice == 3) {
            player.socialize();
            player.setCharisma(player.getCharisma() + runEvent(socialize, randomEvent(), player));
        } else if (choice == 4) {
            player.game();
            player.setRank(player.getRank() + runEvent(gaming, randomEvent(), player));
        } else if (choice == 5) {
            player.exercise();
            player.setHealth(player.getHealth() + runEvent(exercise, randomEvent(), player));
        } else if (choice == 6) {
            player.shower();
            player.setHygiene(player.getHygiene() + runEvent(shower, randomEvent(), player));
        }
    }

    // EFFECTS: chooses a random event
    public int randomEvent() {
        return ranEvent.nextInt(10);
    }

    // EFFECTS: runs the event
    // if file not found, throw exception
    public int runEvent(File file, int event, Player player) throws IOException {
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
    public void runCharacterEvent(Character character) throws IOException {
        String eventDialogue = text.getDialogue(character, character.getEvents());
        System.out.println(eventDialogue);

        String promptDialogue = text.getPromptDialogue(character.getEvents(), character.getEventCount());
        System.out.println(promptDialogue);

        char userChoice = input.next().charAt(0);
        String choiceDialogue = text.getDialogue(character.getEvents(), character.getEventCount(), userChoice);
        System.out.println(choiceDialogue);
    }

}

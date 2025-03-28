package ui;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

import model.Character;
import model.CharacterManager;
import model.Event;
import model.EventLog;
import model.GameState;
import model.Note;
import model.NoteCollection;
import model.NoteFolder;
import model.Player;
import persistence.DialogueManager;
import persistence.SaveReader;
import persistence.SaveWriter;

// GameLoop is the main class that runs the daily cycle in the game. It handles user input,
// player actions, and manages interactions with characters and events. 
// It includes methods for choosing and executing actions like studying, gaming, socializing, etc. 
// The class also manages the player's notes and collections, allowing them to view, edit, 
// or create new notes and collections. 
//
// Each action taken by the player triggers a series of events, which can modify player stats 
// based on random outcomes. The loop continues until the player chooses to sleep or exit the game.
//
// It sets up the characters, handles the player's introduction, and progresses through 
// the daily cycle of the game. The game progresses over a series of days, during which the 
// player interacts with different characters and performs various actions. At the end of the 
// game, the player’s performance is evaluated. After 14 days, an ending plays and the game ends.
public class GameLoop {
    Scanner input = new Scanner(System.in);
    Random random = new Random();
    File menu = new File("data\\consoleVisual.txt");

    static File EXERCISE_FILE = new File("data\\exerciseEvents.txt");
    static File GAMING_FILE = new File("data\\gamingEvents.txt");
    static File SCHOOL_FILE = new File("data\\schoolEvents.txt");
    static File SHOWER_FILE = new File("data\\showerDialogue.txt");
    static File SOCIALIZE_FILE = new File("data\\socializeEvents.txt");
    static File STUDY_FILE = new File("data\\studyEvents.txt");

    static File GENERAL_FILE = new File("data\\introAndEnding.txt");
    static File BARTHOLOMEW_FILE = new File("data\\charBartholomew.txt");
    static File EVIE_FILE = new File("data\\charEvie.txt");
    static File DANIELLE_FILE = new File("data\\charDanielle.txt");
    static File MEDEA_FILE = new File("data\\charMedea.txt");
    static File MINERVA_FILE = new File("data\\charMinerva.txt");
    static File OWEN_FILE = new File("data\\charOwen.txt");
    static File TYLER_FILE = new File("data\\charTyler.txt");

    static Character BARTHOLOMEW = new Character("Bartholomew", "intelligence", 30, BARTHOLOMEW_FILE);
    static Character EVIE = new Character("Evie", "health", 30, EVIE_FILE);
    static Character MEDEA = new Character("Medea", "hygiene", 30, MEDEA_FILE);
    static Character MINERVA = new Character("Minerva", "charisma", 90, MINERVA_FILE);
    static Character DANIELLE = new Character("Danielle", "charisma", 30, DANIELLE_FILE);
    static Character OWEN = new Character("Owen", "gaming", 50, OWEN_FILE);
    static Character TYLER = new Character("Tyler", "kindness", 90, TYLER_FILE);

    static final String LOCATION = "data\\mainGameState.json";

    DialogueManager text;
    CharacterManager charManager;
    Random ranEvent;
    GameState gs;
    Player player;
    int day;
    NoteFolder noteFolder;
    ArrayList<Character> allChar;

    // EFFECTS: constructs a game loop with no player
    public GameLoop() {
        text = new DialogueManager();
        charManager = new CharacterManager();
        ranEvent = new Random();
        gs = new GameState();
        allChar = new ArrayList<Character>();
        noteFolder = new NoteFolder();
        allChar.add(BARTHOLOMEW);
        allChar.add(EVIE);
        allChar.add(MEDEA);
        allChar.add(MINERVA);
        allChar.add(TYLER);
        allChar.add(OWEN);
        day = 1;
    }

    // EFFECTS: constructs a game loop with a given player
    public GameLoop(Player player) {
        text = new DialogueManager();
        charManager = new CharacterManager();
        ranEvent = new Random();
        gs = new GameState();
        this.player = player;
        noteFolder = new NoteFolder();
        allChar = new ArrayList<Character>();
        allChar.add(BARTHOLOMEW);
        allChar.add(EVIE);
        allChar.add(MEDEA);
        allChar.add(MINERVA);
        allChar.add(TYLER);
        allChar.add(OWEN);
        day = 1;
    }

    // EFFECTS: returns this game states note folder
    public NoteFolder getNoteFolder() {
        return gs.getNoteFolder();
    }

    // MODIFIES: this
    // EFFECTS: the main code loop for one day
    public int dayLoop()
            throws IOException {
        System.out.println(text.getDialogue(menu, 40, 56));
        while (true) {
            try {
                int choice = input.nextInt();
                if (choice >= 7 && choice <= 12 || choice == 0) {
                    if (choice == 7) {
                        triggerSleep(); // player sleeps early and day advances
                        day = day + 1;
                        return day;
                    } else if (choice == 12) {
                        saveOrReload();
                    } else {
                        handleSpecialChoice(choice);
                    }
                } else {
                    action(choice); // processes player action
                }
            } catch (InputMismatchException e) {
                System.out.println("not a valid input. please try again.");
                input.next();
            }
            return day;
        }

    }

    // EFFECTS: brings user into a menu where they can save their data or reload
    // past saved data
    public void saveOrReload() {
        System.out.println("What would you like to do?\r\n1. save the game\r\n2. load a save");
        while (true) {
            try {
                int choice = input.nextInt();
                if (choice == 1) {
                    save(); // save game
                    break;
                } else if (choice == 2) {
                    load(); // load game
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("not a valid input. please try again.");
                input.next();
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: saves gameState to the file
    public void save() {
        SaveWriter saveWriter = new SaveWriter(LOCATION);
        try {
            // saves the game state at this point
            gs.addPlayer(player);
            gs.addCharManager(charManager);
            gs.addCharacters(allChar);
            gs.addNoteFolder(noteFolder);
            gs.addDay(day);

            // writes this information into a json file
            saveWriter.open();
            saveWriter.write(gs);
            saveWriter.close();
            System.out.println("your game was successfully saved to " + LOCATION + "!");
        } catch (FileNotFoundException e) {
            System.out.println("there was an error while saving your game to " + LOCATION + ".");
        }
    }

    // MODIFIES: this
    // EFFECTS: loads gameState to file
    public void load() {
        SaveReader saveReader = new SaveReader(LOCATION);
        GameState load = new GameState();
        try {
            load = saveReader.readGameState();
            this.gs = load; // game state updated to the load

            // change all objects to the loaded objects
            this.player = gs.getPlayer();
            this.day = gs.getDay();
            this.charManager = gs.getCharacterManager();
            this.noteFolder = gs.getNoteFolder();

            System.out.println("your game was successfully loaded to " + LOCATION + "!");
        } catch (IOException e) {
            System.out.println("there was an error while loading your game to " + LOCATION + ".");
        }
    }

    // EFFECTS: handles special choices (notes, viewing stats, friendship)
    public void handleSpecialChoice(int choice)
            throws IOException {
        if (choice == 8) {
            handleNotes(); // opens note management menu
        } else if (choice == 9) {
            handleViewingNotes(); // opens note viewing menu
        } else if (choice == 10) {
            displayPlayerStats(); // displays player stats
        } else if (choice == 11) {
            displayPlayerFriendship(); // displays player friendship
        } else {
            printEventLog();
            System.exit(0);
        }
    }

    // EFFECTS: player sleeps and replenishes energy to full
    public void triggerSleep() {
        System.out.println("You go to sleep.");
        player.sleep();
    }

    // EFFECTS: displays note menu options and triggers note options
    public void handleNotes() throws IOException {
        System.out.println(text.getDialogue(menu, 18, 28));
        notes(input.nextInt()); // user choice is next input
    }

    // EFFECTS: displays viewing note/collection menu options and triggers
    // displaying them
    public void handleViewingNotes() {
        System.out.println("What would you like to do?\r\n1. view collections\r\n2. view notes ");
        displayNote(input.nextInt()); // user choice is next input
    }

    // EFFECTS: displays player stats
    public void displayPlayerStats() throws IOException {
        System.out.println(text.getDialogue(menu, 30, 32));
        System.out.println("name: " + "          " + player.getName());
        System.out.println("current energy: " + player.getEnergy());
        System.out.println("grade: " + "         " + player.getGrade());
        System.out.println("rank: " + "          " + player.getRankName(player.getRank()) + "\r\n");
        System.out.println("kindness: " + "      " + player.getKindness());
        System.out.println("intimidation: " + "  " + player.getIntimidation());
        System.out.println("health: " + "        " + player.getHealth());
        System.out.println("charisma: " + "      " + player.getCharisma());
        System.out.println("hygiene: " + "       " + player.getHygiene());
        System.out.println("intelligence: " + "  " + player.getIntelligence());
        System.out.println("win rate: " + "      " + player.getWinRate());
        System.out.println("-------------------------------------");
    }

    // EFFECTS: displays all met characters friendship levels
    public void displayPlayerFriendship() throws IOException {
        System.out.println(text.getDialogue(menu, 36, 38));
        for (int x = 0; x < charManager.getMetCharacters().size(); x++) {
            Character npc = charManager.getMetCharacters().get(x); // gets character at index x
            System.out.println(npc.getName()); // displays character name
            System.out.println(npc.getFriendship()); // displays character friendship
            System.out.println(npc.getEventCount()); // displays character event
        }
        System.out.println("-------------------------------------" + "\r\n");
    }

    // EFFECTS: displays all notes in a collection OR all collection titles
    // depending on user choice
    public void displayNote(int choice) {
        if (choice == 2) {
            int collectionIndex = -1;
            System.out.println("which note collection would you like to view? ");
            do {
                collectionIndex = input.nextInt();
            } while (!(collectionIndex < noteFolder.getFolder().size() && collectionIndex >= 0));
            for (int x = 0; x < noteFolder.getFolder().get(collectionIndex).getCollection().size(); x++) {
                Note note = noteFolder.getFolder().get(collectionIndex).getCollection().get(x); // gets note at index x
                System.out.println("note " + x + " title: " + note.getTitle()); // displays note title
                System.out.println("note " + x + " content: " + note.getContent()); // displays note content
                System.out.println();
            }
        } else if (choice == 1) {
            for (int x = 0; x < noteFolder.getFolder().size(); x++) {
                NoteCollection collection = noteFolder.getFolder().get(x); // gets collection at index x
                System.out.println("collection " + x + ": " + collection.getTitle()); // displays collection title
            }
        } else {
            System.out.println("not a valid choice");
        }

    }

    // EFFECTS: user choice directs user to either note() method or collection()
    // depending on whether user is dealing with a note or a collection
    public void notes(int choice) {
        if (choice == 1 || choice == 2 || choice == 6) {
            note(choice); // dealing with an individual note
        }
        if (choice == 3 || choice == 4 || choice == 5 || choice == 7) {
            collection(choice); // dealing with a collection of notes
        } else {
            System.out.println("not a valid choice");
        }
    }

    // EFFECTS: adds, removes, or edits a note depending on user choice
    public void note(int choice) {
        int index = -1;
        System.out.println("enter the collection index that you wish to alter: ");
        do {
            index = input.nextInt(); // collection index
        } while (!(index < noteFolder.getFolder().size() && index >= 0)); // while collection is within range
        if (choice == 1) { // adding a note
            System.out.println("enter the title of the new note: ");
            String title = input.next();
            System.out.println("enter the content of the new note: ");
            noteFolder.getFolder().get(index).addNote(title, input.next()); // content is the next user input!
        } else {
            int noteIndex = -1;
            System.out.println("enter the note index: ");
            do {
                noteIndex = input.nextInt(); // note index
            } while (!(noteIndex < noteFolder.getFolder().get(index).getCollection().size() && noteIndex >= 0));
            if (choice == 2) { // removes a note
                noteFolder.getFolder().get(index).removeNote(noteIndex);
            } else { // edit note content
                System.out.println("enter the content of the new note: ");
                noteFolder.getFolder().get(index).getCollection().get(noteIndex).replaceContent(input.next());
            }
        }
    }

    // EFFECTS: adds, removes, swaps, or edits a note collection depending on user
    // choice
    public void collection(int choice) {
        int index = -1;
        int secondIndex;
        if (choice == 3) { // adds note collection
            System.out.println("enter the title of the new note collection: ");
            noteFolder.addCollection(input.next()); // title is the next user's input
        } else {
            System.out.println("enter the collection index that you wish to alter: ");
            do {
                index = input.nextInt(); // collection index
            } while (!(index < noteFolder.getFolder().size() && index >= 0));
            if (choice == 4) { // removes collection
                noteFolder.removeCollection(index);
            } else if (choice == 5) { // swap collections
                System.out.println("enter the second collection index that you wish to swap with the first: ");
                do {
                    secondIndex = input.nextInt(); // second collection index
                } while (!(secondIndex < noteFolder.getFolder().size() && secondIndex >= 0));
                noteFolder.swapCollectionOrder(index, secondIndex); // swap
            } else { // replace title of collection
                System.out.println("enter the new title of the collection: ");
                noteFolder.getFolder().get(index).replaceTitle(input.next()); // title is the next user's input
            }
        }

    }

    // EFFECTS: action
    // if file not found, throw exception
    public void action(int choice) throws IOException {
        if (choice == 1 && player.getEnergy() >= 10) { // go to class
            player.setEnergy(player.getEnergy() - 10);
            player.setGrade(player.getGrade() + 1 + runEvent(SCHOOL_FILE, randomEvent()));
        } else if (choice == 2 && player.getEnergy() >= 20) { // study
            player.study();
            player.setIntelligence(player.getIntelligence() + runEvent(STUDY_FILE, randomEvent()));
        } else if (choice == 3 && player.getEnergy() >= 20) { // socialize
            player.socialize();
            player.setCharisma(player.getCharisma() + runEvent(SOCIALIZE_FILE, randomEvent()));
        } else if (choice == 4 && player.getEnergy() >= 20) { // game
            player.game();
            player.setRank(player.getRank() + runEvent(GAMING_FILE, randomEvent()));
        } else if (choice == 5 && player.getEnergy() >= 20) { // exercise
            player.exercise();
            player.setHealth(player.getHealth() + runEvent(EXERCISE_FILE, randomEvent()));
        } else if (choice == 6 && player.getEnergy() >= 10) { // shower
            player.shower();
            player.setHygiene(player.getHygiene() + runEvent(SHOWER_FILE, randomEvent()));
        } else { // not enough energy
            System.out.println("You don't have enough energy to do that.");
        }
    }

    // EFFECTS: chooses a random event
    public int randomEvent() {
        return ranEvent.nextInt(10);
    }

    // EFFECTS: runs the event
    // if file not found, throw exception
    public int runEvent(File file, int event) throws IOException {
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
        System.out.println(eventDialogue); // display pre-choice event dialogue

        String promptDialogue = text.getPromptDialogue(character.getEvents(), character.getEventCount());
        System.out.println(promptDialogue); // display prompt dialogue

        char userChoice = input.next().charAt(0);
        String choiceDialogue = text.getDialogue(character.getEvents(), character.getEventCount(), userChoice);
        System.out.println(choiceDialogue); // displays dialogue based on user choice
        // if choice not applicable, event ends prematurely
        character.nextEvent();
    }

    // EFFECTS: initializes characters that the player will meet during the game
    public void initializeCharacters(Random random) {
        charManager.addMetCharacters(OWEN); // adds owen to the player's met characters (default)
        charManager.addMetCharacters(allChar.get(random.nextInt(allChar.size()))); // adds a random npc
    }

    // EFFECTS: starts the main game loop; iterates through it 14 times and an
    // ending is reached
    public void startGame() {
        System.out.println("Time to start the day!\r\n");
        try {
            do {
                processNewCharacters(); // checks if there's any new characters
                Character randomChar = charManager.triggerCharacterEvent(); // runs intro npc event
                runCharacterEvent(randomChar);
                do {
                    day = processDailyEvents(); // loops through the day
                } while (player.getEnergy() > 0);
                player.sleep(); // automatically restores player energy to max
                day = day + 1;
            } while (day < 15);
            System.out.println("You beat the game!");
        } catch (IOException e) {
            System.out.println("an error occured while processing a game event.");

        }

    }

    // EFFECTS: checks for any new characters the user might meet
    public void processNewCharacters() throws IOException {
        ArrayList<Character> newChars = charManager.getNewCharacters(player, allChar);
        for (int x = 0; x < newChars.size(); x++) {
            Character npc = charManager.getNewCharacters().get(x);
            if (!charManager.getMetCharacters().contains(npc)) {
                charManager.checkNewCharacter(npc.getThreshold(), player, npc);
                if (charManager.getPlayerStat(player, npc.getTrait()) >= npc.getThreshold()) {
                    charManager.getNewCharacters().remove(npc);
                }
            }
        }

    }

    // EFFECTS: day loops
    public int processDailyEvents() throws IOException {
        System.out.println("-------------------------------------\r\n" + "               day: " + day);
        return dayLoop();
    }

    // EFFECTS: chooses and displays the ending based on the player's final stats
    public void ending(Player player) {
        System.out.println("you reached the end!");
    }

    // EFFECTS: displays the intro sequence
    // if file not found, throw exception
    public String intro() throws IOException {
        String name = "";
        int choice = -1;
        Scanner input = new Scanner(System.in);
        String firstIntro = text.getDialogue(GENERAL_FILE, 0);
        System.out.println(firstIntro);
        do {
            name = input.next(); // user inputs the name
            System.out.println("Are you sure your name is " + name + "?\r\n 1. No\r\n 2. Yes");
            try {
                do {
                    choice = input.nextInt(); // waits for valid choice input
                } while (!(choice == 1 || choice == 2));
            } catch (Exception e) {
                System.out.println("that's not a valid choice!"); // invalid input
            }
        } while (choice != 2); // loops until player confirms their name

        System.out.println("Of course! How could you forget? The great " + name + " Johnvis!\r\n");
        String secondIntro = text.getDialogue(GENERAL_FILE, 1);
        System.out.println(secondIntro);
        System.out.println();
        return name;
    }

    // EFFECTS: prints the event log when the user exits the program
    private static void printEventLog() {
        System.out.println("application logged events:");
        for (Event event : EventLog.getInstance()) {
            System.out.println(event);
        }
    }

}

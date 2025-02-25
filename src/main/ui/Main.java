package ui;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import model.Character;
import model.CharacterManager;
import model.DialogueManager;
import model.NoteFolder;
import model.Player;

// Main is what initiates all the code, responsible for initializing and running the game loop. 
// It sets up the characters, handles the player's introduction, and progresses through 
// the daily cycle of the game. The game progresses over a series of days, during which the 
// player interacts with different characters and performs various actions. At the end of the 
// game, the player’s performance is evaluated.
//
// After 14 days, the player gets an ending based on their stats.
public class Main {
    static File general = new File("data\\introAndEnding.txt");
    static File bartholomew = new File("data\\charBartholomew.txt");
    static File evie = new File("data\\charEvie.txt");
    static File danielle = new File("data\\charDanielle.txt");
    static File medea = new File("data\\charMedea.txt");
    static File minerva = new File("data\\charMinerva.txt");
    static File owen = new File("data\\charOwen.txt");
    static File tyler = new File("data\\charTyler.txt");

    static GameLoop gameLoop = new GameLoop();
    static DialogueManager text = new DialogueManager();
    static CharacterManager charManager = new CharacterManager();
    static NoteFolder noteFolder = new NoteFolder();

    static Character barth = new Character("Bartholomew", "intelligence", 30, bartholomew);
    static Character ev = new Character("Evie", "health", 30, evie);
    static Character med = new Character("Medea", "hygiene", 30, medea);
    static Character min = new Character("Minerva", "charisma", 90, minerva);
    static Character dan = new Character("Danielle", "charisma", 30, danielle);
    static Character ow = new Character("Owen", "gaming", 50, owen);
    static Character tyl = new Character("Tyler", "kindness", 90, tyler);

    static ArrayList<Character> allChar = new ArrayList<Character>();

    // EFFECTS: initializes allChar with unchanging number of char
    static void setUp() {
        allChar.add(barth);
        allChar.add(ev);
        allChar.add(med);
        allChar.add(min);
        allChar.add(tyl);
        allChar.add(ow);
    }

    // EFFECTS: runs the game
    public static void main(String[] args) throws Exception {
        setUp();
        Random random = new Random();
        Player player;
        initializeCharacters(random);

        String name = intro(); // gets player name from intro
        player = new Player(name);

        startGame(player);
    }

    // EFFECTS: initializes characters that the player will meet during the game
    public static void initializeCharacters(Random random) {
        charManager.addMetCharacters(ow); // adds owen to the player's met characters (default)
        charManager.addMetCharacters(allChar.get(random.nextInt(allChar.size()))); // adds a random npc
    }

    // EFFECTS: starts the main game loop; iterates through it 14 times and an
    // ending is reached
    public static void startGame(Player player) {
        int day = 1;
        System.out.println("Time to start the day!\r\n");
        try {
            do {
                processNewCharacters(player); // checks if there's any new characters
                Character randomChar = charManager.triggerCharacterEvent(); // runs intro npc event
                gameLoop.runCharacterEvent(randomChar);
                do {
                    day = processDailyEvents(player, day); // loops through the day
                } while (player.getEnergy() > 0);
                player.sleep(); // automatically restores player energy to max
                day++;
            } while (day < 15);
            System.out.println("You beat the game!");
        } catch (IOException e) {
            System.out.println("an error occured while processing a game event.");

        }

    }

    // EFFECTS: checks for any new characters the user might meet
    public static void processNewCharacters(Player player) throws IOException {
        ArrayList<Character> newChars = charManager.getNewCharacters(player, allChar);
        for (int x = 0; x < newChars.size(); x++) {
            Character npc = charManager.getNewCharacters().get(x);
            if (!charManager.getMetCharacters().contains(npc)) {
                charManager.checkNewCharacter(npc.getThreshold(), player, npc);
            }
        }

    }

    // EFFECTS: day loops
    public static int processDailyEvents(Player player, int day) throws IOException {
        System.out.println("-------------------------------------\r\n" + "               day: " + day);
        return gameLoop.dayLoop(player, charManager, noteFolder, day);
    }

    // EFFECTS: chooses and displays the ending based on the player's final stats
    public static void ending(Player player) {

    }

    // EFFECTS: displays the intro sequence
    // if file not found, throw exception
    public static String intro() throws IOException {
        String name = "";
        int choice = -1;
        Scanner input = new Scanner(System.in);
        String firstIntro = text.getDialogue(general, 0);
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
        String secondIntro = text.getDialogue(general, 1);
        System.out.println(secondIntro);
        System.out.println();
        return name;
    }

}

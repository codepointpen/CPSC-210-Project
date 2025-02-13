package ui;

import java.io.File;
import java.util.ArrayList;
import java.util.Random;
//import java.util.Random;
import java.util.Scanner;
import model.Character;
import model.CharacterManager;
import model.DialogueManager;
import model.NoteFolder;
import model.Player;

public class Main {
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
        Scanner input = new Scanner(System.in);
        Player player;
        charManager.addMetCharacters(ow);
        charManager.addMetCharacters(allChar.get(random.nextInt(allChar.size())));

        int day = 1;

        System.out.println("What's your name?");
        String name = input.next();
        player = new Player(name);
        
        do {
            for (int x = 0; x < charManager.getNewCharacters(player, allChar).size(); x++) {
                Character npc = charManager.getNewCharacters().get(x);
                charManager.checkNewCharacter(npc.getThreshold(), player, npc);
            }
            while(player.getEnergy() > 0) {
                gameLoop.dayLoop(player, charManager, noteFolder);
            }
            day++;
        } while (day < 15);

        System.out.println("You beat the game!");

    }

    // EFFECTS: chooses and displays the ending based on the player's final stats 
    public void ending(Player player) {

    }

    // EFFECTS: displays the intro sequence 
    public void intro() {

    }



}

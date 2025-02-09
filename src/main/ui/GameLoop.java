package ui;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import model.Character;
import model.CharacterManager;
import model.DialogueManager;
import model.Player;

public class GameLoop {
    Scanner input = new Scanner(System.in);
    Random random = new Random();
    File menu = new File("data\\consoleVisual.txt");

    // File barth = new File("data\\charBartholomew.txt");
    // File evie = new File("data\\charEvie.txt");
    // File medea = new File("data\\charMedea.txt");
    // File minerva = new File("data\\charMinerva.txt");
    // File owen = new File("data\\charOwen.txt");
    // File tyler = new File("data\\charTyler.txt");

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
    //          if file not found, throw exception
    public void dayLoop(Player player, ArrayList<model.Character> allChar) throws FileNotFoundException {
        // for(int x = 0; x < charManager.getNewCharacters(player, allChar).size();
        // x++){
        // Character npc = charManager.getNewCharacters().get(x);
        // charManager.checkNewCharacter(npc.getThreshold(), player, npc);
        // }

        Character random = charManager.triggerCharacterEvent();
        System.out.println(text.getDialogue(random, random.getEvents(), 'a')); // come back to this!

        System.out.println(text.getDialogue(menu, 1, 12));
        int choice = input.nextInt();

        if (choice == 7 || choice == 0) {
            if (choice == 7) {
                System.out.println("You go to sleep.");
                player.sleep();
            } else {
                System.exit(0);
            }
        } else {
            action(choice, player);
        }
        
    }

    // TODO: ask TA how to make this method shorter, ignore for now
    // EFFECTS: action 
    //          if file not found, throw exception
    public void action(int choice, Player player) throws FileNotFoundException {
        switch (choice) {
            case 1:
                runEvent(school, randomEvent());
                break;
            case 2:
                player.study();
                break;
            case 3:
                player.socialize();
                break;
            case 4:
                player.game();
                break;
            case 5:
                player.exercise();
                break;
            case 6:
                player.shower();
                break;
        }
    }

    // EFFECTS: chooses a random event
    public int randomEvent() {
        return ranEvent.nextInt(10);
    }

    // EFFECTS: runs the event
    //          if file not found, throw exception
    public void runEvent(File file, int event) throws FileNotFoundException {
        String eventDialogue = text.getDialogue(file, event);
        System.out.println(eventDialogue);

        System.out.println("Enter your choice (1, 2, 3, etc.):");
        int userChoice = input.nextInt();

        String choiceDialogue = text.getDialogue(file, event, userChoice);
        System.out.println(choiceDialogue);

        System.out.println("Enter your choice (1, 2, 3, etc.):");
        userChoice = input.nextInt();

        choiceDialogue = text.getDialogue(file, event, userChoice);
        System.out.println(choiceDialogue);

    }

    // REQUIRES: day > 0
    // EFFECTS: checks if the day falls on a test day or a scripted event day
    public boolean checkDay(int day) {
        if (day == 1 || day == 6 || day == 7 || day == 10 || day == 13 || day == 14) {
            return true;
        }
        return false;
    }

}

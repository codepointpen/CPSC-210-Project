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
    public void dayLoop(Player player, CharacterManager charManager) throws FileNotFoundException {
        // for(int x = 0; x < charManager.getNewCharacters(player, allChar).size();
        // x++){
        // Character npc = charManager.getNewCharacters().get(x);
        // charManager.checkNewCharacter(npc.getThreshold(), player, npc);
        // }

        Character random = charManager.triggerCharacterEvent();
        runCharacterEvent(random);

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
    // if file not found, throw exception
    public void action(int choice, Player player) throws FileNotFoundException {
        switch (choice) {
            case 1:
                runEvent(school, randomEvent());
                break;
            case 2:
                runEvent(study, randomEvent());
                break;
            case 3:
                runEvent(socialize, randomEvent());
                break;
            case 4:
                runEvent(gaming, randomEvent());
                break;
            case 5:
                runEvent(exercise, randomEvent());
                break;
            case 6:
                runEvent(shower, randomEvent());
                break;
        }

    }

    // EFFECTS: chooses a random event
    public int randomEvent() {
        return ranEvent.nextInt(10);
    }

    // EFFECTS: runs the event
    // if file not found, throw exception
    public void runEvent(File file, int event) throws FileNotFoundException {
        String eventDialogue = text.getDialogue(file, event);
        System.out.println(eventDialogue);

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

    // REQUIRES: day > 0
    // EFFECTS: checks if the day falls on a test day or a scripted event day
    public boolean checkDay(int day) {
        if (day == 1 || day == 6 || day == 7 || day == 10 || day == 13 || day == 14) {
            return true;
        }
        return false;
    }

}

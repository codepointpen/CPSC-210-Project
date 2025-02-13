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

        Character random = charManager.triggerCharacterEvent();
        runCharacterEvent(random);

        System.out.println(text.getDialogue(menu, 1, 12));
        int choice = input.nextInt();
        // 8. edit notes
        if (choice == 7 || choice == 0) {
            if (choice == 7) {
                System.out.println("You go to sleep.");
                player.sleep();
            }
            if (choice == 8) {
                // add note collection
            } else {
                System.exit(0);
            }
            } else {
            action(choice, player);
        }

    }

    // EFFECTS: add, remove, or swap collections or add, remove notes depending on user choice
    public void note (int choice) {

    }

    // TODO: ask TA how to make this method shorter, ignore for now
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

    // REQUIRES: day > 0
    // EFFECTS: checks if the day falls on a test day or a scripted event day
    public boolean checkDay(int day) {
        if (day == 1 || day == 6 || day == 7 || day == 10 || day == 13 || day == 14) {
            return true;
        }
        return false;
    }

}

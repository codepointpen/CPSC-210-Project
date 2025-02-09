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
    //CharacterManager charManager = new CharacterManager();
    Random ranEvent = new Random();

    // EFFECTS: the main code loop for one day
    //          if file not found, throw exception
    public void dayLoop(Player player, CharacterManager charManager) throws FileNotFoundException {

    }



    // TODO: ask TA how to make this method shorter, ignore for now
    // EFFECTS: action 
    //          if file not found, throw exception
    public void action(int choice, Player player) throws FileNotFoundException {
        
    }

    // EFFECTS: chooses a random event
    public int randomEvent() {
        return -1;
    }

    // EFFECTS: runs the event
    //          if file not found, throw exception
    public void runEvent(File file, int event) throws FileNotFoundException {
        
    }

    // REQUIRES: day > 0
    // EFFECTS: checks if the day falls on a test day or a scripted event day
    public boolean checkDay(int day) {
       
    }

}

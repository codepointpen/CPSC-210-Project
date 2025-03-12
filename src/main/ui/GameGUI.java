package ui;

import javax.swing.*;
import model.Player;
import model.Note;
import model.NoteCollection;
import model.NoteFolder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameGUI extends JFrame {
    private GameLoop gameLoop;
    private JFrame mainFrame;
    private JTextArea textArea;
    private JPanel choicesPanel;
    private JPanel statsPanel;
    private NoteFolder noteFolder; // Assuming noteFolder holds all the note collections

    // EFFECTS: constructs a gameGUI using a gameLoop
    public GameGUI(GameLoop gameLoop) {
    }

    // EFFECTS: initializes the main game GUI, sets up the story area, choices panel,
    //          and stats panel, and displays the main menu
    private void initializeGUI() {

    }

    // EFFECTS: displays the main menu with options for a new game, loading a game, or exiting
    private void showMainMenu() {

    }

    // EFFECTS: starts a new game by initializing the game loop
    private void startNewGame() {

    }

    // EFFECTS: starts the game for the new day
    private void startDay() {

    }

    // EFFECTS: performs the selected action based on the user's choice, updates stats, and checks energy
    private void performAction(int choice) {
    
    }

    // EFFECTS: displays the notes menu, allowing the user to view, add, or manage notes
    private void showNotesMenu() {

    }

    // EFFECTS: adds a new note to the specified collection within the note folder
    //          prompts user for title, content, and collection index
    private void addNote() {
     
    }

    // EFFECTS: adds a new collection to the note folder
    //          prompts user for collection title
    private void addCollection() {

    }

    // EFFECTS: displays notes or collections based on user choice 
    private void displayNote(int choice) {
   
    }

    // EFFECTS: updates the stats panel to reflect the current state of the player's attributes
    private void updateStatsPanel() {
  
    }

    // EFFECTS: checks if the player's energy is depleted, and triggers sleep if necessary
    private void checkEnergy() {

    }

    // EFFECTS: adds a new choice button to the choices panel, allowing user to make a selection
    private void addChoiceButton(String text, ActionListener action) {
     
    }

    // EFFECTS: adds a new stat label to the stats panel, displaying a player's attribute
    private void addStatLabel(String text) {

    }

    // EFFECTS: clears all the choice buttons from the choices panel
    private void clearChoices() {

    }

    // EFFECTS: displays an error message in a dialog box
    private void showError(String message) {

    }

    // EFFECTS: saves the current game state to a file
    private void saveGame() {

    }

    // EFFECTS: loads the previously saved game state
    private void loadGame() {
 
    }

}

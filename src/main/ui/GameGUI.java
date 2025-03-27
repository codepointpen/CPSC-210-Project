package ui;

import javax.swing.*;
import model.Player;
import model.EventLog;
import model.Note;
import model.NoteCollection;
import model.NoteFolder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

import model.Event;
import model.EventLog;

// GameGUI is the main graphical user interface for the game. It displays the game story, choices, and player stats. 
// The class sets up the game window and updates it based on player actions. 
//
// It shows menus with buttons for the player to choose actions like studying, socializing, or managing notes. 
// It also lets the player interact through input boxes for adding notes and collections.
//
// GameGUI works with GameLoop to handle actions, update stats, and move the game forward. It also allows 
// the player to save and load their progress.
public class GameGUI extends JFrame implements WindowListener {
    private GameLoop gameLoop;
    private JFrame mainFrame;
    private JTextArea textArea;
    private JPanel choicesPanel;
    private JPanel statsPanel;
    private NoteFolder noteFolder;
    private JLabel imageLabel;
    private JPanel centerPanel;
    JScrollPane scrollPane;

    // EFFECTS: constructs a gameGUI using a gameLoop
    public GameGUI(GameLoop gameLoop) {
        this.gameLoop = gameLoop;
        this.noteFolder = new NoteFolder();
        initializeGUI();

        // stats panel
        // grid layout because stats are binary, also makes it easy to manage
        statsPanel = new JPanel(new GridLayout(1, 5, 10, 10));
        updateStatsPanel();
        mainFrame.add(statsPanel, BorderLayout.NORTH);

        showMainMenu();
        mainFrame.setVisible(true); // displays frame
    }

    // EFFECTS: initializes the main game GUI, sets up the story area, choices
    // panel, and stats panel, and displays the main menu
    private void initializeGUI() {
        // main frame
        // border layout as things don't need to be as strictly organized
        mainFrame = new JFrame("ranked or rated");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(1200, 600);
        mainFrame.setLayout(new BorderLayout());
        windowListener();

        // story display area
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        scrollPane = new JScrollPane(textArea); // can scroll text in case there is too much
        mainFrame.add(scrollPane, BorderLayout.CENTER);

        // load an image
        ImageIcon icon = new ImageIcon("data\\tree.png"); // new image
        imageLabel = new JLabel(icon); // add image to new label
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        // create a panel to hold both text and image
        centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(imageLabel, BorderLayout.NORTH); // place image above text
        mainFrame.add(centerPanel, BorderLayout.CENTER); // add panel

        // choices panel
        choicesPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        JScrollPane choicesScroll = new JScrollPane(choicesPanel);
        choicesScroll.setPreferredSize(new Dimension(800, 150));
        mainFrame.add(choicesScroll, BorderLayout.SOUTH);

    }

    // EFFECTS: add a window listener to check if the program has been quit or not
    private void windowListener() {

    }

    // WINDOW METHODS
    
    // EFFECTS: checks when the window closes, and prints the event log in the console
    @Override
    public void windowClosing(WindowEvent e) {
        printEventLog(); // print the event log 
    }

    // EFFECTS: checks when the window is closed, and prints to console 
    @Override
    public void windowClosed(WindowEvent e) {
        System.out.println("window closed");
    }

    // EFFECTS: checks when the window is opened, and prints to console 
    @Override
    public void windowOpened(WindowEvent e) {
        System.out.println("window opened");
    }

    // EFFECTS: checks when the window is iconed, and prints to console 
    @Override
    public void windowIconified(WindowEvent e) {
        System.out.println("window iconified.");
    }

    // EFFECTS: checks when the window is un-iconed, and prints to console 
    @Override
    public void windowDeiconified(WindowEvent e) {
        System.out.println("window deiconified.");
    }

    // EFFECTS: checks when the window is activated, and prints to console 
    @Override
    public void windowActivated(WindowEvent e) {
        System.out.println("window activated.");
    }

    // EFFECTS: checks when the window is deactivated, and prints to console 
    @Override
    public void windowDeactivated(WindowEvent e) {
        System.out.println("window deactivated.");
    }

    // EFFECTS: prints the event log when the user exits the program
    private static void printEventLog() {
        System.out.println("application logged events:");
        for (Event event : EventLog.getInstance()) {
            System.out.println(event);
        }
    }

    // EFFECTS: displays the main menu with options for a new game, loading a game,
    // or exiting
    private void showMainMenu() {
        clearChoices();
        textArea.setText("welcome!\n"); // setText -> displays text in textArea

        addChoiceButton("new game", e -> startNewGame());
        addChoiceButton("load game", e -> loadGame());
        addChoiceButton("exit", e -> System.exit(0));
    }

    // EFFECTS: starts a new game by initializing the game loop
    private void startNewGame() {
        try {
            gameLoop = new GameLoop();
            String name = JOptionPane.showInputDialog(mainFrame, "Enter your name:");
            if (name != null && !name.isEmpty()) {
                gameLoop.player = new Player(name);
                centerPanel.remove(imageLabel); // remove the image when starting the game
                centerPanel.revalidate(); // updates the display so the panel shows up correctly
                centerPanel.repaint(); // redraws the panel
                startDay();
            }
        } catch (Exception e) {
            showError("error starting new game: " + e.getMessage());
        }
    }

    // EFFECTS: starts the game for the new day
    private void startDay() {
        clearChoices();
        updateStatsPanel();

        textArea.append("\nday " + gameLoop.day);

        // e = object passed when button is clicked
        // -> = lamda
        // performAction(x) is the body and what happens when the button is clicked
        addChoiceButton("go to class", e -> performAction(1));
        addChoiceButton("study", e -> performAction(2));
        addChoiceButton("socialize", e -> performAction(3));
        addChoiceButton("manage notes", e -> showNotesMenu());
        addChoiceButton("save game", e -> saveGame());
        addChoiceButton("load game", e -> loadGame());
    }

    // EFFECTS: performs the selected action based on the user's choice, updates
    // stats, and checks energy
    private void performAction(int choice) {
        try {
            gameLoop.action(choice);
            updateStatsPanel();
            checkEnergy();
        } catch (Exception ex) {
            showError("error performing action: " + ex.getMessage());
        }
    }

    // EFFECTS: displays the notes menu, allowing the user to view, add, or manage
    // notes
    private void showNotesMenu() {
        clearChoices();
        textArea.append("\nwhat would you like to do?\n");

        addChoiceButton("view notes", e -> displayNote(2));
        addChoiceButton("add note", e -> addNote());
        addChoiceButton("add collection", e -> addCollection());
        addChoiceButton("edit note", e -> editNote());
        addChoiceButton("back", e -> startDay());
    }

    // EFFECTS: allows the user to select a note and edit its content
    private void editNote() {
        // ask user for the collection index
        String collectionIndexStr = JOptionPane.showInputDialog(mainFrame, "enter collection index:");
        int collectionIndex;
        try {
            collectionIndex = Integer.parseInt(collectionIndexStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(mainFrame, "invalid input. please enter a number.");
            return;
        }

        // ask user for the note index
        String noteIndexStr = JOptionPane.showInputDialog(mainFrame, "enter note index:");
        int noteIndex;
        try {
            noteIndex = Integer.parseInt(noteIndexStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(mainFrame, "invalid input. please enter a number.");
            return;
        }

        // retrieve the note and ask for new content
        String newContent = JOptionPane.showInputDialog(mainFrame, "enter new note content:");
        if (newContent != null) {
            noteFolder.getFolder().get(collectionIndex).getCollection().get(noteIndex).replaceContent(newContent);
            JOptionPane.showMessageDialog(mainFrame, "note updated successfully!");
        }
    }

    // EFFECTS: adds a new note to the specified collection within the note folder
    // prompts user for title, content, and collection index
    private void addNote() {
        String title = JOptionPane.showInputDialog(mainFrame, "enter note title:");
        String content = JOptionPane.showInputDialog(mainFrame, "enter note content:");
        if (title != null && content != null) {
            int collectionIndex = Integer.parseInt(JOptionPane.showInputDialog(mainFrame, "enter collection index:"));
            noteFolder.getFolder().get(collectionIndex).addNote(title, content);
        }
    }

    // EFFECTS: adds a new collection to the note folder
    // prompts user for collection title
    private void addCollection() {
        String collectionTitle = JOptionPane.showInputDialog(mainFrame, "enter collection title:");
        if (collectionTitle != null) {
            noteFolder.addCollection(collectionTitle);
            JOptionPane.showMessageDialog(mainFrame, "new collection added!");
        }
    }

    // EFFECTS: displays notes or collections based on user choice
    private void displayNote(int choice) {
        // textArea.append("\ndisplaying Notes:\n");
        if (choice == 2) {
            int collectionIndex = Integer.parseInt(JOptionPane.showInputDialog(mainFrame, "enter collection index"));
            for (int i = 0; i < noteFolder.getFolder().get(collectionIndex).getCollection().size(); i++) {
                Note note = noteFolder.getFolder().get(collectionIndex).getCollection().get(i);
                textArea.append("note " + i + " title" + ": " + note.getTitle());
                textArea.append("\nnote " + i + " content" + ": " + note.getContent() + "\n\n");
            }
        } else if (choice == 1) {
            for (int i = 0; i < noteFolder.getFolder().size(); i++) {
                NoteCollection collection = noteFolder.getFolder().get(i);
                textArea.append("collection " + i + ": " + collection.getTitle() + "\n");
            }
        }
    }

    // EFFECTS: updates the stats panel to reflect the current state of the player's
    // attributes
    private void updateStatsPanel() {
        statsPanel.removeAll();
        if (gameLoop.player != null) {
            addStatLabel("name: " + gameLoop.player.getName());
            addStatLabel("energy: " + gameLoop.player.getEnergy());
            addStatLabel("grade: " + gameLoop.player.getGrade());
            addStatLabel("rank: " + gameLoop.player.getRankName(gameLoop.player.getRank()));
            addStatLabel("health: " + gameLoop.player.getHealth());
            addStatLabel("charisma: " + gameLoop.player.getCharisma());
            addStatLabel("hygiene: " + gameLoop.player.getHygiene());
            addStatLabel("intelligence: " + gameLoop.player.getIntelligence());
            addStatLabel("win rate: " + gameLoop.player.getWinRate());
            addStatLabel("day: " + gameLoop.day);
        }
        statsPanel.revalidate();
        statsPanel.repaint();
    }

    // EFFECTS: checks if the player's energy is depleted, and triggers sleep if
    // necessary
    private void checkEnergy() {
        if (gameLoop.player.getEnergy() <= 0) {
            textArea.append("\nyou're too tired! you need to sleep.");
            gameLoop.triggerSleep();
            gameLoop.day++;
            startDay();
        }
    }

    // EFFECTS: adds a new choice button to the choices panel, allowing user to make
    // a selection
    private void addChoiceButton(String text, ActionListener action) {
        JButton button = new JButton(text);
        button.addActionListener(action); // action listener: responds to user action
        choicesPanel.add(button);
        choicesPanel.revalidate();
    }

    // EFFECTS: adds a new stat label to the stats panel, displaying a player's
    // attribute
    private void addStatLabel(String text) {
        JLabel label = new JLabel(text);
        label.setBorder(BorderFactory.createLineBorder(Color.BLACK)); // creates a stat label border
        statsPanel.add(label);
    }

    // EFFECTS: clears all the choice buttons from the choices panel
    private void clearChoices() {
        choicesPanel.removeAll();
        choicesPanel.revalidate();
        choicesPanel.repaint();
    }

    // EFFECTS: displays an error message in a dialog box
    private void showError(String message) {
        JOptionPane.showMessageDialog(mainFrame, message, "error", JOptionPane.ERROR_MESSAGE);
    }

    // EFFECTS: saves the current game state to a file
    private void saveGame() {
        gameLoop.save();
        JOptionPane.showMessageDialog(mainFrame, "game saved successfully!");
    }

    // EFFECTS: loads the previously saved game state
    private void loadGame() {
        gameLoop.load();
        updateStatsPanel();
        startDay();
    }


}

package ui;

import javax.swing.*;
import model.Player;
import model.Note;
import model.NoteCollection;
import model.NoteFolder;
import java.awt.*;
import java.awt.event.ActionListener;

public class GameGUI extends JFrame {
    private GameLoop gameLoop;
    private JFrame mainFrame;
    private JTextArea textArea;
    private JPanel choicesPanel;
    private JPanel statsPanel;
    private NoteFolder noteFolder; 

    // EFFECTS: constructs a gameGUI using a gameLoop
    public GameGUI(GameLoop gameLoop) {
        this.gameLoop = gameLoop;
        this.noteFolder = new NoteFolder(); 
        initializeGUI();
    }

    // EFFECTS: initializes the main game GUI, sets up the story area, choices panel,
    //          and stats panel, and displays the main menu
    private void initializeGUI() {
        mainFrame = new JFrame("ranked or rated");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(1200, 600);
        mainFrame.setLayout(new BorderLayout());

        // story display area
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(textArea);
        mainFrame.add(scrollPane, BorderLayout.CENTER);

        // choices panel
        choicesPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        JScrollPane choicesScroll = new JScrollPane(choicesPanel);
        choicesScroll.setPreferredSize(new Dimension(800, 150));
        mainFrame.add(choicesScroll, BorderLayout.SOUTH);

        // stats panel
        statsPanel = new JPanel(new GridLayout(1, 5, 10, 10));
        updateStatsPanel();
        mainFrame.add(statsPanel, BorderLayout.NORTH);

        showMainMenu();
        mainFrame.setVisible(true);
    }

    // EFFECTS: displays the main menu with options for a new game, loading a game, or exiting
    private void showMainMenu() {
        clearChoices();
        textArea.setText("welcome!\n");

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
                startDay();
            }
        } catch (Exception ex) {
            showError("error starting new game: " + ex.getMessage());
        }
    }

    // EFFECTS: starts the game for the new day
    private void startDay() {
        clearChoices();
        updateStatsPanel();
        
        textArea.append("\nday " + gameLoop.day);
        
        addChoiceButton("go to class", e -> performAction(1));
        addChoiceButton("study", e -> performAction(2));
        addChoiceButton("socialize", e -> performAction(3));
        addChoiceButton("manage notes", e -> showNotesMenu());
        addChoiceButton("save game", e -> saveGame());
        addChoiceButton("load game", e -> loadGame());
    }

    // EFFECTS: performs the selected action based on the user's choice, updates stats, and checks energy
    private void performAction(int choice) {
        try {
            gameLoop.action(choice);
            updateStatsPanel();
            checkEnergy();
        } catch (Exception ex) {
            showError("error performing action: " + ex.getMessage());
        }
    }

    // EFFECTS: displays the notes menu, allowing the user to view, add, or manage notes
    private void showNotesMenu() {
        clearChoices();
        textArea.append("\nwhat would you like to do?\n");

        addChoiceButton("view notes", e -> displayNote(2)); 
        addChoiceButton("add note", e -> addNote());
        addChoiceButton("add collection", e -> addCollection());
        addChoiceButton("back", e -> startDay());
    }

    // EFFECTS: adds a new note to the specified collection within the note folder
    //          prompts user for title, content, and collection index
    private void addNote() {
        String title = JOptionPane.showInputDialog(mainFrame, "enter note title:");
        String content = JOptionPane.showInputDialog(mainFrame, "enter note content:");
        if (title != null && content != null) {
            int collectionIndex = Integer.parseInt(JOptionPane.showInputDialog(mainFrame, "enter collection index:"));
            noteFolder.getFolder().get(collectionIndex).addNote(title, content);
        }
    }

    // EFFECTS: adds a new collection to the note folder
    //          prompts user for collection title
    private void addCollection() {
        String collectionTitle = JOptionPane.showInputDialog(mainFrame, "enter collection title:");
        if (collectionTitle != null) {
            noteFolder.addCollection(collectionTitle);
            JOptionPane.showMessageDialog(mainFrame, "new collection added!");
        }
    }

    // EFFECTS: displays notes or collections based on user choice 
    private void displayNote(int choice) {
        //textArea.append("\ndisplaying Notes:\n");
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

    // EFFECTS: updates the stats panel to reflect the current state of the player's attributes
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

    // EFFECTS: checks if the player's energy is depleted, and triggers sleep if necessary
    private void checkEnergy() {
        if (gameLoop.player.getEnergy() <= 0) {
            textArea.append("\nyou're too tired! you need to sleep.");
            gameLoop.triggerSleep();
            gameLoop.day++;
            startDay();
        }
    }

    // EFFECTS: adds a new choice button to the choices panel, allowing user to make a selection
    private void addChoiceButton(String text, ActionListener action) {
        JButton button = new JButton(text);
        button.addActionListener(action);
        choicesPanel.add(button);
        choicesPanel.revalidate();
    }

    // EFFECTS: adds a new stat label to the stats panel, displaying a player's attribute
    private void addStatLabel(String text) {
        JLabel label = new JLabel(text);
        label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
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

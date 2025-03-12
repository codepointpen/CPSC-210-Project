package ui;

import javax.swing.SwingUtilities;

// Main is what initiates all the code, responsible for initializing the game loop. 
public class MainGUI {

    // EFFECTS: runs the game
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GameGUI(new GameLoop()));
    }
}

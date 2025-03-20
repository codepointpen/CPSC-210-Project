package ui;

import javax.swing.SwingUtilities;

// Main is what initiates all the code, responsible for initializing the game loop. 
public class MainGUI {

    // EFFECTS: runs the game
    public static void main(String[] args) {
        GameLoop gameLoop = new GameLoop();  
        GameGUI gameGUI = new GameGUI(gameLoop);  
        
        // make sure the game window opens safely
        SwingUtilities.invokeLater(() -> gameGUI.setVisible(true)); // makes the menu visible
    }
}

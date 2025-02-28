package ui;

import java.util.Random;

import model.GameState;
import model.Player;

// Main is what initiates all the code, responsible for initializing the game loop. 
public class Main {

    // EFFECTS: runs the game
    public static void main(String[] args) throws Exception {
        GameLoop gameLoop = new GameLoop();
        Random random = new Random();
        Player player;
        gameLoop.initializeCharacters(random);

        String name = gameLoop.intro(); // gets player name from intro
        player = new Player(name);
        gameLoop = new GameLoop(player);

        gameLoop.startGame();
    }

}

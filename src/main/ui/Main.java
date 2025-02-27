package ui;

import java.util.Random;
import model.Player;

// Main is what initiates all the code, responsible for initializing the game loop. 
public class Main {

    static GameLoop gameLoop = new GameLoop();

    // EFFECTS: runs the game
    public static void main(String[] args) throws Exception {
        gameLoop.setUp();
        Random random = new Random();
        Player player;
        gameLoop.initializeCharacters(random);

        String name = gameLoop.intro(); // gets player name from intro
        player = new Player(name);

        gameLoop.startGame(player);
    }

}

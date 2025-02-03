package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlayerTest {

    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player();
    }

    @Test
    void testConstructor() {
        assertEquals(Player.INITIAL_ENERGY, player.getEnergy());
        assertEquals(Player.INITIAL_GRADE, player.getGrade());
        assertEquals(Player.INITIAL_RANK, player.getRank());
        assertEquals(Player.INITIAL_KINDNESS, player.getKindness());
        assertEquals(Player.INITIAL_INTIMIDATION, player.getIntimidation());
        assertEquals(Player.INITIAL_HEALTH, player.getHealth());
        assertEquals(Player.INITIAL_CHARISMA, player.getCharisma());
        assertEquals(Player.INITIAL_HYGIENE, player.getHygiene());
        assertEquals(Player.INITIAL_INTELLIGENCE, player.getIntelligence());
        assertEquals(Player.INITIAL_HEALTH_MODIFIER, player.getHealthMod());
        assertEquals(Player.INITIAL_CHARISMA_MODIFIER, player.getCharismaMod());
        assertEquals(Player.INITIAL_INTELLIGENCE_MODIFIER, player.getIntelligenceMod());
        assertEquals(Player.INITIAL_WIN_RATE_MODIFIER, player.getWinRateMod());
    }

    @Test
    void testSettersAndGetters() {

        player.setEnergy(0);
        assertEquals(0, player.getEnergy());
        player.setEnergy(50);
        assertEquals(50, player.getEnergy());
        player.setEnergy(100);
        assertEquals(100, player.getEnergy());

        player.setGrade(0);
        assertEquals(0, player.getGrade());
        player.setGrade(70);
        assertEquals(70, player.getGrade());
        player.setGrade(100);
        assertEquals(100, player.getGrade());

        player.setRank(0);
        assertEquals(0, player.getRank());
        player.setRank(70);
        assertEquals(70, player.getRank());
        player.setRank(100);
        assertEquals(100, player.getRank());

        player.setHealth(0);
        assertEquals(0, player.getHealth());
        player.setHealth(50);
        assertEquals(50, player.getHealth());
        player.setHealth(100);
        assertEquals(100, player.getHealth());

        player.setCharisma(0);
        assertEquals(0, player.getCharisma());
        player.setCharisma(50);
        assertEquals(50, player.getCharisma());
        player.setCharisma(100);
        assertEquals(100, player.getCharisma());

        player.setHygiene(0);
        assertEquals(0, player.getHygiene());
        player.setHygiene(50);
        assertEquals(50, player.getHygiene());
        player.setHygiene(100);
        assertEquals(100, player.getHygiene());

        player.setIntelligence(0);
        assertEquals(0, player.getIntelligence());
        player.setIntelligence(50);
        assertEquals(50, player.getIntelligence());
        player.setIntelligence(100);
        assertEquals(100, player.getIntelligence());

        player.setHealthMod(1);
        assertEquals(1, player.getHealthMod());
        player.setHealthMod(1.5);
        assertEquals(1.5, player.getHealthMod());
        player.setHealthMod(2);
        assertEquals(2, player.getHealthMod());

        player.setCharismaMod(1);
        assertEquals(1, player.getCharismaMod());
        player.setCharismaMod(1.5);
        assertEquals(1.5, player.getCharismaMod());
        player.setCharismaMod(2);
        assertEquals(2, player.getCharismaMod());

        player.setIntelligenceMod(1);
        assertEquals(1, player.getIntelligenceMod());
        player.setIntelligenceMod(1.5);
        assertEquals(1.5, player.getIntelligenceMod());
        player.setIntelligenceMod(2);
        assertEquals(2, player.getIntelligenceMod());

        player.setWinRateMod(1);
        assertEquals(1, player.getWinRateMod());
        player.setWinRateMod(1.5);
        assertEquals(1.5, player.getWinRateMod());
        player.setWinRateMod(2);
        assertEquals(2, player.getWinRateMod());
    }

    @Test
    void testStudy() {
        player.study();
        assertEquals((Player.INITIAL_INTELLIGENCE * Player.INITIAL_INTELLIGENCE_MODIFIER)/1, player.getIntelligence());
        player.setIntelligence(100);
        player.study();
        assertEquals(100, player.getIntelligence());
    }

    @Test
    void testGame() {
        int initialRank = player.getRank();
        player.game();
        assertTrue(player.getRank() >= initialRank);
        player.setWinRate(1);
        player.game();
        assertEquals(initialRank, player.getRank());
    }

    @Test
    void testSocialize() {
        player.socialize();
        assertEquals((Player.INITIAL_CHARISMA * Player.INITIAL_CHARISMA_MODIFIER)/1, player.getCharisma());
        player.setCharisma(100);
        player.socialize();
        assertEquals(100, player.getCharisma());
    }

    @Test
    void testShower() {
        player.shower();
        assertEquals(Player.INITIAL_HYGIENE + 20, player.getHygiene());
        player.setHygiene(90);
        player.shower();
        assertEquals(100, player.getHygiene());
    }

    @Test
    void testExercise() {
        player.excercise();
        assertEquals((Player.INITIAL_HEALTH * Player.INITIAL_HEALTH_MODIFIER)/1, player.getHealth());
        player.setHealth(100);
        player.excercise();
        assertEquals(100, player.getHealth());
    }

    @Test
    void testSleep() {
        player.setEnergy(50);
        player.sleep();
        assertEquals(Player.INITIAL_ENERGY, player.getEnergy());
    }
}

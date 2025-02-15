package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// tests for Player class
public class PlayerTest {

    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player("John");
    }

    @Test
    void testConstructor() {
        assertEquals("John", player.getName());
        assertEquals(Player.INITIAL_ENERGY, player.getEnergy());
        assertEquals(Player.INITIAL_GRADE, player.getGrade());
        assertEquals(Player.INITIAL_RANK, player.getRank());
        assertEquals(Player.INITIAL_KINDNESS, player.getKindness());
        assertEquals(Player.INITIAL_INTIMIDATION, player.getIntimidation());
        assertEquals(Player.INITIAL_HEALTH, player.getHealth());
        assertEquals(Player.INITIAL_CHARISMA, player.getCharisma());
        assertEquals(Player.INITIAL_HYGIENE, player.getHygiene());
        assertEquals(Player.INITIAL_INTELLIGENCE, player.getIntelligence());
        assertEquals(Player.INITIAL_WIN_RATE, player.getWinRate());
        assertEquals(Player.INITIAL_HEALTH_MODIFIER, player.getHealthMod());
        assertEquals(Player.INITIAL_CHARISMA_MODIFIER, player.getCharismaMod());
        assertEquals(Player.INITIAL_INTELLIGENCE_MODIFIER, player.getIntelligenceMod());
        assertEquals(Player.INITIAL_WIN_RATE_MODIFIER, player.getWinRateMod());
    }

    @Test
    void testEnergy() {

        player.setEnergy(0);
        assertEquals(0, player.getEnergy());
        player.setEnergy(50);
        assertEquals(50, player.getEnergy());
        player.setEnergy(100);
        assertEquals(100, player.getEnergy());

    }
    
    @Test
    void testGrade() {

        player.setGrade(0);
        assertEquals(0, player.getGrade());
        player.setGrade(70);
        assertEquals(70, player.getGrade());
        player.setGrade(100);
        assertEquals(100, player.getGrade());

    }

    @Test
    void testRank() {

        player.setRank(0);
        assertEquals(0, player.getRank());
        player.setRank(70);
        assertEquals(70, player.getRank());
        player.setRank(100);
        assertEquals(100, player.getRank());

        player.setWinRate(0);
        assertEquals(0, player.getWinRate());
        player.setWinRate(0.5);
        assertEquals(0.5, player.getWinRate());
        player.setWinRate(1);
        assertEquals(1, player.getWinRate());

        player.setWinRateMod(1);
        assertEquals(1, player.getWinRateMod());
        player.setWinRateMod(1.5);
        assertEquals(1.5, player.getWinRateMod());
        player.setWinRateMod(2);
        assertEquals(2, player.getWinRateMod());

    }

    @Test
    void testHealth() {

        player.setHealth(0);
        assertEquals(0, player.getHealth());
        player.setHealth(50);
        assertEquals(50, player.getHealth());
        player.setHealth(100);
        assertEquals(100, player.getHealth());

        player.setHealthMod(1);
        assertEquals(1, player.getHealthMod());
        player.setHealthMod(1.5);
        assertEquals(1.5, player.getHealthMod());
        player.setHealthMod(2);
        assertEquals(2, player.getHealthMod());

    }

    @Test
    void testCharisma() {

        player.setCharisma(0);
        assertEquals(0, player.getCharisma());
        player.setCharisma(50);
        assertEquals(50, player.getCharisma());
        player.setCharisma(100);
        assertEquals(100, player.getCharisma());

        player.setCharismaMod(1);
        assertEquals(1, player.getCharismaMod());
        player.setCharismaMod(1.5);
        assertEquals(1.5, player.getCharismaMod());
        player.setCharismaMod(2);
        assertEquals(2, player.getCharismaMod());

    }

    @Test
    void testHygiene() {

        player.setHygiene(0);
        assertEquals(0, player.getHygiene());
        player.setHygiene(50);
        assertEquals(50, player.getHygiene());
        player.setHygiene(100);
        assertEquals(100, player.getHygiene());

    }

    @Test
    void testIntimidation() {

        player.setIntimidation(0);
        assertEquals(0, player.getIntimidation());
        player.setIntimidation(50);
        assertEquals(50, player.getIntimidation());
        player.setIntimidation(100);
        assertEquals(100, player.getIntimidation());

    }

    @Test
    void testKindness() {

        player.setKindness(0);
        assertEquals(0, player.getKindness());
        player.setKindness(50);
        assertEquals(50, player.getKindness());
        player.setKindness(100);
        assertEquals(100, player.getKindness());

    }

    @Test
    void testIntelligence() {

        player.setIntelligence(0);
        assertEquals(0, player.getIntelligence());
        player.setIntelligence(50);
        assertEquals(50, player.getIntelligence());
        player.setIntelligence(100);
        assertEquals(100, player.getIntelligence());

        player.setIntelligenceMod(1);
        assertEquals(1, player.getIntelligenceMod());
        player.setIntelligenceMod(1.5);
        assertEquals(1.5, player.getIntelligenceMod());
        player.setIntelligenceMod(2);
        assertEquals(2, player.getIntelligenceMod());

    }
    

    @Test
    void testGetRankNameLow() {
        player.setRank(0);
        assertEquals("Stone", player.getRankName(player.getRank()));
        player.setRank(50);
        assertEquals("Stone", player.getRankName(player.getRank()));
        player.setRank(99);
        assertEquals("Stone", player.getRankName(player.getRank()));

        player.setRank(100);
        assertEquals("Ember", player.getRankName(player.getRank()));
        player.setRank(150);
        assertEquals("Ember", player.getRankName(player.getRank()));
        player.setRank(199);
        assertEquals("Ember", player.getRankName(player.getRank()));

        player.setRank(200);
        assertEquals("Sapphire", player.getRankName(player.getRank()));
        player.setRank(250);
        assertEquals("Sapphire", player.getRankName(player.getRank()));
        player.setRank(299);
        assertEquals("Sapphire", player.getRankName(player.getRank()));

    }

    @Test
    void testGetRankMed() {
        
        player.setRank(300);
        assertEquals("Crimson", player.getRankName(player.getRank()));
        player.setRank(350);
        assertEquals("Crimson", player.getRankName(player.getRank()));
        player.setRank(399);
        assertEquals("Crimson", player.getRankName(player.getRank()));

        player.setRank(400);
        assertEquals("Obsidian", player.getRankName(player.getRank()));
        player.setRank(450);
        assertEquals("Obsidian", player.getRankName(player.getRank()));
        player.setRank(499);
        assertEquals("Obsidian", player.getRankName(player.getRank()));

        player.setRank(500);
        assertEquals("Titan", player.getRankName(player.getRank()));
        player.setRank(550);
        assertEquals("Titan", player.getRankName(player.getRank()));
        player.setRank(599);
        assertEquals("Titan", player.getRankName(player.getRank()));

    }

    @Test
    void testGetRankNameHigh() {

        player.setRank(600);
        assertEquals("Celestial", player.getRankName(player.getRank()));
        player.setRank(650);
        assertEquals("Celestial", player.getRankName(player.getRank()));
        player.setRank(699);
        assertEquals("Celestial", player.getRankName(player.getRank()));

        player.setRank(700);
        assertEquals("Mythic", player.getRankName(player.getRank()));
        player.setRank(750);
        assertEquals("Mythic", player.getRankName(player.getRank()));
        player.setRank(799);
        assertEquals("Mythic", player.getRankName(player.getRank()));

        player.setRank(800);
        assertEquals("Ethereal", player.getRankName(player.getRank()));
    }

    @Test
    void testStudy() {
        player.study();
        assertEquals((Player.INITIAL_INTELLIGENCE * Player.INITIAL_INTELLIGENCE_MODIFIER) / 1,
                player.getIntelligence());
        player.setIntelligence(100);
        player.study();
        assertEquals(100, player.getIntelligence());
        player.setIntelligence(97);
        player.study();
        assertEquals(100, player.getIntelligence());
    }

    @Test
    void testGame() {
        player.setWinRate(0.5);
        player.setRank(300);
        player.game();
        assertEquals(0.5 * player.getWinRateMod(), player.getWinRate());
        assertEquals(Player.INITIAL_ENERGY - 20, player.getEnergy());
        assertTrue(player.getRank() >= 270 && player.getRank() <= 330); // Ensures rank changes within expected range

        player.setWinRate(1);
        player.setRank(500);
        player.game();
        assertEquals(1, player.getWinRate());
        assertTrue(player.getRank() >= 470 && player.getRank() <= 530);

    }

    @Test
    void testSocialize() {
        player.socialize();
        assertEquals((Player.INITIAL_CHARISMA * Player.INITIAL_CHARISMA_MODIFIER) / 1, player.getCharisma());
        player.setCharisma(100);
        player.socialize();
        assertEquals(100, player.getCharisma());
        player.setCharisma(97);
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
        player.setHygiene(85);
        player.shower();
        assertEquals(100, player.getHygiene());
        player.setHygiene(100);
        player.shower();
        assertEquals(100, player.getHygiene());
    }

    @Test
    void testExercise() {
        player.exercise();
        assertEquals((Player.INITIAL_HEALTH * Player.INITIAL_HEALTH_MODIFIER) / 1, player.getHealth());
        player.setHealth(100);
        player.exercise();
        assertEquals(100, player.getHealth());
        player.setHealth(97);
        player.exercise();
        assertEquals(100, player.getHealth());
    }

    @Test
    void testSleep() {
        player.setEnergy(50);
        player.sleep();
        assertEquals(Player.INITIAL_ENERGY, player.getEnergy());
    }
}

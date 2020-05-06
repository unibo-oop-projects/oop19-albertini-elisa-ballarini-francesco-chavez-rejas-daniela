package testLevel;

import static org.junit.Assert.assertEquals;

import level.Levels;

/**
 * This class tests methods of class Levels.
 */
public class TestLevel {

    /**
     * This test tests the speed associated to each level.
     */
    @org.junit.Test
    public void testLevelSpeed() {
        assertEquals(Levels.LEVEL_1.getSpeed(), 1000);
        assertEquals(Levels.LEVEL_2.getSpeed(), 900);
        assertEquals(Levels.LEVEL_3.getSpeed(), 800);
        assertEquals(Levels.LEVEL_4.getSpeed(), 700);
        assertEquals(Levels.LEVEL_5.getSpeed(), 600);
        assertEquals(Levels.LEVEL_6.getSpeed(), 550);
        assertEquals(Levels.LEVEL_7.getSpeed(), 500);
        assertEquals(Levels.LEVEL_8.getSpeed(), 450);
        assertEquals(Levels.LEVEL_9.getSpeed(), 400);
        assertEquals(Levels.LEVEL_10.getSpeed(), 350);

    }

    /**
     * This test tests the method getNextLevel. In particular the fact that the next
     * level of Level_10 is Level_10
     */
    @org.junit.Test
    public void testNextLevel() {
        assertEquals(Levels.LEVEL_1.getNextLevel(), Levels.LEVEL_2);
        assertEquals(Levels.LEVEL_2.getNextLevel(), Levels.LEVEL_3);
        assertEquals(Levels.LEVEL_3.getNextLevel(), Levels.LEVEL_4);
        assertEquals(Levels.LEVEL_4.getNextLevel(), Levels.LEVEL_5);
        assertEquals(Levels.LEVEL_5.getNextLevel(), Levels.LEVEL_6);
        assertEquals(Levels.LEVEL_6.getNextLevel(), Levels.LEVEL_7);
        assertEquals(Levels.LEVEL_7.getNextLevel(), Levels.LEVEL_8);
        assertEquals(Levels.LEVEL_8.getNextLevel(), Levels.LEVEL_9);
        assertEquals(Levels.LEVEL_9.getNextLevel(), Levels.LEVEL_10);
        assertEquals(Levels.LEVEL_10.getNextLevel(), Levels.LEVEL_10);
        assertEquals(Levels.LEVEL_10.getNextLevel(), Levels.LEVEL_10);
    }
}

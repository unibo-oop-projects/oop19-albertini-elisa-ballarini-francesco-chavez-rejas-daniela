package gamelogic;

import level.Levels;

public interface Score {

    void addPoints(int combo);

    /**
     * @return the current level
     */
    Levels getLevel();

    /**
     * @return the current score
     */
    int getScore();

}

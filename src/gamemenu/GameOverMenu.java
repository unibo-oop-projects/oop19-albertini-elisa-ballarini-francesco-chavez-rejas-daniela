package gamemenu;

public interface GameOverMenu extends Menu {
    /**
     * Activates the GameOverMenu
     * 
     * @param score (integer of the score of the game) 
     */
    void activate(final int score);
}

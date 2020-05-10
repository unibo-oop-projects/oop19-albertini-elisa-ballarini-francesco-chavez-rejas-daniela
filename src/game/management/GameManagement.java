package game.management;

/**
 * This class models the game management such as the change of speed, the place
 * of a piece, game over and the elimination of a row. It also create the Timer
 * of the game and has the methods to control the game (start, stop and resume).
 */
public interface GameManagement {
    /**
     * Start the timer.
     */
    void startPlay();

    /**
     * Stop the timer.
     */
    void stopPlay();

    /**
     * Resume the game (restart the timer).
     */
    void resumePlay();

    /**
     * Define the management of a game over.
     */
    void gameOver();

    /**
     * Define the management of speed change.
     */
    void speedChange();

    /**
     * Define the management of the elimination of rows.
     */
    void eliminationRow();

    /**
     * Define the management of a placed piece.
     */
    void placePiece();
}

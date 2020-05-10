package gamemanagement;

/**
 * This class models the game management of some particular events such as the change of speed, the place
 * of a piece, game over and the elimination of a row. It also create the Timer
 * and has the methods to control the game (start, stop and resume).
 */
public interface GameManagement {
    /**
     * Starts the timer.
     */
    void startPlay();

    /**
     * Stops the timer.
     */
    void stopPlay();

    /**
     * Resumes the game (restart the timer).
     */
    void resumePlay();

    /**
     * Defines the management of a game over.
     */
    void gameOver();

    /**
     * Defines the management of speed change.
     */
    void speedChange();

    /**
     * Defines the management of the elimination of rows.
     */
    void eliminationRow();

    /**
     * Defines the management of a placed piece.
     */
    void placePiece();
}

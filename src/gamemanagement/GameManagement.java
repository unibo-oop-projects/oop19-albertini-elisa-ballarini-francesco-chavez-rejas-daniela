package gamemanagement;

/**
 * This class models the death of the piece and initialization of piece and
 * playground.
 */
public interface GameManagement {
    /**
     * This method starts the timer.
     */
    void startPlay();

    /**
     * This method stops the timer.
     */
    void stopPlay();

    /**
     * This method resume the timer.
     */
    void resumePlay();

    /**
     * This method define the management of a game over.
     */
    void gameOver();

    /**
     * This method define the management of speed change.
     */
    void speedChange();

    /**
     * This method define the management of the elimination of a row.
     */
    void eliminationRow();

    /**
     * This method define the management of a placed piece.
     */
    void placePiece();
}

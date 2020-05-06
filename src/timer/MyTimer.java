package timer;

/**
 * This class models the "life" of a piece. It uses a Swing timer to move the
 * piece.
 */
public interface MyTimer {

    /**
     * This method initializes the timer and starts it.
     */
    void start();

    /**
     * This method stops the timer.
     */
    void stop();

    /**
     * This method restarts the timer.
     */
    void restart();

    /**
     * This methods sets the delay of the timer.
     * 
     * @param newSpeed
     * New delay of the timer.
     */
    void setSpeed(int newSpeed);
}

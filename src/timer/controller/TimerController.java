package timer.controller;

/**
 * This class models the timer that manage the play. It uses a Swing timer to
 * move the piece to have no problem with the GUI.
 */
public interface TimerController {

    /**
     * Initializes the timer and starts it.
     */
    void start();

    /**
     * Stops the timer.
     */
    void stop();

    /**
     * Restarts the timer.
     */
    void restart();

    /**
     * Sets the delay of the timer.
     * 
     * @param newSpeed New delay of the timer.
     */
    void setSpeed(int newSpeed);
}

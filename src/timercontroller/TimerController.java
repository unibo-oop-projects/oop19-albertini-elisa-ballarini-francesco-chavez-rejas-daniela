package timercontroller;

/**
 * This class is the controller of the timer. It defines the mechanics of the
 * game in relationship with the time and the view. It has the main methods to
 * control the game and change its speed.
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

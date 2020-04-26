package timer;

/**
 * This class models the "life" of a piece. It uses a Swing timer to move the
 * piece.
 * 
 * @author Elisa Albertini
 *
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
	 * this method initializes the playground and the play
	 */
	// void initPlayGroundAndPlay();

	/**
	 * This methods sets the delay of the timer.
	 * 
	 * @param newSpeed: new delay of the timer.
	 */
	void setSpeed(final int newSpeed);
}

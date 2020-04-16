package timer;

/**
 * this interface models the default comportament of the pieces in the
 * playground.
 * 
 * @author Elisa Albertini
 *
 */
public interface MyTimer {

	/**
	 * this method initializes the timer and start it
	 */
	void start();
	
	/**
	 * this method stop the timer
	 */
	void stop();
	
	/**
	 * this method restart the timer
	 */
	void restart();
	
	/**
	 * this method initializes the playground and the play
	 */
	void initPlayGroundAndPlay();
}

package timer;

/**
 * this interface models the default comportament of the pieces in the
 * playground.
 * 
 * @author Elisa Albertini
 *
 */
public interface TimerManager {

	/**
	 * this method start the loop of pieces.
	 */
	void startPlay();
	
	/**
	 * this method stops the loop of pieces.
	 */
	void stopPlay();
	
	/**
	 * this method restarts the loop of pieces.
	 */
	void restartPlay();
}

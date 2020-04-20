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

	/**
	 * This method handle the death of a piece.
	 * 
	 * @param stop that define the kind of gestion the timer needs.
	 * 
	 */
	void timerDeathAndCreation(final int stop);

	/**
	 * This method initialize everything is needed to start a new piece
	 */
	void initPlayGroundAndPlay();

	/**
	 * this method
	 * 
	 * @return DEAD_SPEED
	 */
	int getDEAD_SPEED();

	/**
	 * this method
	 * 
	 * @return DEAD_PLACE
	 */
	int getDEAD_PLACE();

	/**
	 * this method
	 * 
	 * @return DEAD_HOLD
	 */
	int getDEAD_HOLD();
}

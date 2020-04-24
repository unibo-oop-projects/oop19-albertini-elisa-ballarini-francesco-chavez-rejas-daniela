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
	 * Kind of "death" of a piece
	 */
	final static int DEAD_SPEED = 1;
	final static int DEAD_PLACE = 2;
	final static int DEAD_HOLD = 3;
	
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
}

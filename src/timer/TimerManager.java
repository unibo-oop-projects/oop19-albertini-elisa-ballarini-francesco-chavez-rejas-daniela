package timer;

/**
 * This class models the death of the piece and initialization of piece and playground.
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
	 * This method starts the loop of pieces.
	 */
	void startPlay();

	/**
	 * This method stops the loop of pieces.
	 */
	void stopPlay();

	/**
	 * This method restarts the loop of pieces.
	 */
	void restartPlay();

	/**
	 * This method handles the death of a piece.
	 * 
	 * @param stop. It defines the kind of management the timer needs.
	 * 
	 */
	void timerDeathAndCreation(final int stop);

	/**
	 * This method initializes everything is needed to start a new piece
	 */
	void initPlayGroundAndPlay();
}

package timer;

/**
 * This class models the death of the piece and initialization of piece and
 * playground.
 */
public interface TimerManager {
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
	 * This method creates a thread of type MyThread and runs it.
	 */
	void init();

	/**
	 * This method
	 * 
	 * @return myTimer.
	 */
	MyTimer getTimer();
}

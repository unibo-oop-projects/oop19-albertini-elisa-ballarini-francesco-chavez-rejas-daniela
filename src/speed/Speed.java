package speed;

/**
 * This interface models an object of type "Speed" meant to manage the quantity
 * of milliseconds the piece must wait before going down on the playground. In
 * the case of "instant positioning" the object has a different implementation:
 * it uses Movement.dropDown to lower the piece until it can be made. This
 * implementation eliminates the delay that would be caused by a timer delay of
 * 0 milliseconds.
 */
public interface Speed {

	/**
	 * This static variables is used to set pause when the player choses
	 * "accelerated speed".
	 */
	final static int ACCELERATED_SPEED = 200;

	/**
	 * This method initializes currentPause with the speed associeted to te current level.
	 */
	void setSpeedToCurrentLevelSpeed();

	/**
	 * This method
	 * 
	 * @return currentPause, the quantity of milliseconds to sleep before the piece
	 *         had to go down.
	 */
	int getPause();

	/**
	 * This methods sets the quantity of milliseconds equal to ACCELERATED_SPEED.
	 */
	void acceleratedSpeed();

	/**
	 * This methods lower the piece until it could.
	 */
	void istantPositioning();
}

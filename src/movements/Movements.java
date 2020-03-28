package movements;

/**
 * @author Elisa Albertini This interface models the various movements of the
 *         pieces (regardless of which pieces it is) without operating on the
 *         specific coordinates of the pieces.
 */
public interface Movements {

	/**
	 * it rotates the piece clockwise
	 */
	void rotateClockwise();

	/**
	 * it rotates counterclockwise
	 */
	void rotateCounterclockwise();

	/**
	 * it add -1 to the left of the piece
	 */
	void moveLeft();

	/**
	 * It add +1 to the left of the piece
	 */
	void moveRight();

	/**
	 * It adds +1 to the top of the piece
	 * 
	 * @return true if the operation is successful, else it returns false.
	 */
	boolean dropDown();

}

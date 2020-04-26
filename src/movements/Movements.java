package movements;

/**
 * This class implements all the methods to move safety all the kind of pieces
 * (the classic ones and the custom ones).
 * 
 * @author Elisa Albertini
 */
public interface Movements {

	/**
	 * This method rotates the piece clockwise.
	 */
	void rotateClockwise();

	/**
	 * This method rotates the piece counterclockwise.
	 */
	void rotateCounterclockwise();

	/**
	 * This method shifts left the piece.
	 */
	void moveLeft();

	/**
	 * This method shifts right the piece.
	 */
	void moveRight();

	/**
	 * This method drop down the piece.
	 * 
	 * @return true, if the operation is successful otherwise it returns false.
	 */
	boolean dropDown();
}

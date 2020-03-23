package movements;

import java.util.*;

import pair.*;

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
	 */
	void dropDown();

	/**
	 * @return the set of coordinates of the piece
	 */
	Set<Pair<Integer, Integer>> getCoordinates();

	/**
	 * @return the left of the piece
	 */
	int getLeft();

	/**
	 * @return the top of the piece
	 */
	int getTop();

}

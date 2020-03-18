package movements;

import java.util.*;

import pair.*;

/**
 * @author Elisa Albertini
 * 
 * This interface models the various movements of the pieces (regardless of
 * which pieces it is). This methods operate directly on the coordinates of the
 * pieces.
 */
public interface SimpleMovements {

	/**
	 * @param set         of the coordinates of the piece
	 * @param isClockwise (it specifies in which sense the piece has to rotate)
	 * @return set of the coordinates of the piece rotated (or better the new
	 *         coordinates of the rotated piece)
	 * @throws IllegalArgumentException if the set of coordinates passed as argument
	 *                                  is empty or null
	 */
	Set<Pair<Integer, Integer>> rotate(Set<Pair<Integer, Integer>> coordinates, boolean isClockwise);

	/**
	 * @param set       of the coordinates of the piece
	 * @param direction (it specifies in which direction the piece has to translate)
	 * @return set of the coordinates of the piece translated (or better the new
	 *         coordinates of the translated piece)
	 * @throws IllegalArgumentException if the set of coordinates passed as argument
	 *                                  is empty or null
	 */
	Set<Pair<Integer, Integer>> move(Set<Pair<Integer, Integer>> coordinates, int direction);

	/**
	 * @param set of the coordinates of the piece
	 * @return set of the coordinates of the piece lowered (or better the new
	 *         coordinates of the lowered piece)
	 * @throws IllegalArgumentException if the set of coordinates passed as argument
	 *                                  is empty or null
	 */
	Set<Pair<Integer, Integer>> lower(Set<Pair<Integer, Integer>> coordinates);
}

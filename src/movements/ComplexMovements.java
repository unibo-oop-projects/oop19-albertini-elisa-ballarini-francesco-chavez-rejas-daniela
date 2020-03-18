package movements;

import java.util.*;

import pair.*;

/**
 * @author Elisa Albertini
 * This interface models the various movements of the pieces (regardless of
 * which pieces it is) without operating on the specific coordinates of the
 * pieces.
 */
public interface ComplexMovements {

	/**
	 * @param set of the coordinates of the piece
	 * @return set of the coordinates of the piece rotated clockwise
	 */
	Set<Pair<Integer, Integer>> rotateClockwise(Set<Pair<Integer, Integer>> coordinates);

	/**
	 * @param set of the coordinates of the piece
	 * @return set of the coordinates of the piece rotated counterclockwise
	 */
	Set<Pair<Integer, Integer>> rotateCounterclockwise(Set<Pair<Integer, Integer>> coordinates);

	/**
	 * @param set of the coordinates of the piece
	 * @return set of the coordinates of the piece translated of one "position" to
	 *         the left
	 */
	Set<Pair<Integer, Integer>> moveLeft(Set<Pair<Integer, Integer>> coordinates);

	/**
	 * @param set of the coordinates of the piece
	 * @return set of the coordinates of the piece translated of one "position" to
	 *         the right
	 */
	Set<Pair<Integer, Integer>> moveRight(Set<Pair<Integer, Integer>> coordinates);

	/**
	 * @param set of the coordinates of the piece
	 * @return set of the coordinates of the piece lowered of one "position"
	 */
	Set<Pair<Integer, Integer>> moveDown(Set<Pair<Integer, Integer>> coordinates);

}
/**
 * TODO -controllo collisione -controllo bordi -controllare commenti
 * -controllare codice in generale -fare adattatore da coordinate del quadrato a
 * coordinate della griglia
 */

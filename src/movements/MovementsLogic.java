package movements;

import java.util.*;

import GameLogic.Block;
import GameLogic.Game;
import pair.Pair;

/**
 * @author Elisa Albertini
 * 
 *         This class implements all the methods to move safety all the kind of
 *         pieces (the classic ones and the custom ones)
 */
public class MovementsLogic {

	protected final static int WIDTH_PLAYGROUND = 10;
	private final Block piece;
	private final Game game;

	MovementsLogic(Block piece, Game game) {

		this.piece = piece;
		this.game = game;
	}

	/**
	 * The algorithm used to rotate counterclockwise is: new_x= old_y + center_x -
	 * center_y; new_y = center_x + center_y - old_x. The algorithm used to rotate
	 * counterclockwise is: new_x = centre_x + centre_y - old_y; new_y = old_x +
	 * center_y - centre_x. The program control also the coordinates (x and y)
	 * doesn't became negative (in that case it fixes that). the program control
	 * piece doesn't move out of the right wall all the playground (in that case it
	 * fixes that).It sets the new coordinates only if it is possible in the
	 * playground.
	 * 
	 * @param isClockwise the program choose, according to the boolean, if rotates
	 *                    clockwise or counterclockwise.
	 */
	public void rotate(boolean isClockwise) {

		Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();

		if (isClockwise)
			this.piece.getPosition()
					.forEach(coord -> newCoordinates.add(
							new Pair<>(coord.getY() + this.piece.getCenter().getX() - this.piece.getCenter().getY(),
									this.piece.getCenter().getX() + this.piece.getCenter().getY() - coord.getX())));
		else
			this.piece.getPosition()
					.forEach(coord -> newCoordinates.add(
							new Pair<>(this.piece.getCenter().getX() + this.piece.getCenter().getY() - coord.getY(),
									coord.getX() + this.piece.getCenter().getY() - this.piece.getCenter().getX())));

		this.fixCoordinatesIfNecessary();
		this.fixIfRotateOutOfThePlayground();
		if (this.game.isLegalPosition(newCoordinates))
			this.piece.setPosition(newCoordinates);
	}

	/**
	 * this method fix coordinates under zero. it also fix the left and the center
	 * of the piece if it is necessary.
	 */
	private void fixUnderZero() {

		int minX = this.piece.getPosition().stream().map(x -> x.getX()).min(Comparator.naturalOrder()).get();
		int minY = this.piece.getPosition().stream().map(x -> x.getY()).min(Comparator.naturalOrder()).get();
		int fixX;
		int fixY;

		Set<Pair<Integer, Integer>> newFixedCoordinates = new HashSet<>();

		if (minX < 0) {
			this.piece.setLeft(this.piece.getLeft() + minY);
			if (this.piece.getLeft() < 0) {
				this.piece.setLeft(0);
			}
			fixX = Math.abs(minX);
		} else
			fixX = 0;
		if (minY < 0)
			fixY = Math.abs(minY);
		else
			fixY = 0;

		if (fixX != 0 || fixY != 0) {

			this.piece.setCenter(
					new Pair<>(this.piece.getCenter().getX() + fixX, this.piece.getCenter().getY() + Math.abs(fixY)));

			this.piece.getPosition()
					.forEach(coord -> newFixedCoordinates.add(new Pair<>(coord.getX() + fixX, coord.getY() + fixY)));

			this.piece.setPosition(newFixedCoordinates);
		}

	}

	/**
	 * this method translate to left the piece in its imaginary creation square if
	 * there are some empty columns on the left
	 */
	private void fixEmptyColumns() {

		int minY = this.piece.getPosition().stream().map(x -> x.getY()).min(Comparator.naturalOrder()).get();

		if (minY > 0) {

			Set<Pair<Integer, Integer>> newFixedCoordinates = new HashSet<>();

			this.piece.setCenter(new Pair<>(this.piece.getCenter().getX(), this.piece.getCenter().getY() - minY));

			this.piece.setLeft(this.piece.getLeft() + minY);

			this.piece.getPosition()
					.forEach(coord -> newFixedCoordinates.add(new Pair<>(coord.getX(), coord.getY() - minY)));

			this.piece.setPosition(newFixedCoordinates);
		}
	}

	/**
	 * this method fix the left only if when the piece rotate it goes out of the
	 * playground.
	 */
	private void fixIfRotateOutOfThePlayground() {

		int maxY = this.piece.getPosition().stream().map(x -> x.getY()).max(Comparator.naturalOrder()).get();

		if (maxY + this.piece.getLeft() >= WIDTH_PLAYGROUND) {

			int fix = maxY + this.piece.getLeft() - WIDTH_PLAYGROUND + 1;
			this.piece.setLeft(this.piece.getLeft() - fix);
		}
	}

	/**
	 * this method fixes all problems the piece could have rotating, such as
	 * coordinates become negatives, or the piece is out from the playground. It
	 * translate all the coordinates of the pieces to the left in case the min Y of
	 * the coordinates is not 0 (to ensure a perfect movement)
	 */
	private void fixCoordinatesIfNecessary() {

		this.fixUnderZero();
		this.fixEmptyColumns();
		// this.fixIfRotateOutOfThePlayground();
	}

	/**
	 * @param direction
	 * @return if a piece can be translated to the left or to the right
	 */
	private boolean canMove(int direction) {

		if (this.piece.getLeft() + direction < 0 || this.piece.getLeft()
				+ this.piece.getPosition().stream().map(x -> x.getY()).max(Comparator.naturalOrder()).get()
				+ direction >= WIDTH_PLAYGROUND) {
			return false;
		}
		return true;
	}

	/**
	 * @param direction this method translates the piece of a factor "direction"
	 */
	protected void move(int direction) {
		if (this.canMove(direction))
			this.piece.setLeft(this.piece.getLeft() + direction);
	}

	/**
	 * This method drop down of one position the piece.It sets the new top only if
	 * it is possible in the playground.
	 * 
	 * @return if the drop down is made.
	 */
	protected boolean dropDown() {

		this.piece.setTop(this.piece.getTop() + 1);
		if (this.game.isLegalPosition(this.piece.getPosition()))
			return true;
		else {
			this.piece.setTop(this.piece.getTop() - 1);
			return false;
		}
	}

}

package movements;

import java.util.*;

import pair.*;

/**
 * @author Elisa Albertini
 * 
 *         This class implements all the methods to move safety all the kind of
 *         pieces (the classic ones and the custom ones)
 */
public class MovementsLogic {

	// TODO PASS THE OBJECT ITSELF IN THE CONSTRUCTOR
	protected final static int WIDTH_PLAYGROUND = 10;
	private Pair<Integer, Integer> centre;
	private Set<Pair<Integer, Integer>> coordinates = new HashSet<>();
	private int left = 0;
	private int top = 0;

	MovementsLogic(Pair<Integer, Integer> centre, Set<Pair<Integer, Integer>> coordinates) {

		this.centre = centre;
		this.coordinates = coordinates;
	}

	/**
	 * @param isClockwise the program choose, according to the boolean, if rotates
	 *                    clockwise or counterclockwise. The algorithm used to
	 *                    rotate counterclockwise is: new_x= old_y + center_x -
	 *                    center_y; new_y = center_x + center_y - old_x. The
	 *                    algorithm used to rotate counterclockwise is: new_x =
	 *                    centre_x + centre_y - old_y; new_y = old_x + center_y -
	 *                    centre_x. The program control also the coordinates (x and
	 *                    y) doesn't became negative (in that case it fixes that).
	 *                    the program control piece doesn't move out of the right
	 *                    wall all the playground (in that case it fixes that).
	 */
	public void rotate(boolean isClockwise) {

		Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();

		if (isClockwise)
			this.coordinates.forEach(
					brick -> newCoordinates.add(new Pair<>(brick.getSnd() + this.centre.getFst() - this.centre.getSnd(),
							this.centre.getFst() + this.centre.getSnd() - brick.getFst())));
		else
			this.coordinates.forEach(
					brick -> newCoordinates.add(new Pair<>(this.centre.getFst() + this.centre.getSnd() - brick.getSnd(),
							brick.getFst() + this.centre.getSnd() - this.centre.getFst())));

		this.coordinates.clear();
		this.coordinates.addAll(newCoordinates);

		this.fixCoordinatesIfNecessary();
	}

	/**
	 * this method fixes all problems the piece could have rotating, such as
	 * coordinates become negatives, or the piece is out from the playground. It
	 * traslate all the coordinates of the pieces to the left in case the min Y of
	 * the coordinates is not 0 (to ensure a perfect movement)
	 */
//TODO va refattorizzato ancora un po ma va benino :/
	private void fixCoordinatesIfNecessary() {

		Set<Pair<Integer, Integer>> newFixedCoordinates = new HashSet<>();

		if (this.coordinates.stream().map(x -> x.getSnd()).min(Comparator.naturalOrder()).get() < 0) {
			int minY = this.coordinates.stream().map(x -> x.getSnd()).min(Comparator.naturalOrder()).get();
			this.centre = new Pair<>(this.centre.getFst(), this.centre.getSnd() + Math.abs(minY));

			this.left = this.left + minY;
			if (this.left < 0) {
				this.left = 0;
			}

			this.coordinates.forEach(
					brick -> newFixedCoordinates.add(new Pair<>(brick.getFst(), brick.getSnd() + Math.abs(minY))));
			this.coordinates.clear();
			this.coordinates.addAll(newFixedCoordinates);

			newFixedCoordinates.clear();
		}

		if (this.coordinates.stream().map(x -> x.getFst()).min(Comparator.naturalOrder()).get() < 0) {
			int minX = this.coordinates.stream().map(x -> x.getFst()).min(Comparator.naturalOrder()).get();

			this.centre = new Pair<>(this.centre.getFst() + Math.abs(minX), this.centre.getSnd());

			this.coordinates.forEach(
					brick -> newFixedCoordinates.add(new Pair<>(brick.getFst() + Math.abs(minX), brick.getSnd())));
			this.coordinates.clear();
			this.coordinates.addAll(newFixedCoordinates);

			newFixedCoordinates.clear();
		}

		if (this.coordinates.stream().map(x -> x.getSnd()).min(Comparator.naturalOrder()).get() > 0) {
			int minY = this.coordinates.stream().map(x -> x.getSnd()).min(Comparator.naturalOrder()).get();

			this.centre = new Pair<>(this.centre.getFst(), this.centre.getSnd() - minY);

			this.left = this.left + minY;

			this.coordinates
					.forEach(brick -> newFixedCoordinates.add(new Pair<>(brick.getFst(), brick.getSnd() - minY)));
			this.coordinates.clear();
			this.coordinates.addAll(newFixedCoordinates);

			newFixedCoordinates.clear();
		}

		if (this.coordinates.stream().map(x -> x.getSnd()).max(Comparator.naturalOrder()).get()
				+ this.left >= WIDTH_PLAYGROUND) {
			int maxY = this.coordinates.stream().map(x -> x.getSnd()).max(Comparator.naturalOrder()).get() + this.left;

			this.left = this.left - (maxY - WIDTH_PLAYGROUND + 1);
		}

	}

	/**
	 * @param direction
	 * @return if a piece can be translated to the left or to the right
	 */
	private boolean canMove(int direction) {

		if (this.left + direction < 0
				|| this.left + this.coordinates.stream().map(x -> x.getSnd()).max(Comparator.naturalOrder()).get()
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
			this.left = this.left + direction;
	}

	/**
	 * This method drop down of one position the piece
	 */
	protected void dropDown() {
		this.top = this.top + 1;
	}

	/**
	 * this method get the coordinates
	 */
	protected Set<Pair<Integer, Integer>> getCoordinates() {

		return this.coordinates;
	}

	/**
	 * this method get the top
	 */
	protected int getTop() {

		return this.top;
	}

	/**
	 * this method get the left
	 */
	protected int getLeft() {

		return this.left;
	}

}

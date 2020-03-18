package movements;

import java.util.*;

import pair.*;

/**
 * @author Elisa Albertini
 * 
 * This class implements the interface "ComplexMovements"
 */
public class ComplexMovementsImpl implements ComplexMovements {

	private final SimpleMovements piece = new SimpleMovementsImpl();

	@Override
	public Set<Pair<Integer, Integer>> rotateClockwise(Set<Pair<Integer, Integer>> coordinates) {
		return this.piece.rotate(coordinates, true);
	}

	@Override
	public Set<Pair<Integer, Integer>> rotateCounterclockwise(Set<Pair<Integer, Integer>> coordinates) {
		return this.piece.rotate(coordinates, false);
	}

	@Override
	public Set<Pair<Integer, Integer>> moveLeft(Set<Pair<Integer, Integer>> coordinates) {
		return this.piece.move(coordinates, -1);
	}

	@Override
	public Set<Pair<Integer, Integer>> moveRight(Set<Pair<Integer, Integer>> coordinates) {
		return this.piece.move(coordinates, 1);
	}

	@Override
	public Set<Pair<Integer, Integer>> moveDown(Set<Pair<Integer, Integer>> coordinates) {
		return this.piece.lower(coordinates);
	}

}

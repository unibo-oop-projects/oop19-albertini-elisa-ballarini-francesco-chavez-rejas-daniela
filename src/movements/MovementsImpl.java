package movements;

import java.util.*;

import pair.*;

/**
 * @author Elisa Albertini
 * 
 *         This class implements the interface "Movements" extending the class
 *         MovementsLogic
 */
public class MovementsImpl extends MovementsLogic implements Movements {

	/*
	 * private Set<Pair<Integer, Integer>> coordinates;
	 * 
	 * ComplexMovementsImpl(Set<Pair<Integer, Integer>> coordinates) {
	 * 
	 * super.setCoordinates(coordinates); }
	 */// TODO non credo che questo serva!!!

	MovementsImpl(Pair<Integer, Integer> centre, Set<Pair<Integer, Integer>> coordinates) {
		super(centre, coordinates);
	}

	@Override
	public void rotateClockwise() {

		super.rotate(true);
	}

	@Override
	public void rotateCounterclockwise() {

		super.rotate(false);
	}

	@Override
	public void moveLeft() {

		super.move(-1);
	}

	@Override
	public void moveRight() {

		super.move(1);
	}

	@Override
	public void dropDown() {

		super.dropDown();
	}

	public Set<Pair<Integer, Integer>> getCoordinates() {

		return super.getCoordinates();
	}

	@Override
	public int getLeft() {

		return super.getLeft();
	}

	@Override
	public int getTop() {

		return super.getTop();
	}

}

package movements;

import java.util.*;

import pair.*;

/**
 * @author Elisa Albertini
 * 
 * This class implements the interface "SimpleMovements"
 */
public class SimpleMovementsImpl implements SimpleMovements {

	@Override
	public Set<Pair<Integer, Integer>> rotate(Set<Pair<Integer, Integer>> coordinates, boolean isClockwise) {

		if (coordinates.equals(null) || coordinates.isEmpty())
			throw new IllegalArgumentException();

		Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();

		if (isClockwise)
			coordinates.forEach(x -> newCoordinates.add(new Pair<>(x.getSnd(), x.getFst() * (-1))));
		else
			coordinates.forEach(x -> newCoordinates.add(new Pair<>(x.getSnd() * (-1), x.getFst())));

		return newCoordinates;

	}

	@Override
	public Set<Pair<Integer, Integer>> move(Set<Pair<Integer, Integer>> coordinates, int direction) {

		if (coordinates.equals(null) || coordinates.isEmpty())
			throw new IllegalArgumentException();

		Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
		// TODO controllo bordi (collisione e non andare fuori dalla griglia)

		coordinates.forEach(x -> newCoordinates.add(new Pair<>(x.getFst(), x.getSnd() + direction)));
		return newCoordinates;
	}

	@Override
	public Set<Pair<Integer, Integer>> lower(Set<Pair<Integer, Integer>> coordinates) {

		if (coordinates.equals(null) || coordinates.isEmpty())
			throw new IllegalArgumentException();
		
		Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
		// TODO controllo bordi (collisione e non andare fuori dalla griglia)

		coordinates.forEach(x -> newCoordinates.add(new Pair<>(x.getFst() + 1, x.getSnd())));
		return newCoordinates;
	}

}

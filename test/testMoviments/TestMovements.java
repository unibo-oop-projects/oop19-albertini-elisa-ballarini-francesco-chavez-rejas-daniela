package testMoviments;

import static org.junit.Assert.assertEquals;

import java.util.*;

import GameLogic.*;
import movements.*;
import pair.Pair;

public class TestMovements {

	private final static int size_o = 3;
	private final static int size_v = 2;
	private final static int left = 5;
	private final static int top = 0;
	private final static Set<Pair<Integer, Integer>> COORDINATES = new HashSet<>();
	static {
		COORDINATES.add(new Pair<>(1, 0));
		COORDINATES.add(new Pair<>(1, 1));
		COORDINATES.add(new Pair<>(1, 2));
		COORDINATES.add(new Pair<>(0, 2));
	}
	private final static Set<Pair<Integer, Integer>> COORDINATES_1 = new HashSet<>();
	static {
		COORDINATES_1.add(new Pair<>(0, 0));
		COORDINATES_1.add(new Pair<>(1, 0));
		COORDINATES_1.add(new Pair<>(2, 0));
		COORDINATES_1.add(new Pair<>(2, 1));
	}
	private final static Set<Pair<Integer, Integer>> COORDINATES_2 = new HashSet<>();
	static {
		COORDINATES_2.add(new Pair<>(1, 0));
		COORDINATES_2.add(new Pair<>(1, 1));
		COORDINATES_2.add(new Pair<>(1, 2));
		COORDINATES_2.add(new Pair<>(2, 0));
	}
	private final static Set<Pair<Integer, Integer>> COORDINATES_3 = new HashSet<>();
	static {
		COORDINATES_3.add(new Pair<>(2, 1));
		COORDINATES_3.add(new Pair<>(1, 1));
		COORDINATES_3.add(new Pair<>(0, 0));
		COORDINATES_3.add(new Pair<>(0, 1));
	}
	private final Game game = new GameImpl();
	private final Block piece = new BlockImpl(Type.L, Optional.empty(), Optional.empty(), Optional.empty());
	private final MovementsBuilder movementToBuild = new MovementsBuilderImpl();
	private final Movements movement = movementToBuild.setPiece(this.piece).setGame(this.game).build();

	@org.junit.Test
	public void testMoveRight() {

		this.movement.moveRight();
		assertEquals(left + 1, this.piece.getLeft());
	}

	@org.junit.Test
	public void testMoveLeft() {

		this.piece.setLeft(5);
		this.movement.moveLeft();
		assertEquals(left - 1, this.piece.getLeft());
	}

	@org.junit.Test
	public void testCannotMoveRight() {

		this.piece.setLeft(0);
		this.movement.moveLeft();
		assertEquals(0, this.piece.getLeft());
	}

	@org.junit.Test
	public void testRotateClockwise() {

		assertEquals(COORDINATES, this.piece.getCoordinates());
		this.movement.rotateClockwise();
		assertEquals(COORDINATES_1, this.piece.getCoordinates());
		this.movement.rotateClockwise();
		assertEquals(COORDINATES_2, this.piece.getCoordinates());
		this.movement.rotateClockwise();
		assertEquals(COORDINATES_3, this.piece.getCoordinates());
		this.movement.rotateClockwise();
		assertEquals(COORDINATES, this.piece.getCoordinates());
	}

	@org.junit.Test
	public void testRotateCounterclockwise() {

		assertEquals(COORDINATES, this.piece.getCoordinates());
		this.movement.rotateCounterclockwise();
		assertEquals(COORDINATES_3, this.piece.getCoordinates());
		this.movement.rotateCounterclockwise();
		assertEquals(COORDINATES_2, this.piece.getCoordinates());
		this.movement.rotateCounterclockwise();
		assertEquals(COORDINATES_1, this.piece.getCoordinates());
		this.movement.rotateCounterclockwise();
		assertEquals(COORDINATES, this.piece.getCoordinates());
	}

	@org.junit.Test
	public void testFixRotationOutOfThePlaygroud() {

		this.piece.setCoordinates(COORDINATES_3);
		this.piece.setLeft(this.game.getYSize() - size_v);
		assertEquals(this.game.getYSize() - size_v, this.piece.getLeft());
		this.movement.rotateClockwise();
		assertEquals(this.game.getYSize() - size_o, this.piece.getLeft());
	}

	@org.junit.Test
	public void testDropDown() {

		this.movement.dropDown();
		assertEquals(top + 1, this.piece.getTop());
	}

}

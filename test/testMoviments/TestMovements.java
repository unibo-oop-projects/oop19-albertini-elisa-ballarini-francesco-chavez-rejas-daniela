package testMoviments;
import static org.junit.Assert.assertEquals;

import java.util.HashSet;
import java.util.Set;

import GameLogic.Board;
import controllerManager.ControllerManager;
import controllerManager.ControllerManagerImpl;
import pair.Pair;
import playController.PlayController;
import playController.PlayControllerImpl;

/**
 * This class tests methods of class Movements. In this test I can test just the
 * main methods and some of them "functionality", other are too difficult or
 * impossible to test.
 * In the test I need an instance of ControllerManager to create class PlayController.
 * ControllerManager start the GUI of the play, so when the test is run it create the play GUI.
 */
public class TestMovements {

	private final static int size_o_3 = 2;
	private final static int size_v_3 = 3;
	private final static int left = 1;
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
	private final ControllerManager controller = new ControllerManagerImpl();
	private final PlayController play = new PlayControllerImpl(this.controller);

	@org.junit.Before
	public void initMovements() {
		// select piece J
		this.play.getGame().getCurrent().setCoordinates(COORDINATES);
		// set the left to 0 because in the playground there are some dead piece because
		// of the
		// placePiece.
		this.play.getGame().getCurrent().setLeft(0);
	}

	/**
	 * This test tests the movement to the right.
	 */
	@org.junit.Test
	public void testMoveRight() {
		this.play.getMovements().rotateClockwise();
		this.play.getGame().getCurrent().setLeft(0);
		this.play.getMovements().moveRight();
		assertEquals(left, this.play.getGame().getCurrent().getLeft());
	}

	/**
	 * This test tests the movement to the left.
	 */
	@org.junit.Test
	public void testMoveLeft() {
		this.play.getMovements().moveLeft();
		assertEquals(left - 1, this.play.getGame().getCurrent().getLeft());
	}

	/**
	 * This test tests the clockwise rotation.
	 */
	@org.junit.Test
	public void testRotateClockwise() {
		this.play.getGame().getCurrent().setLeft(3);
		assertEquals(COORDINATES, this.play.getGame().getCurrent().getCoordinates());
		this.play.getMovements().rotateClockwise();
		assertEquals(COORDINATES_1, this.play.getGame().getCurrent().getCoordinates());
		this.play.getMovements().rotateClockwise();
		assertEquals(COORDINATES_2, this.play.getGame().getCurrent().getCoordinates());
		this.play.getMovements().rotateClockwise();
		assertEquals(COORDINATES_3, this.play.getGame().getCurrent().getCoordinates());
		this.play.getMovements().rotateClockwise();
		assertEquals(COORDINATES, this.play.getGame().getCurrent().getCoordinates());
	}

	/**
	 * This test tests the counterclockwise rotation.
	 */
	@org.junit.Test
	public void testRotateCounterclockwise() {
		this.play.getGame().getCurrent().setLeft(3);
		assertEquals(COORDINATES, this.play.getGame().getCurrent().getCoordinates());
		this.play.getMovements().rotateCounterclockwise();
		assertEquals(COORDINATES_3, this.play.getGame().getCurrent().getCoordinates());
		this.play.getMovements().rotateCounterclockwise();
		assertEquals(COORDINATES_2, this.play.getGame().getCurrent().getCoordinates());
		this.play.getMovements().rotateCounterclockwise();
		assertEquals(COORDINATES_1, this.play.getGame().getCurrent().getCoordinates());
		this.play.getMovements().rotateCounterclockwise();
		assertEquals(COORDINATES, this.play.getGame().getCurrent().getCoordinates());
	}

	/**
	 * This test test the fix for the piece rotates out of the playground. (they are
	 * shifted to the left)
	 */
	@org.junit.Test
	public void testFixRotationOutOfThePlaygroud() {
		this.play.getGame().getCurrent().setCoordinates(COORDINATES_3);// this is the right position
		this.play.getGame().getCurrent().setLeft(Board.rowLength - size_o_3);
		assertEquals(Board.rowLength - size_o_3, this.play.getGame().getCurrent().getLeft());
		this.play.getMovements().rotateClockwise();
		assertEquals(Board.rowLength - size_v_3, this.play.getGame().getCurrent().getLeft());
	}

	/**
	 * This test tests the drop down.
	 */
	@org.junit.Test
	public void testDropDown() {
		// I rotate the piece cause the piece can't move because of dead piece
		this.play.getMovements().dropDown();
		assertEquals(top + 1, this.play.getGame().getCurrent().getTop());
	}

}

package movimentstest;
import static org.junit.Assert.assertEquals;

import java.util.HashSet;
import java.util.Set;

import GameLogic.Board;
import controllerManager.ControllerManager;
import controllerManager.ControllerManagerImpl;
import pair.Pair;
import playcontroller.PlayController;
import playcontroller.PlayControllerImpl;


/**
 * This class tests methods of class Movements. In this test I can test just the
 * main methods and some of them "functionality", other are too difficult or
 * impossible to test.
 * In the test I need an instance of ControllerManager to create class PlayController.
 * ControllerManager start the GUI of the play, so when the test is run it create the play GUI.
 */
public class TestMovements {

    private static final int SIZE_O = 2;
    private static final int SIZE_V = 3;
    private static final int LEFT = 1;
    private static final int TOP = 0;
    private static final Set<Pair<Integer, Integer>> COORDINATES = new HashSet<>();
    static {
        COORDINATES.add(new Pair<>(1, 0));
        COORDINATES.add(new Pair<>(1, 1));
        COORDINATES.add(new Pair<>(1, 2));
        COORDINATES.add(new Pair<>(0, 2));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_1 = new HashSet<>();
    static {
        COORDINATES_1.add(new Pair<>(0, 0));
        COORDINATES_1.add(new Pair<>(1, 0));
        COORDINATES_1.add(new Pair<>(2, 0));
        COORDINATES_1.add(new Pair<>(2, 1));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_2 = new HashSet<>();
    static {
        COORDINATES_2.add(new Pair<>(1, 0));
        COORDINATES_2.add(new Pair<>(1, 1));
        COORDINATES_2.add(new Pair<>(1, 2));
        COORDINATES_2.add(new Pair<>(2, 0));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_3 = new HashSet<>();
    static {
        COORDINATES_3.add(new Pair<>(2, 1));
        COORDINATES_3.add(new Pair<>(1, 1));
        COORDINATES_3.add(new Pair<>(0, 0));
        COORDINATES_3.add(new Pair<>(0, 1));
    }
    private final Pair<Integer, Integer> center = new Pair<>(1, 1);
    private final ControllerManager controller = new ControllerManagerImpl();
    private final PlayController play = new PlayControllerImpl(this.controller);

    @org.junit.Before
    public void initMovements() {
        // select piece J
        // this.play.stop();
        this.play.getGame().getCurrent().setCoordinates(COORDINATES);
        this.play.getGame().getCurrent().setCenter(this.center);
        this.play.getGame().getCurrent().setLeft(0);
    }

    /**
     * This test tests the clockwise rotation.
     */
    @org.junit.Test
    public void testRotateClockwise() {
        this.play.getGame().getCurrent().setLeft(3);
        assertEquals(COORDINATES, this.play.getGame().getCurrent().getCoordinates());
        this.play.getGame().getCurrent().setCoordinates(COORDINATES);
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_1, this.play.getGame().getCurrent().getCoordinates());
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_1);
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_2, this.play.getGame().getCurrent().getCoordinates());
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_2);
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_3, this.play.getGame().getCurrent().getCoordinates());
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_3);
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
     * This test tests the movement to the right.
     */
    @org.junit.Test
    public void testMoveRight() {
        this.play.getMovements().rotateClockwise();
        this.play.getGame().getCurrent().setLeft(0);
        this.play.getMovements().moveRight();
        assertEquals(LEFT, this.play.getGame().getCurrent().getLeft());
    }

    /**
     * This test tests the movement to the left.
     */
    @org.junit.Test
    public void testMoveLeft() {
        this.play.getMovements().moveLeft();
        assertEquals(LEFT - 1, this.play.getGame().getCurrent().getLeft());
    }

    /**
     * This test test the fix for the piece rotates out of the playground on the
     * left size. (it is shifted to the right)
     */
    @org.junit.Test
    public void testFixRotationOutOfThePlaygroud() {
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_2); // this is the right position
        this.play.getGame().getCurrent().setLeft(0);
        assertEquals(0, this.play.getGame().getCurrent().getLeft());
        this.play.getMovements().rotateClockwise();
        assertEquals(0, this.play.getGame().getCurrent().getLeft());
    }

    /**
     * This test test the fix for the piece rotates out of the playground on the
     * right side. (it is shifted to the left)
     */
    @org.junit.Test
    public void testFixRotationOutOfThePlaygroudRight() {
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_3); // this is the right position
        this.play.getGame().getCurrent().setLeft(Board.rowLength - SIZE_O);
        assertEquals(Board.rowLength - SIZE_O, this.play.getGame().getCurrent().getLeft());
        this.play.getMovements().rotateClockwise();
        assertEquals(Board.rowLength - SIZE_V, this.play.getGame().getCurrent().getLeft());
    }

    /**
     * This test tests the drop down.
     */
    @org.junit.Test
    public void testDropDown() {
        this.play.getMovements().dropDown();
        assertEquals(TOP + 1, this.play.getGame().getCurrent().getTop());
    }

}
